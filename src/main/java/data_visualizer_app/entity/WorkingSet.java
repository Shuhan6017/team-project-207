package data_visualizer_app.entity;

/**
 * The data the user is currently working on. Operations never change a {@link DataTable}; instead
 * the working set swaps in the table they return. It is also the originator in the Memento pattern:
 * it saves and restores snapshots of its data, kept in its own {@link OperationHistory}.
 */
public class WorkingSet {
  private DataTable data;
  private final OperationHistory history = new OperationHistory();

  /** Creates a working set holding the given data, with an empty history. */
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

  /** Returns a snapshot of the current data. */
  public WorkingSetMemento createMemento() {
    return new WorkingSetMemento(data);
  }

  /** Replaces the current data with the data saved in the snapshot. */
  public void restore(WorkingSetMemento memento) {
    this.data = memento.getData();
  }
}
