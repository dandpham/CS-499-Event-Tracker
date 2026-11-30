package com.zybooks.eventplanning_danpham;

/**
 * TaskListItem pairs a task with information the dashboard needs to show it,
 * such as whether it's overdue. The ViewModel decides this, not the screen.
 */
public class TaskListItem {

    private final MaintenanceTask task;
    private final boolean overdue;

    /**
     * @param task the task to show
     * @param overdue true if the ViewModel found it overdue
     */
    public TaskListItem(MaintenanceTask task, boolean overdue) {
        this.task = task;
        this.overdue = overdue;
    }

    /** @return the task to show */
    public MaintenanceTask getTask() {
        return task;
    }

    /** @return true if the card should show the task as overdue */
    public boolean isOverdue() {
        return overdue;
    }
}
