package data_visualizer_app.interface_adapter.load_from_csv;

import java.util.ArrayList;
import java.util.List;

/**
 * The view model for the Load From Csv Use Case.
 */
public class LoadFromCsvViewModel {
  private final List<LoadFromCsvViewModelListener> listeners = new ArrayList<>();

  /**
   * Add a LoadFromCsvViewModelListener to the view model.
   *
   * @param listener is a LoadFromCsvViewModelListener.
   */
  public void addListener(LoadFromCsvViewModelListener listener) {
    this.listeners.add(listener);
  }

  /**
   * Notifies all LoadFromCsvViewModelListeners that the state has been changed.
   */
  public void notifyStateChanged() {
    for (LoadFromCsvViewModelListener listener : this.listeners) {
      listener.stateChanged();
    }
  }
}
