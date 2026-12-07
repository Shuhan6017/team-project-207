package data_visualizer_app.use_case.filter;

/** The actions the filter view can ask the filter use case to perform. */
public interface ApplyOperationInputBoundary {
  /** Applies the requested operation to the working set. */
  void execute(ApplyOperationInputData inputData);

  /** Shows the current working set without changing it. */
  void loadCurrentData();

  /** Restores the data from before the last operation. */
  void undo();

  /** Restores the data as it was first imported. */
  void reset();

  /** Returns to the graph screen. */
  void switchToGraphView();
}
