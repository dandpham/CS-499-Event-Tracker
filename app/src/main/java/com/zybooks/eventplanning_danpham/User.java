package com.zybooks.eventplanning_danpham;

/**
 * User represents a logged-in user account.
 * It no longer holds a password. Passwords are only hashed and checked
 * inside DatabaseHelper, so they never travel through the rest of the app.
 */
public class User {
    private final int userId;
    private final String username;

    /**
     * @param userId the user's database ID
     * @param username the user's username
     */
    public User(int userId, String username) {
        this.userId = userId;
        this.username = username;
    }

    /** @return the user's database ID */
    public int getUserId() {
        return userId;
    }

    /** @return the user's username */
    public String getUsername() {
        return username;
    }
}
