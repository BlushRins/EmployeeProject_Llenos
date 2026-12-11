package version6;

import java.util.Objects;

public final class MyDate implements Cloneable {

    private static final String[] MONTH_NAMES = {
            "Jan", "Feb", "Mar", "Apr", "May", "Jun",
            "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
    };

    private int day;
    private int month;
    private int year;

    public MyDate(int day, int month, int year) {
        validate(day, month, year);
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        validate(day, month, year);
        this.day = day;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        validate(day, month, year);
        this.month = month;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        validate(day, month, year);
        this.year = year;
    }

    // Checks the whole date at once, so a change can never leave it invalid (e.g. 31 Feb)
    private static void validate(int day, int month, int year) {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Invalid month. Value must be from 1 to 12.");
        }
        if (year <= 1900) {
            throw new IllegalArgumentException("Invalid year. Value must be after 1900.");
        }
        if (day < 1 || day > daysInMonth(month, year)) {
            throw new IllegalArgumentException("Invalid day for the specified month.");
        }
    }

    private static int daysInMonth(int month, int year) {
        switch (month) {
            case 4: case 6: case 9: case 11:
                return 30;
            case 2:
                return isLeapYear(year) ? 29 : 28;
            default:
                return 31;
        }
    }

    private static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    // Returns the 3-letter month name, e.g. 9 -> "Sep"
    public static String getMonthName(int month) {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Invalid month. Value must be from 1 to 12.");
        }
        return MONTH_NAMES[month - 1];
    }

    public void displayDate() {
        System.out.println(this);
    }

    // Returns "DD Mon YYYY", e.g. "18 Sep 2026"
    @Override
    public String toString() {
        return String.format("%02d %s %04d", day, getMonthName(month), year);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MyDate other = (MyDate) obj;
        return day == other.day && month == other.month && year == other.year;
    }

    @Override
    public int hashCode() {
        return Objects.hash(day, month, year);
    }

    // All fields are primitives, so super.clone() is already a full copy
    @Override
    public MyDate clone() {
        try {
            return (MyDate) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
