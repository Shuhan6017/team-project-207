package data_visualizer_app.use_case.room;

/**
 * The Input Boundary for the Collaborative Room Trend Line Use Case.
 */
public interface RoomInputBoundary {
  /**
   * Execute Join Room Sub-Use Case.
   *
   * @param roomDataPayload carries the room data (room code String and
   *                        current working data WorkingData) as a RoomInputData.
   */
  void executeJoinRoom(RoomInputData roomDataPayload);

  /**
   * Execute Sync Room Sub-Use Case.
   *
   * @param roomDataPayload carries the room data as a RoomInputData.
   */
  void executeSyncRoom(RoomInputData roomDataPayload);

  /**
   * Execute Leave Room Sub-Use Case.
   *
   * @param roomCodePayload carries the room code String as a RoomInputData.
   */
  void executeLeaveRoom(RoomInputData roomCodePayload);
}
