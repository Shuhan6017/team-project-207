package data_visualizer_app.use_case.room;

import data_visualizer_app.entity.WorkingSet;

/**
 * The Data Access Interface of the Collaborative Room Trend Line Use Case.
 * This is for accessing the current WorkingSet.
 */
public interface RoomWorkingSetDataAccessInterface {
  /**
   * Get the current WorkingSet.
   *
   * @return the current WorkingSet.
   */
  WorkingSet getWorkingSet();
}
