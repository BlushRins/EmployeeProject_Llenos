package version4;

public class EmployeeRoster {

    private Employee[] empList;
    private int max;
    private int count;

    public EmployeeRoster() {
        this(10);
    }

    public EmployeeRoster(int max) {
        if (max < 1) {
            System.out.println("Invalid roster capacity. Using default capacity of 10.");
            this.max = 10;
        } else {
            this.max = max;
        }
        this.empList = new Employee[this.max];
        this.count = 0;
    }

    public int getMax() {
        return max;
    }

    public int getCount() {
        return count;
    }

    // Adds to the next free slot; fails when the roster is full or emp is null
    public boolean addEmployee(Employee emp) {
        if (emp == null || count >= max) {
            return false;
        }
        empList[count] = emp;
        count++;
        return true;
    }

    // Removes the matching employee and shifts the rest left so there are no gaps
    public Employee removeEmployee(int empID) {
        for (int i = 0; i < count; i++) {
            if (empList[i].getEmpID() == empID) {
                Employee removed = empList[i];
                for (int j = i; j < count - 1; j++) {
                    empList[j] = empList[j + 1];
                }
                empList[count - 1] = null;
                count--;
                return removed;
            }
        }
        return null;
    }

    public Employee searchEmployee(int empID) {
        for (int i = 0; i < count; i++) {
            if (empList[i].getEmpID() == empID) {
                return empList[i];
            }
        }
        return null;
    }

    public int countHE() {
        int total = 0;
        for (int i = 0; i < count; i++) {
            if (empList[i] instanceof HourlyEmployee) {
                total++;
            }
        }
        return total;
    }

    public int countPWE() {
        int total = 0;
        for (int i = 0; i < count; i++) {
            if (empList[i] instanceof PieceWorkerEmployee) {
                total++;
            }
        }
        return total;
    }

    // Pure CommissionEmployee only: a BasePlusCommissionEmployee is also an
    // instanceof CommissionEmployee, so it has to be excluded here
    public int countCE() {
        int total = 0;
        for (int i = 0; i < count; i++) {
            if (empList[i] instanceof CommissionEmployee
                    && !(empList[i] instanceof BasePlusCommissionEmployee)) {
                total++;
            }
        }
        return total;
    }

    public int countBPCE() {
        int total = 0;
        for (int i = 0; i < count; i++) {
            if (empList[i] instanceof BasePlusCommissionEmployee) {
                total++;
            }
        }
        return total;
    }

    public void displayHE() {
        for (int i = 0; i < count; i++) {
            if (empList[i] instanceof HourlyEmployee) {
                HourlyEmployee he = (HourlyEmployee) empList[i];
                he.displayHourlyEmployee();
            }
        }
    }

    public void displayPWE() {
        for (int i = 0; i < count; i++) {
            if (empList[i] instanceof PieceWorkerEmployee) {
                PieceWorkerEmployee pwe = (PieceWorkerEmployee) empList[i];
                pwe.displayPieceWorkerEmployee();
            }
        }
    }

    public void displayCE() {
        for (int i = 0; i < count; i++) {
            if (empList[i] instanceof CommissionEmployee
                    && !(empList[i] instanceof BasePlusCommissionEmployee)) {
                CommissionEmployee ce = (CommissionEmployee) empList[i];
                ce.displayCommissionEmployee();
            }
        }
    }

    public void displayBPCE() {
        for (int i = 0; i < count; i++) {
            if (empList[i] instanceof BasePlusCommissionEmployee) {
                BasePlusCommissionEmployee bpce = (BasePlusCommissionEmployee) empList[i];
                bpce.displayBasePlusCommissionEmployee();
            }
        }
    }

    public void displayAllEmployees() {
        for (int i = 0; i < count; i++) {
            System.out.printf("%d. ID: %d | Name: %-18s | Type: %s%n",
                    i + 1, empList[i].getEmpID(), empList[i].getEmpName(),
                    empList[i].getClass().getSimpleName());
        }
    }

    // Employee has no computeSalary(), so each employee is downcast to its real type first.
    // BasePlusCommissionEmployee is checked before CommissionEmployee because it is also one.
    public void displayPayroll(int currentMonth) {
        for (int i = 0; i < count; i++) {
            Employee emp = empList[i];
            double salary = 0;

            if (emp instanceof HourlyEmployee) {
                salary = ((HourlyEmployee) emp).computeSalary(currentMonth);
            } else if (emp instanceof PieceWorkerEmployee) {
                salary = ((PieceWorkerEmployee) emp).computeSalary(currentMonth);
            } else if (emp instanceof BasePlusCommissionEmployee) {
                salary = ((BasePlusCommissionEmployee) emp).computeSalary(currentMonth);
            } else if (emp instanceof CommissionEmployee) {
                salary = ((CommissionEmployee) emp).computeSalary(currentMonth);
            }

            boolean birthdayMonth = emp.getBirthDate().getMonth() == currentMonth;
            System.out.printf("[%s] ID: %d | Name: %s | Salary: ₱%,.2f%s%n",
                    getTypeLabel(emp), emp.getEmpID(), emp.getEmpName(), salary,
                    birthdayMonth ? " (Birthday Bonus Applied)" : "");
        }
    }

    // Readable label for an employee's runtime type, e.g. "Piece Worker"
    public static String getTypeLabel(Employee emp) {
        if (emp instanceof HourlyEmployee) {
            return "Hourly";
        } else if (emp instanceof PieceWorkerEmployee) {
            return "Piece Worker";
        } else if (emp instanceof BasePlusCommissionEmployee) {
            return "Base Plus Commission";
        } else if (emp instanceof CommissionEmployee) {
            return "Commission";
        }
        return "Employee";
    }
}
