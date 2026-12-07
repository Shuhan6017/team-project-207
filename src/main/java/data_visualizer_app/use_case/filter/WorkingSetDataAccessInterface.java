package data_visualizer_app.use_case.filter;

import data_visualizer_app.entity.WorkingSet;

/** Loads and saves the working set for the filter use case. */
public interface WorkingSetDataAccessInterface {
  /** Returns the current working set, or {@code null} if no dataset has been loaded. */
  WorkingSet getWorkingSet();

  /** Saves the working set so other use cases see the change. */
  void saveWorkingSet(WorkingSet workingSet);
}
