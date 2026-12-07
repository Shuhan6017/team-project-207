package data_visualizer_app.interface_adapter.room;

import data_visualizer_app.use_case.room.RoomOutputData;

/**
 * The output boundary of the Collaborative Room Trend Line use case.
 */
public interface RoomOutputBoundary {
  /**
   * Prepare the success view of the use case.
   *
   * @param payload is the content sent from the interactor.
   */
  void prepareSuccessView(RoomOutputData payload);

  /**
   * Prepare the fail view of the use case.
   *
   * @param msg is the error message sent from the interactor.
   */
  void prepareFailView(String msg);
}
