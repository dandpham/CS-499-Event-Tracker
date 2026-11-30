package com.zybooks.eventplanning_danpham;

/**
 * AuditEntry is one row of the audit log: who did what to a task, and when.
 * Entries are never changed after they are saved.
 */
public class AuditEntry {

    // Actions recorded in the log
    public static final String ACTION_CREATED = "CREATED";
    public static final String ACTION_UPDATED = "UPDATED";
    public static final String ACTION_SIGNED_OFF = "SIGNED_OFF";
    public static final String ACTION_DELETED = "DELETED";
    public static final String ACTION_MIGRATED = "MIGRATED";

    private final long auditId;
    private final int taskId;
    private final int userId;
    private final String username;   // For display only; not part of the hash
    private final String action;
    private final String details;
    private final long createdAt;
    private final String prevHash;
    private final String entryHash;

    public AuditEntry(long auditId, int taskId, int userId, String username, String action,
                      String details, long createdAt, String prevHash, String entryHash) {
        this.auditId = auditId;
        this.taskId = taskId;
        this.userId = userId;
        this.username = username;
        this.action = action;
        this.details = details;
        this.createdAt = createdAt;
        this.prevHash = prevHash;
        this.entryHash = entryHash;
    }

    /** @return the entry's ID, which also gives its order in the log */
    public long getAuditId() {
        return auditId;
    }

    /** @return the ID of the task this entry is about */
    public int getTaskId() {
        return taskId;
    }

    /** @return the ID of the user who made the change */
    public int getUserId() {
        return userId;
    }

    /** @return the username of who made the change, for display */
    public String getUsername() {
        return username;
    }

    /** @return what happened, such as CREATED or SIGNED_OFF */
    public String getAction() {
        return action;
    }

    /** @return the plain-English details of the change */
    public String getDetails() {
        return details;
    }

    /** @return when the change happened, as a timestamp */
    public long getCreatedAt() {
        return createdAt;
    }

    /** @return the hash of the entry before this one */
    public String getPrevHash() {
        return prevHash;
    }

    /** @return this entry's own hash */
    public String getEntryHash() {
        return entryHash;
    }
}
