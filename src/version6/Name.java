package version6;

import java.util.Objects;

public final class Name implements Cloneable {

    private String firstName;
    private String middleName;
    private String lastName;
    private String suffix;

    public Name(String firstName, String lastName) {
        this(firstName, "", lastName, "");
    }

    public Name(String firstName, String middleName, String lastName) {
        this(firstName, middleName, lastName, "");
    }

    public Name(String firstName, String middleName, String lastName, String suffix) {
        setFirstName(firstName);
        setMiddleName(middleName);
        setLastName(lastName);
        setSuffix(suffix);
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = requireText(firstName);
    }

    public String getMiddleName() {
        return middleName;
    }

    // A middle name is optional, so a missing value is stored as ""
    public void setMiddleName(String middleName) {
        this.middleName = (middleName == null) ? "" : middleName.trim();
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = requireText(lastName);
    }

    public String getSuffix() {
        return suffix;
    }

    public void setSuffix(String suffix) {
        this.suffix = (suffix == null) ? "" : suffix.trim();
    }

    // First and last names are required: null or blank is rejected
    private static String requireText(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Name fields cannot be empty");
        }
        return value.trim();
    }

    private String getMiddleInitial() {
        if (middleName.isEmpty()) {
            return "";
        }
        return middleName.charAt(0) + ".";
    }

    public void displayName() {
        System.out.println(this);
    }

    // Returns "lastName, firstName MI [suffix]", e.g. "Smith, Alice M." or "Jones, Bob C. Jr."
    @Override
    public String toString() {
        String full = lastName + ", " + firstName;
        String initial = getMiddleInitial();

        if (!initial.isEmpty()) {
            full = full + " " + initial;
        }
        if (!suffix.isEmpty()) {
            full = full + " " + suffix;
        }
        return full;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Name other = (Name) obj;
        return firstName.equals(other.firstName)
                && middleName.equals(other.middleName)
                && lastName.equals(other.lastName)
                && suffix.equals(other.suffix);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, middleName, lastName, suffix);
    }

    // All fields are immutable Strings, so super.clone() is already a full copy
    @Override
    public Name clone() {
        try {
            return (Name) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
