package data_visualizer_app.use_case.load_from_csv;

import java.util.List;

/**
 * The Output Data of the Load From Csv Use Case.
 */
public class LoadFromCsvOutputData {
  private final List<String> columnNames;
  private final int rowCount;

  /**
   * Instantiate a new LoadFromCsvOutputData object.
   *
   * @param columnNames is the list of the names of columns.
   * @param rowCount is the number of the rows the csv has.
   */
  public LoadFromCsvOutputData(List<String> columnNames,
                               int rowCount) {
    this.columnNames = columnNames;
    this.rowCount = rowCount;
  }

  /**
   * Return the column names.
   *
   * @return the column names.
   */
  public List<String> getColumnNames() {
    return this.columnNames;
  }

  /**
   * Return the row count.
   *
   * @return the row count.
   */
  public int getRowCount() {
    return this.rowCount;
  }
}
