package data_visualizer_app.data_access;

import data_visualizer_app.entity.DataTable;
import data_visualizer_app.use_case.room.RoomRemoteDataAccessInterface;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * The Data Access Object of the Collaborative Room Trend Line Use Case for API calls.
 */
public class RoomTrendLineDataAccessObject implements RoomRemoteDataAccessInterface {
  private static final String BASE_URL =
          "https://dataviz-dac47-default-rtdb.firebaseio.com/";
  private final HttpClient httpClient =
          HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build();
  private final UUID clientId = UUID.randomUUID();

  @Override
  public List<Double> computeAndUpdateRoomTrendLine(String roomCode,
                                                    DataTable dataTable,
                                                    String axisX,
                                                    String axisY) {
    // Ask for current room data
    final String roomDataInJson = this.requestDataFromRoom(roomCode);

    RoomState oldRoomState = this.parseRoomDataFromJson(roomDataInJson);

    // Compute client's trend line
    final List<Double> clientTrendLine = this.computeClientTrendLine(dataTable, axisX, axisY);

    // Compute room's new average trend line
    final List<Double> newTrendLine = this.computeNewRoomTrendLine(
            oldRoomState.getTrendLine(),
            clientTrendLine,
            oldRoomState.getGroupCount());

    // Upload a copy of the trend line to the room
    this.uploadNewTrendLineToRoom(roomCode, newTrendLine);

    // Upload a copy of the client's trend line to the room
    this.uploadClientTrendLineToRoom(roomCode, clientTrendLine);

    // Return a copy of the trend line to the interactor
    return newTrendLine;
  }

  @Override
  public List<Double> syncRoomTrendLine(String roomCode) {
    // Ask for current room data
    // Ask for current room data
    final String roomDataInJson = this.requestDataFromRoom(roomCode);

    RoomState oldRoomState = this.parseRoomDataFromJson(roomDataInJson);

    return oldRoomState.getTrendLine();
  }

  @Override
  public void leaveRoom(String roomCode) {
    // Delete this client from the room
    this.deleteDataToFirebase("rooms/" + roomCode + "/groups/" + clientId);

    // Fetch the rest of the group
    final String roomDataInJson = this.requestDataFromRoom(roomCode);

    // If room no longer exists
    if (roomDataInJson == null
            || roomDataInJson.trim().equals("null")
            || roomDataInJson.trim().isEmpty()) {
      this.deleteDataToFirebase("rooms/" + roomCode);
    }

    RoomState roomState = this.parseRoomDataFromJson(roomDataInJson);

    // If no groups left in room
    if (roomState.getGroups().isEmpty()) {
      this.deleteDataToFirebase("rooms/" + roomCode);
    }

    // Compute new trend line
    final List<Double> newTrendLine = this.computeNewRoomTrendLine(
            roomState.getTrendLine().size(),
            roomState.getGroups());

    // putDataToFirebase
    this.uploadNewTrendLineToRoom(roomCode, newTrendLine);
  }

  private String requestDataFromRoom(String roomCode) {
    // Builds the room URL to be requested from
    final String roomUrl = BASE_URL + "rooms/" + roomCode + ".json";

    // Builds the request object that "gets" data from roomUrl
    final HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(roomUrl))
            .GET()
            .build();

