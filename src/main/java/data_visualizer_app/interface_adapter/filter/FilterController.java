package data_visualizer_app.interface_adapter.filter;

import data_visualizer_app.use_case.filter.ApplyOperationInputBoundary;
import data_visualizer_app.use_case.filter.ApplyOperationInputData;
import data_visualizer_app.use_case.filter.OperationType;
import java.util.HashMap;
import java.util.Map;

/**
 * Turns the user's selections into requests for the filter use case. Values are passed on as typed;
 * the use case validates them.
 */
public class FilterController {
  private final ApplyOperationInputBoundary interactor;

  /** Creates a controller that sends requests to the filter use case. */
  public FilterController(ApplyOperationInputBoundary interactor) {
    this.interactor = interactor;
  }

  /** Keeps only the rows where the column compares to the value with the operator. */
  public void filter(String column, String operator, String value) {
    final Map<String, String> parameters = new HashMap<>();
    parameters.put(ApplyOperationInputData.OPERATOR, operator);
    parameters.put(ApplyOperationInputData.VALUE, value);
    interactor.execute(
        new ApplyOperationInputData(OperationType.THRESHOLD_FILTER, column, parameters));
  }

  /** Replaces each value in the column with its natural log. */
  public void logTransform(String column) {
    interactor.execute(
        new ApplyOperationInputData(OperationType.LOG_TRANSFORM, column, new HashMap<>()));
  }

  /** Shows the current working set. */
  public void loadCurrentData() {
    interactor.loadCurrentData();
  }

  /** Undoes the last operation. */
  public void undo() {
    interactor.undo();
  }

  /** Restores the data as it was imported. */
  public void reset() {
    interactor.reset();
  }

  /** Returns to the graph screen. */
  public void switchToGraphView() {
    interactor.switchToGraphView();
  }

  /** Sorts the rows by the column in the given direction. */
  public void sort(String column, String direction) {
    final Map<String, String> parameters = new HashMap<>();
    parameters.put(ApplyOperationInputData.DIRECTION, direction);
    interactor.execute(new ApplyOperationInputData(OperationType.SORT, column, parameters));
  }
}
