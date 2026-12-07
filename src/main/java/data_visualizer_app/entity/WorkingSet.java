package data_visualizer_app.entity;

/**
 * The data the user is currently working on. Operations never change a
 * {@link DataTable}; instead the working set swaps in the table they return.
 * It is also the originator in the Memento pattern: it saves and restores
 * snapshots of its data, kept in its own {@link OperationHistory}.
 */
public class WorkingSet {
    private DataTable data;
    private final OperationHistory history = new OperationHistory();

    public WorkingSet(DataTable data) {
        this.data = data;
    }

    public DataTable getData() {
        return data;
    }

    public void setData(DataTable data) {
        this.data = data;
    }

    public OperationHistory getHistory() {
        return history;
    }

    public WorkingSetMemento createMemento() {
        return new WorkingSetMemento(data);
    }

    public void restore(WorkingSetMemento memento) {
        this.data = memento.getData();
    }
}
