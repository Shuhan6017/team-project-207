package data_visualizer_app.use_case.load_from_csv;

import data_visualizer_app.entity.DataTable;
import data_visualizer_app.entity.WorkingSet;
import data_visualizer_app.interface_adapter.load_from_csv.LoadFromCsvOutputBoundary;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * The interactor of the Load From Csv Use Case.
 */
public class LoadFromCsvInteractor implements LoadFromCsvInputBoundary {
  private final LoadFromCsvDataAccessInterface loadFromCsvDataAccessObject;
  private final LoadFromCsvOutputBoundary loadFromCsvPresenter;

  /**
   * Instantiate a new LoadFromCsvInteractor.
   *
   * @param loadFromCsvDataAccessObject is a LoadFromCsvDataAccessInterface.
   * @param loadFromCsvPresenter is a LoadFromCsvOutputBoundary.
   */
  public LoadFromCsvInteractor(LoadFromCsvDataAccessInterface loadFromCsvDataAccessObject,
                               LoadFromCsvOutputBoundary loadFromCsvPresenter) {
    this.loadFromCsvDataAccessObject = loadFromCsvDataAccessObject;
    this.loadFromCsvPresenter = loadFromCsvPresenter;
  }

  @Override
  public void execute(LoadFromCsvInputData filePathPayload) {
    String filePath = filePathPayload.getFilePath();

    // Failure Checks, then call loadFromCSVPresenter.prepareFailView(msg);
    // Check if .csv
    if (checkNotCsv(filePath)) {
      this.loadFromCsvPresenter.prepareFailView("File is not of type .csv.");
      return;
    }

    DataTable csvContentPayload = this.loadCsv(filePath);

    // Check if CSV content is loaded correctly
    if (csvContentPayload == null) {
      this.loadFromCsvPresenter.prepareFailView("Failed to load contents from .csv.");
      return;
    }

    // Store the data so the other use cases (filter, graph, export) can use it
    this.loadFromCsvDataAccessObject.saveWorkingSet(new WorkingSet(csvContentPayload));

    this.loadFromCsvPresenter.prepareSuccessView(new LoadFromCsvOutputData(
            csvContentPayload.getColumnNames(), csvContentPayload.getRowCount()));
  }

  private boolean checkNotCsv(String filePath) {
    int filePathLength = filePath.length();
    StringBuilder fileExtensionBuilder = new StringBuilder();

    for (int index = filePathLength - 1; index >= 0; index--) {
      if (filePath.charAt(index) == '.') {
        break;
      }

      fileExtensionBuilder.insert(0, filePath.charAt(index));
    }

    return !fileExtensionBuilder.toString().equals("csv");
  }

  /**
   * Reads the Csv into a DataTable. The first line is the column names.
   * Returns null if the file can't be read, has no header, or has a non-numeric
   * value or a row with the wrong number of values.
   */
  private DataTable loadCsv(String filePath) {
    final List<String> columnNames = new ArrayList<>();
    final List<List<Double>> rows = new ArrayList<>();

    try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
      String header = br.readLine();
      if (header == null || header.trim().isEmpty()) {
        return null;
      }

      for (String name : header.split(",")) {
        columnNames.add(name.trim());
      }

      String line;
      while ((line = br.readLine()) != null) {
        if (line.trim().isEmpty()) {
          continue;
        }

        String[] row = line.split(",");
        List<Double> values = new ArrayList<>();
        for (String s : row) {
          if (!s.trim().matches("^-?(\\d+(\\.\\d*)?|\\.\\d+)$")) {
            return null;
          }

          values.add(Double.parseDouble(s.trim()));
        }

        rows.add(values);
      }

      return new DataTable(columnNames, rows);
    } catch (IOException | IllegalArgumentException e) {
      // IllegalArgumentException: a row had a different number of values than the header
      return null;
    }
  }
}
