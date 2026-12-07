package data_visualizer_app.interface_adapter.filter;

import data_visualizer_app.interface_adapter.ViewManagerModel;
import data_visualizer_app.interface_adapter.data_to_visualization.DataToVisualizationViewModel;
import data_visualizer_app.use_case.filter.ApplyOperationOutputBoundary;
import data_visualizer_app.use_case.filter.ApplyOperationOutputData;

/** Turns the filter use case's results into the filter view's state. */
public class FilterPresenter implements ApplyOperationOutputBoundary {
  private final FilterViewModel viewModel;
  private final ViewManagerModel viewManagerModel;

  /** Creates a presenter that updates the filter view and switches screens. */
  public FilterPresenter(FilterViewModel viewModel, ViewManagerModel viewManagerModel) {
    this.viewModel = viewModel;
    this.viewManagerModel = viewManagerModel;
  }

  @Override
  public void prepareSuccessView(ApplyOperationOutputData outputData) {
    viewModel.setState(
        new FilterState(
            outputData.getColumnNames(),
            outputData.getRows(),
            outputData.getMessage(),
            true,
            outputData.canUndo()));
  }

  /** Shows the error and keeps the data (and undo state) that is already displayed. */
  @Override
  public void prepareFailView(String errorMessage) {
    final FilterState current = viewModel.getState();
    viewModel.setState(
        new FilterState(
            current.getColumnNames(), current.getRows(), errorMessage, false, current.canUndo()));
  }

  @Override
  public void prepareSwitchToGraphView() {
    viewManagerModel.setState(DataToVisualizationViewModel.VIEW_NAME);
    viewManagerModel.notifyViewChanged();
  }
}
