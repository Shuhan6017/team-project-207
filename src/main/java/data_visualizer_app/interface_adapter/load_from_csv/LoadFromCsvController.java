package data_visualizer_app.interface_adapter.load_from_csv;

import data_visualizer_app.use_case.load_from_csv.LoadFromCsvInputBoundary;
import data_visualizer_app.use_case.load_from_csv.LoadFromCsvInputData;

/**
 * The controller of the Load From Csv Use Case.
 */
public class LoadFromCsvController {
  private final LoadFromCsvInputBoundary loadFromCsvInteractor;

  /**
   * Instantiate a new LoadFromCsvController.
   *
   * @param loadFromCsvInteractor is a LoadFromCsvInputBoundary.
   */
  public LoadFromCsvController(LoadFromCsvInputBoundary loadFromCsvInteractor) {
    this.loadFromCsvInteractor = loadFromCsvInteractor;
  }

  /**
   * Execute the use case.
   *
   * @param filePath of the csv file.
   */
  public void execute(String filePath) {
    final LoadFromCsvInputData filePathPayload = new LoadFromCsvInputData(filePath);

    this.loadFromCsvInteractor.execute(filePathPayload);
  }
}
