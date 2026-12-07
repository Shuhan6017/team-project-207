package data_visualizer_app.use_case.filter;

/** Shows the results of the filter use case. */
public interface ApplyOperationOutputBoundary {
  /** Shows the working set after a successful action. */
  void prepareSuccessView(ApplyOperationOutputData outputData);

  /** Shows why an action failed. */
  void prepareFailView(String errorMessage);

  /** Switches to the graph screen. */
  void prepareSwitchToGraphView();
}
