package data_visualizer_app.use_case.room;

import java.util.ArrayList;
import java.util.List;

/**
 * The Output Data for the Collaborative Room Trend Line Use Case.
 */
public class RoomOutputData {
  private final String roomCode;
  private final List<Double> trendLine;

  /**
   * Instantiate a new RoomOutputData Object.
   *
   * @param roomCode is the room code joined / synced.
   * @param trendLine is the room's up-to-date trend line.
   */
  public RoomOutputData(String roomCode, List<Double> trendLine) {
    this.roomCode = roomCode;
    this.trendLine = trendLine;
  }

  /**
   * Instantiate a new RoomOutputData Object.
   *
   * @param roomCode is the room code left.
   */
  public RoomOutputData(String roomCode) {
    this(roomCode, new ArrayList<>());
  }

  public String getRoomCode() {
    return this.roomCode;
  }

  public List<Double> getTrendLine() {
    return this.trendLine;
  }
}
