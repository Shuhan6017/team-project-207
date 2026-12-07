package data_visualizer_app.use_case.load_from_csv;

/**
 * The input boundary of the Load From Csv Use Case.
 */
public interface LoadFromCsvInputBoundary {
  /**
   * Execute the use case.
   *
   * @param filePathPayload carries the file path String.
   */
  void execute(LoadFromCsvInputData filePathPayload);
}
