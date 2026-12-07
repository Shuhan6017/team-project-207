package data_visualizer_app.use_case.load_from_csv;

/**
 * The Input Data of the Load from Csv Use Case.
 */
public class LoadFromCsvInputData {
  private final String filePath;

  /**
   * Instantiate a LoadFromCsvInputData.
   *
   * @param filePath is the file path of the csv file.
   */
  public LoadFromCsvInputData(String filePath) {
    this.filePath = filePath;
  }

  /**
   * Return the file path.
   *
   * @return the file path.
   */
  public String getFilePath() {
    return filePath;
  }
}
