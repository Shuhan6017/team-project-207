package data_visualizer_app.interface_adapter.room;

/**
 * The view model listener of the Collaborative Room Trend Line use case.
 */
public interface RoomViewModelListener {
  /**
   * On view state changed.
   *
   * <p>Execute when the view state of the view model is changed.
   */
  void roomStateChanged();
}
