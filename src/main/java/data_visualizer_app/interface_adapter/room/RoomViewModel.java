package data_visualizer_app.interface_adapter.room;

import java.util.ArrayList;
import java.util.List;

/**
 * The view model of the Collaborative Room Trend Line use case.
 */
public class RoomViewModel {
  private final List<RoomViewModelListener> listeners = new ArrayList<>();
  private RoomState state = new RoomState();

  /**
   * Return the view state of the view model.
   *
   * @return the view state of the view model.
   */
  public RoomState getState() {
    return this.state;
  }

  /**
   * Set the view state of the view model.
   *
   * @param state is the view state wanting to be set.
   */
  public void setState(RoomState state) {
    this.state = state;
  }

  /**
   * Add a new RoomViewModelListener to the view model.
   *
   * @param listener is the RoomViewModelListener wanting to be added.
   */
  public void addListener(RoomViewModelListener listener) {
    this.listeners.add(listener);
  }

  /**
   * Notifies all RoomViewModelListeners that the view state have been changed.
   */
  public void notifyStateChanged() {
    for (RoomViewModelListener listener : listeners) {
      listener.roomStateChanged();
    }
  }
}
