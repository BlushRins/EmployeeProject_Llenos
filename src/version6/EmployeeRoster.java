package version6;

import java.util.ArrayList;

public class EmployeeRoster {
    private final ArrayList<Employee> empList;

    public EmployeeRoster() {
        this.empList = new ArrayList<>();
    }

    public EmployeeRoster(int initialCapacity) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("Initial capacity cannot be negative.");
        }
        this.empList = new ArrayList<>(initialCapacity);
    }

    public void addEmployee(Employee emp) {
        if (emp == null) {
            throw new NullPointerException("Employee cannot be null");
        }
        empList.add(emp);
    }

    // Returns the removed employee, or null if no one has that ID
    public Employee removeEmployee(int empID) {
        for (int i = 0; i < empList.size(); i++) {
            if (empList.get(i).getEmpID() == empID) {
                return empList.remove(i);
            }
        }
        return null;
    }

    public Employee searchEmployee(int empID) {
        for (Employee emp : empList) {
            if (emp.getEmpID() == empID) {
                return emp;
            }
        }
        return null;
    }

    public int countEmployees() {
        return empList.size();
    }

    public int countHE() {
        int total = 0;
        for (Employee emp : empList) {
            if (emp instanceof HourlyEmployee) {
                total++;
            }
        }
        return total;
    }

    public int countPWE() {
        int total = 0;
        for (Employee emp : empList) {
            if (emp instanceof PieceWorkerEmployee) {
                total++;
            }
        }
        return total;
    }

    // Plain commission employees only (BasePlus is counted separately)
    public int countCE() {
        int total = 0;
        for (Employee emp : empList) {
            if (emp instanceof CommissionEmployee && !(emp instanceof BasePlusCommissionEmployee)) {
                total++;
            }
        }
        return total;
    }

    public int countBPCE() {
        int total = 0;
        for (Employee emp : empList) {
            if (emp instanceof BasePlusCommissionEmployee) {
                total++;
            }
        }
        return total;
    }

    // computeSalary is abstract in Employee, so Java runs each subclass's own formula
    public void displayPayroll(int currentMonth) {
        for (Employee emp : empList) {
            double salary = emp.computeSalary(currentMonth);
            String note = "";
            if (emp.getBirthdayBonus(currentMonth) > 0) {
                note = " (Bonus Applied)";
            }
            System.out.printf("ID: %d | Name: %-26s | Payout: ₱%,.2f%s%n",
                    emp.getEmpID(), emp.getEmpName(), salary, note);
        }
    }

    public void displayAllEmployees() {
        int num = 1;
        for (Employee emp : empList) {
            System.out.println(num + ". " + emp);
            num++;
        }
    }
}
