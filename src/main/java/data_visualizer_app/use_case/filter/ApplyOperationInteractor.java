package data_visualizer_app.use_case.filter;

import data_visualizer_app.entity.DataTable;
import data_visualizer_app.entity.InvalidOperationException;
import data_visualizer_app.entity.OperationHistory;
import data_visualizer_app.entity.WorkingSet;
import data_visualizer_app.entity.operation.DataOperation;

/**
 * Applies one operation to the working set. A failed operation leaves the
 * working set unchanged. Successful operations can be undone one at a time,
 * or all at once with reset.
 */
public class ApplyOperationInteractor implements ApplyOperationInputBoundary {
    private final WorkingSetDataAccessInterface dataAccessObject;
    private final DataOperationFactory operationFactory;
    private final ApplyOperationOutputBoundary presenter;

    public ApplyOperationInteractor(WorkingSetDataAccessInterface dataAccessObject,
                                    DataOperationFactory operationFactory,
                                    ApplyOperationOutputBoundary presenter) {
        this.dataAccessObject = dataAccessObject;
        this.operationFactory = operationFactory;
        this.presenter = presenter;
    }

    @Override
    public void execute(ApplyOperationInputData inputData) {
        final WorkingSet workingSet = dataAccessObject.getWorkingSet();
        if (workingSet == null) {
            presenter.prepareFailView("No dataset loaded.");
            return;
        }

        final DataTable result;
        try {
            final DataOperation operation = operationFactory.create(inputData);
            result = operation.apply(workingSet.getData());
        } catch (InvalidOperationException e) {
            presenter.prepareFailView(e.getMessage());
            return;
        }

        // Save a snapshot first, so this operation can be undone.
        workingSet.getHistory().push(workingSet.createMemento());
        workingSet.setData(result);
        dataAccessObject.saveWorkingSet(workingSet);

        final String message;
        if (result.isEmpty()) {
            message = "No matching records found.";
        } else {
            message = "Operation applied: " + result.getRowCount() + " rows.";
        }
        presenter.prepareSuccessView(toOutputData(workingSet, message));
    }

    @Override
    public void loadCurrentData() {
        final WorkingSet workingSet = dataAccessObject.getWorkingSet();
        if (workingSet == null) {
            presenter.prepareFailView("No dataset loaded. Import a CSV file first.");
            return;
        }
        presenter.prepareSuccessView(toOutputData(workingSet, ""));
    }

    @Override
    public void undo() {
        restoreSnapshot(false, "Undid last operation");
    }

    @Override
    public void reset() {
        restoreSnapshot(true, "Reset to original data");
    }

    @Override
    public void switchToGraphView() {
        presenter.prepareSwitchToGraphView();
    }

    /**
     * Restores the most recent snapshot, or the oldest one (the imported data) if toOriginal is true.
     */
    private void restoreSnapshot(boolean toOriginal, String messageStart) {
        final WorkingSet workingSet = dataAccessObject.getWorkingSet();
        if (workingSet == null) {
            presenter.prepareFailView("No dataset loaded. Import a CSV file first.");
            return;
        }
        final OperationHistory history = workingSet.getHistory();
        if (history.isEmpty()) {
            presenter.prepareFailView("Nothing to undo.");
            return;
        }

        if (toOriginal) {
            workingSet.restore(history.popAll());
        } else {
            workingSet.restore(history.pop());
        }
        dataAccessObject.saveWorkingSet(workingSet);

        final String message = messageStart + ": " + workingSet.getData().getRowCount() + " rows.";
        presenter.prepareSuccessView(toOutputData(workingSet, message));
    }

    private static ApplyOperationOutputData toOutputData(WorkingSet workingSet, String message) {
        final DataTable table = workingSet.getData();
        return new ApplyOperationOutputData(table.getColumnNames(), table.getRows(), message,
                !workingSet.getHistory().isEmpty());
    }
}
