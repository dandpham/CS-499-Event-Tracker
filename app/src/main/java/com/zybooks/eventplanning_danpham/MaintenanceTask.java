package com.zybooks.eventplanning_danpham;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

/**
 * MaintenanceTask represents one aircraft maintenance task.
 */
public class MaintenanceTask {

    // Task types
    public static final String TYPE_INSPECTION = "Inspection";
    public static final String TYPE_REPAIR = "Repair";
    public static final String TYPE_PART_REPLACEMENT = "Part Replacement";
    public static final String TYPE_PERIODIC = "Periodic Maintenance";
    public static final String[] TASK_TYPES = {
            TYPE_INSPECTION, TYPE_REPAIR, TYPE_PART_REPLACEMENT, TYPE_PERIODIC
    };

    // Task statuses
    public static final String STATUS_OPEN = "Open";
    public static final String STATUS_COMPLETE = "Complete";

    // Tail number used for old events that had no location
    public static final String UNASSIGNED = "UNASSIGNED";

    private int taskId;
    private int userId;
    private String taskName;
    private String dueDate;
    private String dueTime;
    private String tailNumber;
    private String notes;
    private String taskType = TYPE_INSPECTION;
    private String status = STATUS_OPEN;

    // Added in the Databases enhancement
    private String aircraftModel;      // Optional, such as "Cessna 172"
    private boolean needsReview;       // Set for tasks moved from old data that need checking
    private Integer repeatDays;        // Days between recurring tasks, or null if it doesn't repeat
    private String signedOffBy;        // Username of who signed it off, or null
    private Long signedOffAt;          // When it was signed off, or null

    // Constructor for creating new tasks
    public MaintenanceTask(int userId, String taskName, String dueDate, String dueTime,
                           String tailNumber, String notes) {
        this.userId = userId;
        this.taskName = taskName;
        this.dueDate = dueDate;
        this.dueTime = dueTime;
        this.tailNumber = tailNumber;
        this.notes = notes;
    }

    // Constructor for existing tasks with ID
    public MaintenanceTask(int taskId, int userId, String taskName, String dueDate,
                           String dueTime, String tailNumber, String notes) {
        this(userId, taskName, dueDate, dueTime, tailNumber, notes);
        this.taskId = taskId;
    }

    /**
     * @return true if signing this task off creates the next one
     */
    public boolean isRecurring() {
        return repeatDays != null && repeatDays > 0;
    }

    /**
     * @return true if the task has been completed
     */
    public boolean isComplete() {
        return STATUS_COMPLETE.equals(status);
    }

    /**
     * Combine the due date and time into one LocalDateTime
     * @return the due date and time, or null if they can't be read
     */
    public LocalDateTime getDueDateTime() {
        try {
            return LocalDateTime.parse(dueDate + " " + dueTime, AppConstants.DUE_DATE_TIME_FORMAT);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    // Getters and setters
    public int getTaskId() {
        return taskId;
    }

    /** Set the task's ID after the database assigns one */
    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    /** @return the ID of the user who owns the task */
    public int getUserId() {
        return userId;
    }

    /** Set the ID of the user who owns the task */
    public void setUserId(int userId) {
        this.userId = userId;
    }

    /** @return the task's name */
    public String getTaskName() {
        return taskName;
    }

    /** Set the task's name */
    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    /** @return the due date as text, such as "12/15/2026" */
    public String getDueDate() {
        return dueDate;
    }

    /** Set the due date as text, such as "12/15/2026" */
    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    /** @return the due time as text, such as "01:30 PM" */
    public String getDueTime() {
        return dueTime;
    }

    /** Set the due time as text, such as "01:30 PM" */
    public void setDueTime(String dueTime) {
        this.dueTime = dueTime;
    }

    /** @return the task's tail number */
    public String getTailNumber() {
        return tailNumber;
    }

    /** Set the task's tail number */
    public void setTailNumber(String tailNumber) {
        this.tailNumber = tailNumber;
    }

    /** @return the task's notes */
    public String getNotes() {
        return notes;
    }

    /** Set the task's notes */
    public void setNotes(String notes) {
        this.notes = notes;
    }

    /** @return the task type, such as Inspection or Repair */
    public String getTaskType() {
        return taskType;
    }

    /** Set the task type, such as Inspection or Repair */
    public void setTaskType(String taskType) {
        this.taskType = taskType;
    }

    /** @return Open or Complete */
    public String getStatus() {
        return status;
    }

    /** Set the status to Open or Complete */
    public void setStatus(String status) {
        this.status = status;
    }

    /** @return the aircraft model, such as "Cessna 172", or null */
    public String getAircraftModel() {
        return aircraftModel;
    }

    /** Set the optional aircraft model */
    public void setAircraftModel(String aircraftModel) {
        this.aircraftModel = aircraftModel;
    }

    /** @return true if the task was flagged for review during the database upgrade */
    public boolean isNeedsReview() {
        return needsReview;
    }

    /** Set whether the task is flagged for review */
    public void setNeedsReview(boolean needsReview) {
        this.needsReview = needsReview;
    }

    /** @return the days between recurring tasks, or null if it doesn't repeat */
    public Integer getRepeatDays() {
        return repeatDays;
    }

    /** Set the days between recurring tasks, or null if it doesn't repeat */
    public void setRepeatDays(Integer repeatDays) {
        this.repeatDays = repeatDays;
    }

    /** @return the username of who signed it off, or null */
    public String getSignedOffBy() {
        return signedOffBy;
    }

    /** Set the username of who signed it off */
    public void setSignedOffBy(String signedOffBy) {
        this.signedOffBy = signedOffBy;
    }

    /** @return when it was signed off as a timestamp, or null */
    public Long getSignedOffAt() {
        return signedOffAt;
    }

    /** Set when it was signed off, as a timestamp */
    public void setSignedOffAt(Long signedOffAt) {
        this.signedOffAt = signedOffAt;
    }
}
