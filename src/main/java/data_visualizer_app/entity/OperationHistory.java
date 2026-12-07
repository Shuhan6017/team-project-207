package data_visualizer_app.entity;

import java.util.ArrayList;
import java.util.List;

/**
 * The snapshots saved before each operation, oldest first (the caretaker in the Memento pattern).
 * It never looks inside a snapshot. Check {@link #isEmpty()} before calling {@link #pop()} or
 * {@link #popAll()}.
 */
public class OperationHistory {
  private final List<WorkingSetMemento> mementos = new ArrayList<>();

  /** Saves a snapshot as the most recent one. */
  public void push(WorkingSetMemento memento) {
    mementos.add(memento);
  }

  /** Removes and returns the most recent snapshot. */
  public WorkingSetMemento pop() {
    return mementos.remove(mementos.size() - 1);
  }

  /** Returns the oldest snapshot and removes all of them. */
  public WorkingSetMemento popAll() {
    final WorkingSetMemento oldest = mementos.get(0);
    mementos.clear();
    return oldest;
  }

  public boolean isEmpty() {
    return mementos.isEmpty();
  }
}
