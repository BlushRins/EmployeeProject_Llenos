package version6;

import java.util.Objects;

public abstract class Employee implements Cloneable {

    public static final double BIRTHDAY_INCENTIVE = 5000.00;

    private final int empID;
    private Name empName;
    private MyDate birthDate;
    private MyDate dateHired;

    // Stores copies, so the caller's Name/MyDate objects can't change this employee later
    public Employee(int empID, Name empName, MyDate birthDate, MyDate dateHired) {
        this.empID = empID;
        setEmpName(empName);
        setBirthDate(birthDate);
        setDateHired(dateHired);
    }

    public final int getEmpID() {
        return empID;
    }

    // Getters hand out copies so outside code can't edit the internal objects
    public Name getEmpName() {
        return empName.clone();
    }

    public void setEmpName(Name empName) {
        if (empName == null) {
            throw new NullPointerException("Employee name cannot be null");
        }
        this.empName = empName.clone();
    }

    public MyDate getBirthDate() {
        return birthDate.clone();
    }

    public void setBirthDate(MyDate birthDate) {
        if (birthDate == null) {
            throw new NullPointerException("Birth date cannot be null");
        }
        this.birthDate = birthDate.clone();
    }

    public MyDate getDateHired() {
        return dateHired.clone();
    }

    public void setDateHired(MyDate dateHired) {
        if (dateHired == null) {
            throw new NullPointerException("Date hired cannot be null");
        }
        this.dateHired = dateHired.clone();
    }

    // Sealed business rule: ₱5,000 when the payroll month is the birth month
    public final double getBirthdayBonus(int currentMonth) {
        if (birthDate.getMonth() == currentMonth) {
            return BIRTHDAY_INCENTIVE;
        }
        return 0;
    }

    // Every subclass must supply its own pay formula
    public abstract double computeSalary(int currentMonth);

    // Regular earnings without the birthday incentive
    public abstract double computeSalary();

    public abstract void displayEmployee();

    // Shared first line used by each subclass's displayEmployee()
    protected void displayIdentity() {
        System.out.printf("ID: %d | Name: %s | DOB: %s | Hired: %s%n",
                empID, empName, birthDate, dateHired);
    }

    @Override
    public String toString() {
        return String.format("Employee [ID: %d, Name: %s, DOB: %s, Hired: %s]",
                empID, empName, birthDate, dateHired);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Employee other = (Employee) obj;
        return empID == other.empID
                && empName.equals(other.empName)
                && birthDate.equals(other.birthDate)
                && dateHired.equals(other.dateHired);
    }

    @Override
    public int hashCode() {
        return Objects.hash(empID, empName, birthDate, dateHired);
    }

    // Deep copy: the Name and MyDate objects are cloned too
    @Override
    public Employee clone() {
        try {
            Employee copy = (Employee) super.clone();
            copy.empName = empName.clone();
            copy.birthDate = birthDate.clone();
            copy.dateHired = dateHired.clone();
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
