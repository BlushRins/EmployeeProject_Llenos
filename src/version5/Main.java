package version5;

public class Main {
    private static final String LINE =
            "======================================================================";

    public static void main(String[] args) {
        EmployeeRoster roster = new EmployeeRoster();

        Employee[] newHires = {
                new HourlyEmployee(101, new Name("Carlos", "Miguel", "Reyes"),
                        new MyDate(14, 9, 2001), new MyDate(15, 7, 2022), 46.0f, 210.00),
                new PieceWorkerEmployee(201, new Name("Bryan", "Castro", "Jones", "Jr."),
                        new MyDate(25, 1, 1996), new MyDate(11, 11, 2020), 260, 16.00),
                new CommissionEmployee(301, new Name("Elena", "Rose", "Marquez"),
                        new MyDate(21, 9, 1997), new MyDate(10, 1, 2020), 85000.00),
                new BasePlusCommissionEmployee(401, new Name("Henry", "Jose", "Tan"),
                        new MyDate(12, 12, 1995), new MyDate(1, 8, 2019), 120000.00, 18500.00)
        };

        System.out.println(LINE);
        System.out.println("DYNAMIC ROSTER INITIALIZATION (ArrayList Backend)");
        System.out.println(LINE);
        for (Employee emp : newHires) {
            if (roster.addEmployee(emp)) {
                System.out.println("Enrolled: " + emp.getEmpName() + " (" + typeOf(emp) + ")");
            }
        }
        System.out.println("Total Roster Size: " + roster.countEmployees() + " employees");

        System.out.println();
        System.out.println(LINE);
        System.out.println("PURE POLYMORPHIC PAYROLL REPORT (Target Month: " + MyDate.getMonthName(9) + ")");
        System.out.println("[No downcasting; dynamic dispatch via Employee.computeSalary()]");
        System.out.println(LINE);
        roster.displayPayroll(9);

        System.out.println();
        System.out.println(LINE);
        System.out.println("COLLECTION REMOVAL TEST");
        System.out.println(LINE);
        System.out.print("Removing Employee ID 201... ");
        if (roster.removeEmployee(201) != null) {
            System.out.println("Successfully removed.");
        } else {
            System.out.println("Employee not found.");
        }
        System.out.println("Updated Roster Size: " + roster.countEmployees());

        System.out.println();
        System.out.println("Current Active Employees:");
        roster.displayAllEmployees();
        System.out.println(LINE);
    }

    // Label for the enrollment log only; payroll itself never checks the type
    private static String typeOf(Employee emp) {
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
