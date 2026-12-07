package data_visualizer_app.interface_adapter.load_from_csv;

import data_visualizer_app.use_case.load_from_csv.LoadFromCsvOutputData;

/**
 * The output boundary of the Load From Csv Use Case.
 */
public interface LoadFromCsvOutputBoundary {
  /**
   * Prepare the success view.
   *
   * @param csvContentPayload is the output data from the interactor.
   */
  void prepareSuccessView(LoadFromCsvOutputData csvContentPayload);

  /**
   * Prepare the fail view.
   *
   * @param msg is the error message from the interactor.
   */
  void prepareFailView(String msg);
}