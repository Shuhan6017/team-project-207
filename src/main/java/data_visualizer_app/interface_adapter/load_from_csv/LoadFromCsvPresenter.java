package data_visualizer_app.interface_adapter.load_from_csv;

import data_visualizer_app.interface_adapter.ViewManagerModel;
import data_visualizer_app.interface_adapter.data_to_visualization.DataToVisualizationViewModel;
import data_visualizer_app.use_case.load_from_csv.LoadFromCsvOutputData;

/**
 * The presenter of the Load From Csv Use Case.
 */
public class LoadFromCsvPresenter implements LoadFromCsvOutputBoundary {
  private final LoadFromCsvViewModel loadFromCsvViewModel;
  private final ViewManagerModel viewManagerModel;

  /**
   * Instantiate a new LoadFromCsvPresenter object.
   *
   * @param loadFromCsvViewModel is a LoadFromCsvViewModel.
   * @param viewManagerModel is a ViewManagerModel.
   */
  public LoadFromCsvPresenter(LoadFromCsvViewModel loadFromCsvViewModel,
                              ViewManagerModel viewManagerModel) {
    this.loadFromCsvViewModel = loadFromCsvViewModel;
    this.viewManagerModel = viewManagerModel;
  }

  @Override
  public void prepareSuccessView(LoadFromCsvOutputData csvContentPayload) {
    this.loadFromCsvViewModel.notifyStateChanged();
    this.viewManagerModel.setState(DataToVisualizationViewModel.VIEW_NAME);
    this.viewManagerModel.notifyViewChanged();
  }

  @Override
  public void prepareFailView(String msg) {
    this.loadFromCsvViewModel.notifyStateChanged();
  }
}
