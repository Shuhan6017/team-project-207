package data_visualizer_app.entity;

/**
 * A saved copy of a working set's data (the memento in the Memento pattern).
 * Only {@link WorkingSet} can create one or read what is inside it.
 * Tables never change, so keeping a reference to one is a safe snapshot.
 */
public final class WorkingSetMemento {
    private final DataTable data;

    WorkingSetMemento(DataTable data) {
        this.data = data;
    }

    DataTable getData() {
        return data;
    }
}