    // Try and make the request
    return this.makeHttpRequest(request, "GET");
  }

  private RoomState parseRoomDataFromJson(String roomDataInJson) {
    // If room does not exist
    if (roomDataInJson == null
            || roomDataInJson.trim().equals("null")
            || roomDataInJson.trim().isEmpty()) {
      return new RoomState(Arrays.asList(0D, 0D), new HashMap<>());
    }

    // Create the JSON object
    final JSONObject jsonObj = new JSONObject(roomDataInJson);

    // Read the coefficient array
    final List<Double> oldTrendLine = new ArrayList<>();

    if (jsonObj.has("coefficients")
            && !jsonObj.isNull("coefficients")) {
      final JSONArray jsonArray = jsonObj.getJSONArray("coefficients");

      // Transfer the items from the array to the Array List
      for (int index = 0; index < jsonArray.length(); index++) {
        oldTrendLine.add(jsonArray.getDouble(index));
      }
    }

    // Read existing groups in the room
    final Map<String, List<Double>> groups = new HashMap<>();

    if (jsonObj.has("groups")
            && !jsonObj.isNull("groups")) {
      final JSONObject groupsObj = jsonObj.getJSONObject("groups");
      for (String groupId : groupsObj.keySet()) {
        final JSONArray groupTrendLineObj = groupsObj.getJSONArray(groupId);
        final List<Double> groupTrendLine = new ArrayList<>();

        for (int i = 0; i < groupTrendLineObj.length(); i++) {
          groupTrendLine.add(groupTrendLineObj.getDouble(i));
        }
        groups.put(groupId, groupTrendLine);
      }
    }

    return new RoomState(oldTrendLine, groups);
  }

  private List<Double> computeClientTrendLine(DataTable dataTable,
                                            String axisX,
                                            String axisY) {
    final int columnIndexX = dataTable.indexOf(axisX);
    final int columnIndexY = dataTable.indexOf(axisY);

    final double barX = this.computeMeanAtColumn(dataTable, columnIndexX);
    final double barY = this.computeMeanAtColumn(dataTable, columnIndexY);

    final double slope = this.computeLinearSlope(dataTable, columnIndexX, barX, columnIndexY, barY);
    final double intercept = this.computeIntercept(barX, barY, slope);

    return Arrays.asList(intercept, slope);
  }

  // Computes new trend line after joining the room
  private List<Double> computeNewRoomTrendLine(List<Double> oldTrendLine,
                                             List<Double> clientTrendLine,
                                             int oldGroupCount) {
    if (oldTrendLine.size() != clientTrendLine.size()) {
      throw new IllegalArgumentException("Polynomial degree mismatch: "
              + "The number of coefficients in the old room trend line "
              + "and the client trend line disagree!");
    }

    final List<Double> newTrendLine = new ArrayList<>();

    for (int coefficientIndex = 0; coefficientIndex < oldTrendLine.size(); coefficientIndex++) {
      double coefficient = oldTrendLine.get(coefficientIndex);
      double clientCoefficient = clientTrendLine.get(coefficientIndex);

      coefficient *= oldGroupCount;
      coefficient += clientCoefficient;
      coefficient /= (oldGroupCount + 1);

      // Use .add(index, item) for "extra" safety measure
      newTrendLine.add(coefficientIndex, coefficient);
    }

    return newTrendLine;
  }

  // Computes new trend line after leaving the room
  private List<Double> computeNewRoomTrendLine(int coefficientCount,
                                               Map<String, List<Double>> groups) {
    // Assumes no polynomial degree mismatch
    final List<Double> newTrendLine = new ArrayList<>();

    if (groups == null || groups.isEmpty()) {
      return newTrendLine;
    }

    for (int coefficientIndex = 0; coefficientIndex < coefficientCount; coefficientIndex++) {
      double coefficient = 0D;
      for (List<Double> groupTrendLine : groups.values()) {
        coefficient += groupTrendLine.get(coefficientIndex);
      }

      coefficient /= groups.size();
      // Use .add(index, item) for "extra" safety measure
      newTrendLine.add(coefficientIndex, coefficient);
    }

    return newTrendLine;
  }

  private void uploadNewTrendLineToRoom(String roomCode,
                                        List<Double> newTrendLine) {
    final String trendLinePayload = new JSONArray(newTrendLine).toString();

    this.putDataToFirebase("rooms/" + roomCode + "/coefficients", trendLinePayload);
  }

  private void uploadClientTrendLineToRoom(String roomCode,
                                           List<Double> clientTrendLine) {
    final String jsonPayload = new JSONArray(clientTrendLine).toString();

    this.putDataToFirebase("rooms/" + roomCode + "/groups/" + clientId, jsonPayload);
  }

  private double computeLinearSlope(DataTable dataTable,
                                    int columnIndexX,
                                    double barX,
                                    int columnIndexY,
                                    double barY) {
    final double numerator = this.computeDeviationProductSum(
            dataTable,
            columnIndexX,
            barX,
            columnIndexY,
            barY);
    final double denominator = this.computeDeviationProductSum(
            dataTable,
            columnIndexX,
            barX);

    if (denominator <= 0D) {
      return 0D;
    }

    return numerator / denominator;
  }

  private double computeIntercept(double barX,
                                  double barY,
                                  double slope) {
    return barY - (barX * slope);
  }

  private double computeMeanAtColumn(DataTable dataTable,
                                     int columnIndex) {
    double sum = 0D;
    int count = 0;

    for (List<Double> row : dataTable.getRows()) {
      double valueAtColumn = row.get(columnIndex);
      sum += valueAtColumn;
      count++;
    }

    if (count == 0) {
      return 0D;
    }

    return sum / count;
  }

  private double computeDeviationProductSum(DataTable dataTable,
                                            int columnIndexX,
                                            double barX,
                                            int columnIndexY,
                                            double barY) {
    double sum = 0D;

    for (List<Double> row : dataTable.getRows()) {
      final double columnX = row.get(columnIndexX);
      final double columnY = row.get(columnIndexY);

      final double deviationX = columnX - barX;
      final double deviationY = columnY - barY;

      sum += (deviationX * deviationY);
    }

    return sum;
  }

  private double computeDeviationProductSum(DataTable dataTable,
                                            int columnIndex,
                                            double bar) {
    return this.computeDeviationProductSum(dataTable,
            columnIndex,
            bar,
            columnIndex,
            bar);
  }

  private void putDataToFirebase(String path, String jsonPayload) {
    final String url = BASE_URL + path + ".json";

    final HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .header("Content-Type", "application/json")
            .PUT(HttpRequest.BodyPublishers.ofString(jsonPayload))
            .build();

    this.makeHttpRequest(request, "PUT");
  }

  private void deleteDataToFirebase(String path) {
    final String url = BASE_URL + path + ".json";

    final HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .DELETE()
            .build();

    this.makeHttpRequest(request, "DELETE");
  }

  private String makeHttpRequest(HttpRequest request, String type) {
    try {
      final HttpResponse<String> response = this.httpClient.send(
              request,
              HttpResponse.BodyHandlers.ofString());

      if (response.statusCode() != 200) {
        throw new RuntimeException("Firebase "
                + type + " failed with HTTP "
                + response.statusCode());
      }

      return response.body();
    } catch (IOException | InterruptedException e) {
      if (e instanceof InterruptedException) {
        Thread.currentThread().interrupt();
      }

      throw new RuntimeException("Network error " + type + "ING: " + e.getMessage(), e);
    }
  }

  private static class RoomState {
    private final List<Double> trendLine;
    private final int groupCount;
    private final Map<String, List<Double>> groups;

    private RoomState(List<Double> trendLine, Map<String, List<Double>> groups) {
      this.trendLine = trendLine;
      this.groups = groups;
      this.groupCount = groups.size();
    }

    private List<Double> getTrendLine() {
      return this.trendLine;
    }

    private int getGroupCount() {
      return this.groupCount;
    }

    private Map<String, List<Double>> getGroups() {
      return this.groups;
    }
  }
}
