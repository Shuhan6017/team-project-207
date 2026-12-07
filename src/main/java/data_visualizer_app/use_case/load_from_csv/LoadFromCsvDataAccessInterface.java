package data_visualizer_app.use_case.load_from_csv;

import data_visualizer_app.entity.WorkingSet;

/**
 * The Data Access Interface of the Load From Csv Use Case.
 */
public interface LoadFromCsvDataAccessInterface
{
  /**
   * Save a WorkingSet.
   *
   * @param workingSet is the WorkingSet to be saved.
   */
  void saveWorkingSet(WorkingSet workingSet);
}
