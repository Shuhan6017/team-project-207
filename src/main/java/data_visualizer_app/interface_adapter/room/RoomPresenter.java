package data_visualizer_app.interface_adapter.room;

import data_visualizer_app.interface_adapter.ViewManagerModel;
import data_visualizer_app.use_case.room.RoomOutputData;

/**
 * The presenter of the Collaborative Room Trend Line use case.
 */
public class RoomPresenter implements RoomOutputBoundary {
  private final RoomViewModel roomViewModel;
  private final ViewManagerModel viewManagerModel;

  /**
   * Instantiate a new RoomPresenter object.
   *
   * @param roomViewModel is the view model of the use case.
   * @param viewManagerModel is the view manager model of the application.
   */
  public RoomPresenter(RoomViewModel roomViewModel, ViewManagerModel viewManagerModel) {
    this.roomViewModel = roomViewModel;
    this.viewManagerModel = viewManagerModel;
  }

  @Override
  public void prepareSuccessView(RoomOutputData payload) {
    final RoomState successState = new RoomState();
    successState.setRoomCode(payload.getRoomCode());
    successState.setTrendLine(payload.getTrendLine());
    successState.setErrorMsg(null);
    successState.setInRoom(!payload.getTrendLine().isEmpty());

    this.roomViewModel.setState(successState);
    this.roomViewModel.notifyStateChanged();
    this.viewManagerModel.notifyViewChanged();
  }

  @Override
  public void prepareFailView(String msg) {
    final RoomState failState = new RoomState();
    failState.setErrorMsg(msg);

    this.roomViewModel.setState(failState);
    this.roomViewModel.notifyStateChanged();
    this.viewManagerModel.notifyViewChanged();
  }
}
