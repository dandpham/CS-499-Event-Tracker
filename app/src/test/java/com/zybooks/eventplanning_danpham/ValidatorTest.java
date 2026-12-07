package com.zybooks.eventplanning_danpham;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

import java.time.LocalDateTime;

/**
 * Unit tests for the Validator class
 */
public class ValidatorTest {

    // A fixed "current time" so the tests always give the same result
    private static final LocalDateTime NOW = LocalDateTime.of(2026, 11, 12, 9, 0);

    private static final String TAIL_ERROR =
            "Tail number must be 2 to 10 letters, numbers, or dashes";

    // ===== Login tests =====

    /** A valid username and password pass */
    @Test
    public void checkLogin_validInput_returnsNull() {
        assertNull(Validator.checkLogin("dan", "secret1"));
    }

    /** A password under 6 characters is rejected */
    @Test
    public void checkLogin_shortPassword_returnsError() {
        assertEquals("Password must be at least 6 characters",
                Validator.checkLogin("dan", "12345"));
    }

    /** An empty username is rejected */
    @Test
    public void checkLogin_emptyUsername_returnsError() {
        assertEquals("Please enter a username",
                Validator.checkLogin("", "123456"));
    }

    /** A missing username is rejected */
    @Test
    public void checkLogin_nullUsername_returnsError() {
        assertEquals("Please enter a username",
                Validator.checkLogin(null, "123456"));
    }

    /** A username under 3 characters is rejected */
    @Test
    public void checkLogin_shortUsername_returnsError() {
        assertEquals("Username must be at least 3 characters",
                Validator.checkLogin("da", "123456"));
    }

    /** Boundary: a 3-character username is allowed */
    @Test
    public void checkLogin_threeCharUsername_returnsNull() {
        assertNull(Validator.checkLogin("cam", "123456"));
    }

    /** An empty password is rejected */
    @Test
    public void checkLogin_emptyPassword_returnsError() {
        assertEquals("Please enter a password",
                Validator.checkLogin("dan", ""));
    }

    /** Boundary: a 6-character password is allowed */
    @Test
    public void checkLogin_sixCharPassword_returnsNull() {
        assertNull(Validator.checkLogin("dan", "234556"));
    }

    // ===== Task tests =====

    /** A complete task due in the future passes */
    @Test
    public void checkTask_futureTask_returnsNull() {
        assertNull(Validator.checkTask("Engine inspection", "N12345", "12/15/2026", "01:30 PM", NOW));
    }

    /** A new task due in the past is rejected */
    @Test
    public void checkTask_pastDate_returnsError() {
        assertEquals("Date and time can't be in the past",
                Validator.checkTask("Engine inspection", "N12345", "11/01/2026", "01:30 PM", NOW));
    }

    /** A past date is allowed when editing an existing task */
    @Test
    public void checkTask_pastDateWhenEditing_returnsNull() {
        // Existing tasks can be overdue, so editing allows past dates
        assertNull(Validator.checkTask("Engine inspection", "N12345", "11/01/2026", "01:30 PM",
                LocalDateTime.MIN));
    }

    /** A blank task name is rejected */
    @Test
    public void checkTask_blankName_returnsError() {
        assertEquals("Task name is required",
                Validator.checkTask("", "N12345", "12/15/2026", "01:30 PM", NOW));
    }

    /** A name of only spaces is rejected */
    @Test
    public void checkTask_spacesOnlyName_returnsError() {
        assertEquals("Task name is required",
                Validator.checkTask("   ", "N12345", "12/15/2026", "01:30 PM", NOW));
    }

    /** A missing tail number is rejected */
    @Test
    public void checkTask_missingTailNumber_returnsError() {
        assertEquals("Tail number is required",
                Validator.checkTask("Engine inspection", "", "12/15/2026", "01:30 PM", NOW));
    }

    /** A tail number with a space is rejected */
    @Test
    public void checkTask_tailNumberWithSpace_returnsError() {
        assertEquals(TAIL_ERROR,
                Validator.checkTask("Engine inspection", "N12 345", "12/15/2026", "01:30 PM", NOW));
    }

    /** A tail number over 10 characters is rejected */
    @Test
    public void checkTask_tailNumberTooLong_returnsError() {
        // 11 characters, one over the limit
        assertEquals(TAIL_ERROR,
                Validator.checkTask("Engine inspection", "N123456789X", "12/15/2026", "01:30 PM", NOW));
    }

    /** A 1-character tail number is rejected */
    @Test
    public void checkTask_tailNumberTooShort_returnsError() {
        assertEquals(TAIL_ERROR,
                Validator.checkTask("Engine inspection", "N", "12/15/2026", "01:30 PM", NOW));
    }

