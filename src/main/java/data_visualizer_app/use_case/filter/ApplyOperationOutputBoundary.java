package data_visualizer_app.use_case.filter;

/** Shows the results of the filter use case. */
public interface ApplyOperationOutputBoundary {
  void prepareSuccessView(ApplyOperationOutputData outputData);

  void prepareFailView(String errorMessage);

  void prepareSwitchToGraphView();
}
