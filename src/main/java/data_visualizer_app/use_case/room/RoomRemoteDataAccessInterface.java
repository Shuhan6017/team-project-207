package data_visualizer_app.use_case.room;

import data_visualizer_app.entity.DataTable;
import java.util.List;

/**
 * The Data Access Interface of the Collaborative Room Trend Line Use Case for API calls.
 */
public interface RoomRemoteDataAccessInterface {
  /**
   * Sync the trend line of the user's chart to the room's up-to-date trend line.
   *
   * @param roomCode is the room code the user wants to sync with.
   * @return the room's up-to-date trend line.
   */
  List<Double> syncRoomTrendLine(String roomCode);

  /**
   * Compute and update the room's trend line with the joining user's trend line.
   *
   * @param roomCode is the room code the user wants to join.
   * @param dataTable is the user's WorkingSet's DataTable.
   * @param axisX is the x-axis label.
   * @param axisY is the y-axis label.
   * @return the room's up-to-date trend line.
   */
  List<Double> computeAndUpdateRoomTrendLine(String roomCode,
                                             DataTable dataTable,
                                             String axisX,
                                             String axisY);

  /**
   * Leave the room and re-compute the room's up-to-tend trend line.
   *
   * @param roomCode is teh room code the user wants to leave from.
   */
  void leaveRoom(String roomCode);
}