    /** A military tail number with a dash, such as 165-432, is allowed */
    @Test
    public void checkTask_militaryTailNumberWithDash_returnsNull() {
        assertNull(Validator.checkTask("Engine inspection", "165-432", "12/15/2026", "01:30 PM", NOW));
    }

    /** A missing date is rejected */
    @Test
    public void checkTask_missingDate_returnsError() {
        assertEquals("Please select a date",
                Validator.checkTask("Engine inspection", "N12345", "", "01:30 PM", NOW));
    }

    /** A missing time is rejected */
    @Test
    public void checkTask_missingTime_returnsError() {
        assertEquals("Please select a time",
                Validator.checkTask("Engine inspection", "N12345", "12/15/2026", "", NOW));
    }

    /** A date in the wrong format is rejected */
    @Test
    public void checkTask_badDateFormat_returnsError() {
        assertEquals("Invalid date or time",
                Validator.checkTask("Engine inspection", "N12345", "2026-12-15", "01:30 PM", NOW));
    }

    /** Boundary: a task due at the current minute is allowed */
    @Test
    public void checkTask_exactlyNow_returnsNull() {
        // Boundary test: a task due at the current minute is not in the past
        assertNull(Validator.checkTask("Engine inspection", "N12345", "11/12/2026", "09:00 AM", NOW));
    }

    // ===== Repeat interval tests =====

    private static final String REPEAT_RANGE_ERROR = "Repeat interval must be between 1 and 3650 days";

    /** A blank repeat interval is allowed and means no repeat */
    @Test
    public void checkRepeatDays_blank_returnsNull() {
        // Blank means the task doesn't repeat
        assertNull(Validator.checkRepeatDays(""));
        assertNull(Validator.checkRepeatDays("   "));
        assertNull(Validator.checkRepeatDays(null));
    }

    /** A normal repeat interval passes */
    @Test
    public void checkRepeatDays_validNumber_returnsNull() {
        assertNull(Validator.checkRepeatDays("30"));
    }

    /** Boundary: 1 and 3650 days pass; 0 and 3651 are rejected */
    @Test
    public void checkRepeatDays_boundaries() {
        assertNull(Validator.checkRepeatDays("1"));
        assertNull(Validator.checkRepeatDays("3650"));
        assertEquals(REPEAT_RANGE_ERROR, Validator.checkRepeatDays("0"));
        assertEquals(REPEAT_RANGE_ERROR, Validator.checkRepeatDays("3651"));
    }

    /** A decimal or a word is rejected */
    @Test
    public void checkRepeatDays_notANumber_returnsError() {
        assertEquals("Repeat interval must be a whole number of days", Validator.checkRepeatDays("30.5"));
        assertEquals("Repeat interval must be a whole number of days", Validator.checkRepeatDays("monthly"));
    }

    // ===== Aircraft model tests =====

    /** A blank or normal-length model passes */
    @Test
    public void checkAircraftModel_blankOrShort_returnsNull() {
        assertNull(Validator.checkAircraftModel(""));
        assertNull(Validator.checkAircraftModel(null));
        assertNull(Validator.checkAircraftModel("F/A-18C Hornet"));
    }

    /** A model over 30 characters is rejected */
    @Test
    public void checkAircraftModel_tooLong_returnsError() {
        assertEquals("Aircraft model must be 30 characters or less",
                Validator.checkAircraftModel("1234567890123456789012345678901"));
    }

    // ===== Password change tests =====

    /** A valid password change passes */
    @Test
    public void checkNewPassword_valid_returnsNull() {
        assertNull(Validator.checkNewPassword("oldpass1", "newpass1", "newpass1"));
    }

    /** The current password is required */
    @Test
    public void checkNewPassword_missingCurrent_returnsError() {
        assertEquals("Please enter your current password",
                Validator.checkNewPassword("", "newpass1", "newpass1"));
    }

    /** A new password under 6 characters is rejected */
    @Test
    public void checkNewPassword_tooShort_returnsError() {
        assertEquals("New password must be at least 6 characters",
                Validator.checkNewPassword("oldpass1", "abc", "abc"));
    }

    /** The new password and its confirmation must match */
    @Test
    public void checkNewPassword_confirmMismatch_returnsError() {
        assertEquals("New passwords don't match",
                Validator.checkNewPassword("oldpass1", "newpass1", "newpass2"));
    }

    /** The new password must differ from the current one */
    @Test
    public void checkNewPassword_sameAsCurrent_returnsError() {
        assertEquals("New password must be different from the current one",
                Validator.checkNewPassword("oldpass1", "oldpass1", "oldpass1"));
    }
}
