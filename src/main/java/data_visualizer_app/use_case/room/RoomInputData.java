package data_visualizer_app.use_case.room;

/**
 * The Input Data for the Collaborative Room Trend Line Use Case.
 */
public class RoomInputData {
  private final String roomCode;
  private final String axisX;
  private final String axisY;

  /**
   * Instantiate a new RoomInputData Object.
   *
   * @param roomCode is the room code to join.
   * @param axisX is the x-axis label.
   * @param axisY is the y-axis label.
   */
  public RoomInputData(String roomCode, String axisX, String axisY) {
    this.roomCode = roomCode;
    this.axisX = axisX;
    this.axisY = axisY;
  }

  /**
   * Instantiate a new RoomInputData Object.
   *
   * @param roomCode is the room code to sync / leave.
   */
  public RoomInputData(String roomCode) {
    this(roomCode, "", "");
  }

  public String getRoomCode() {
    return this.roomCode;
  }

  public String getAxisX() {
    return this.axisX;
  }

  public String getAxisY() {
    return this.axisY;
  }
}
