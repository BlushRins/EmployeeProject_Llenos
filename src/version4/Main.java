package version4;

public class Main {

    private static final String LINE =
            "======================================================================";

    public static void main(String[] args) {

        // 1. Roster Initialization
        EmployeeRoster roster = new EmployeeRoster(6);

        HourlyEmployee hourly1 = new HourlyEmployee(101,
                new Name("Carlos", "Miguel", "Reyes"),
                new MyDate(14, 9, 2001), new MyDate(15, 7, 2022), 46.0f, 210.00);

        PieceWorkerEmployee piece1 = new PieceWorkerEmployee(201,
                new Name("Bryan", "Castro", "Jones", "Jr."),
                new MyDate(25, 1, 1996), new MyDate(11, 11, 2020), 260, 16.00);

        CommissionEmployee comm1 = new CommissionEmployee(301,
                new Name("Elena", "Rose", "Marquez"),
                new MyDate(21, 9, 1997), new MyDate(10, 1, 2020), 85000.00);

        BasePlusCommissionEmployee base1 = new BasePlusCommissionEmployee(401,
                new Name("Henry", "Jose", "Tan"),
                new MyDate(12, 12, 1995), new MyDate(1, 8, 2019), 120000.00, 18500.00);

        HourlyEmployee hourly2 = new HourlyEmployee(102,
                new Name("Andrea", "Luz", "Santos"),
                new MyDate(3, 5, 1998), new MyDate(20, 2, 2023), 38.5f, 185.00);

        PieceWorkerEmployee piece2 = new PieceWorkerEmployee(202,
                new Name("Dana", "Marie", "Cruz"),
                new MyDate(7, 7, 1999), new MyDate(3, 2, 2021), 85, 22.00);

        // Seventh employee, used to test the capacity limit
        CommissionEmployee comm2 = new CommissionEmployee(302,
                new Name("Frank", "Tan", "Lim"),
                new MyDate(5, 6, 1990), new MyDate(18, 9, 2018), 520000.00);

        // 2 & 3. Add Employees + Capacity Check
        System.out.println(LINE);
        System.out.println("EMPLOYEE ROSTER INITIALIZATION & ENROLLMENT");
        System.out.println(LINE);

        Employee[] newHires = {hourly1, piece1, comm1, base1, hourly2, piece2, comm2};
        for (Employee emp : newHires) {
            boolean added = roster.addEmployee(emp);
            System.out.printf("Added: %s (%s) -> %s%n", emp.getEmpName(),
                    EmployeeRoster.getTypeLabel(emp), added ? "Success" : "Failed (Roster Full)");
        }

        // 4. Introspection Verification
        System.out.println();
        System.out.println("--- ROSTER COMPOSITION COUNTS ---");
        System.out.println("Total Employees: " + roster.getCount() + " / " + roster.getMax());
        System.out.println("Hourly Employees: " + roster.countHE());
        System.out.println("Piece Worker Employees: " + roster.countPWE());
        System.out.println("Commission Employees (Pure): " + roster.countCE());
        System.out.println("Base Plus Commission Employees: " + roster.countBPCE());

        // 5. Categorical Display
        System.out.println();
        System.out.println(LINE);
        System.out.println("EMPLOYEES BY CATEGORY");
        System.out.println(LINE);
        System.out.println("--- Hourly Employees ---");
        roster.displayHE();
        System.out.println();
        System.out.println("--- Piece Worker Employees ---");
        roster.displayPWE();
        System.out.println();
        System.out.println("--- Commission Employees ---");
        roster.displayCE();
        System.out.println();
        System.out.println("--- Base Plus Commission Employees ---");
        roster.displayBPCE();

        // 6. Polymorphic Downcast Payroll
        int targetMonth = 9;
        System.out.println();
        System.out.println(LINE);
        System.out.println("ROSTER PAYROLL REPORT (Target Month: " + MyDate.getMonthName(targetMonth) + ")");
        System.out.println(LINE);
        roster.displayPayroll(targetMonth);

        // 7. Removal & Array Compaction
        int removeID = 201;
        System.out.println();
        System.out.println(LINE);
        System.out.println("TESTING EMPLOYEE REMOVAL & ARRAY COMPACTION");
        System.out.println(LINE);

        Employee toRemove = roster.searchEmployee(removeID);
        Employee removed = roster.removeEmployee(removeID);
        System.out.printf("Removing Employee ID %d (%s)... %s%n", removeID,
                toRemove == null ? "not found" : toRemove.getEmpName(),
                removed != null ? "Successfully removed." : "Not found.");
        System.out.println("Current Employee Count: " + roster.getCount());

        System.out.println();
        System.out.println("Remaining Employees in Roster:");
        roster.displayAllEmployees();
        System.out.println(LINE);
    }
}
