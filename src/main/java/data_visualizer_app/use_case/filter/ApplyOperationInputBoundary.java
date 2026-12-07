package data_visualizer_app.use_case.filter;

public interface ApplyOperationInputBoundary {
    void execute(ApplyOperationInputData inputData);

    /** Shows the current working set without changing it. */
    void loadCurrentData();

    /** Restores the data from before the last operation. */
    void undo();

    /** Restores the data as it was first imported. */
    void reset();

    void switchToGraphView();
}
