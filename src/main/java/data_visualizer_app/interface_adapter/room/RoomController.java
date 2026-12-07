package data_visualizer_app.interface_adapter.room;

import data_visualizer_app.use_case.room.RoomInputBoundary;
import data_visualizer_app.use_case.room.RoomInputData;

/**
 * The controller of the Collaborative Room Trend Line Use Case.
 */
public class RoomController {
  private final RoomInputBoundary roomInteractor;

  /**
   * Instantiate a new RoomController object.
   *
   * @param roomInteractor is the use case interactor.
   */
  public RoomController(RoomInputBoundary roomInteractor) {
    this.roomInteractor = roomInteractor;
  }

  /**
   * Execute the Join / Sync sub-use case.
   *
   * @param inRoom is the flag that the user is currently in a room or not.
   * @param roomCode is the room the user wants to join / sync with.
   * @param axisX is the x-axis label.
   * @param axisY is the y-axis label.
   */
  public void execute(boolean inRoom, String roomCode, String axisX, String axisY) {
    if (inRoom) {
      this.executeSyncRoom(roomCode);
      return;
    }

    this.executeJoinRoom(roomCode, axisX, axisY);
  }

  /**
   * Execute the Leave sub-use case.
   *
   * @param roomCode is the room the user wants to leave from.
   */
  public void executeLeaveRoom(String roomCode) {
    final RoomInputData roomCodePayload = new RoomInputData(roomCode);
    this.roomInteractor.executeLeaveRoom(roomCodePayload);
  }

  // A direct call from the view is discouraged
  private void executeJoinRoom(String roomCode, String axisX, String axisY) {
    final RoomInputData roomDataPayload = new RoomInputData(roomCode, axisX, axisY);
    this.roomInteractor.executeJoinRoom(roomDataPayload);
  }

  // A direct call from the view is discouraged
  private void executeSyncRoom(String roomCode) {
    final RoomInputData roomCodePayload = new RoomInputData(roomCode);
    this.roomInteractor.executeSyncRoom(roomCodePayload);
  }
}
