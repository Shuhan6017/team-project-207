package data_visualizer_app.interface_adapter.filter;

import java.util.Collections;
import java.util.List;

/** Everything the filter view displays. */
public class FilterState {
  private final List<String> columnNames;
  private final List<List<Double>> rows;
  private final String message;
  private final boolean success;
  private final boolean canUndo;

  /** Creates the state for when no data has been loaded. */
  public FilterState() {
    this(Collections.emptyList(), Collections.emptyList(), "", true, false);
  }

  /** Creates the state for the given data, message, and whether undo is available. */
  public FilterState(
      List<String> columnNames,
      List<List<Double>> rows,
      String message,
      boolean success,
      boolean canUndo) {
    this.columnNames = columnNames;
    this.rows = rows;
    this.message = message;
    this.success = success;
    this.canUndo = canUndo;
  }

  public List<String> getColumnNames() {
    return columnNames;
  }

  public List<List<Double>> getRows() {
    return rows;
  }

  public String getMessage() {
    return message;
  }

  public boolean isSuccess() {
    return success;
  }

  /** Returns whether there is an operation to undo. */
  public boolean canUndo() {
    return canUndo;
  }
}
