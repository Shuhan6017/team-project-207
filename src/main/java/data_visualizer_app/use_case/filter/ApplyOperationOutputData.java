package data_visualizer_app.use_case.filter;

import java.util.List;

/**
 * The working set's contents after an operation, as plain data for the presenter.
 */
public class ApplyOperationOutputData {
    private final List<String> columnNames;
    private final List<List<Double>> rows;
    private final String message;
    private final boolean canUndo;

    public ApplyOperationOutputData(List<String> columnNames, List<List<Double>> rows, String message,
                                    boolean canUndo) {
        this.columnNames = columnNames;
        this.rows = rows;
        this.message = message;
        this.canUndo = canUndo;
    }

    public List<String> getColumnNames() {
        return columnNames;
    }

    public List<List<Double>> getRows() {
        return rows;
    }

    public int getRowCount() {
        return rows.size();
    }

    public String getMessage() {
        return message;
    }

    /** Whether there is an earlier version of the data to go back to. */
    public boolean canUndo() {
        return canUndo;
    }
}
