package data_visualizer_app.interface_adapter.room;

import java.util.List;

/**
 * The view state of the Collaborative Room Trend Line use case.
 */
public class RoomState {
  private String roomCode;
  private List<Double> trendLine;
  private String errorMsg;
  private boolean inRoom;

  /**
   * Return the room code.
   *
   * @return the room code.
   */
  public String getRoomCode() {
    return this.roomCode;
  }

  /**
   * Set the room code.
   *
   * @param roomCode is the new room code wanting to be set.
   */
  public void setRoomCode(String roomCode) {
    this.roomCode = roomCode;
  }

  /**
   * Return the trend line.
   *
   * @return the trend line.
   */
  public List<Double> getTrendLine() {
    return this.trendLine;
  }

  /**
   * Set the trend line.
   *
   * @param trendLine is the new trend line wanting to be set.
   */
  public void setTrendLine(List<Double> trendLine) {
    this.trendLine = trendLine;
  }

  /**
   * Return the error message.
   *
   * @return the error message.
   */
  public String getErrorMsg() {
    return this.errorMsg;
  }

  /**
   * Set the error message.
   *
   * @param errorMsg is the error message wanting to be set.
   */
  public void setErrorMsg(String errorMsg) {
    this.errorMsg = errorMsg;
  }

  /**
   * Return the flag of being in a room or not.
   *
   * @return the flag of being in the room or not.
   */
  public boolean isInRoom() {
    return this.inRoom;
  }

  /**
   * Set the flag of being in a room or not.
   *
   * @param inRoom is the new flag wanting to be set.
   */
  public void setInRoom(boolean inRoom) {
    this.inRoom = inRoom;
  }
}
