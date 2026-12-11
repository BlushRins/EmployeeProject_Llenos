package version6;

public class Main {
    private static final String LINE =
            "======================================================================";

    public static void main(String[] args) {
        // Employee emp = new Employee(...);  -> compile error: Employee is abstract

        // 1. Defensive copying
        System.out.println(LINE);
        System.out.println("1. TESTING ENCAPSULATION & DEFENSIVE COPYING");
        System.out.println(LINE);

        MyDate santosBirth = new MyDate(18, 12, 1998);
        HourlyEmployee santos = new HourlyEmployee(102, new Name("Andrea", "Luz", "Santos"),
                santosBirth, new MyDate(20, 2, 2023), 38.5f, 185.00);

        int originalMonth = santos.getBirthDate().getMonth();
        System.out.println("Original Birth Month: " + originalMonth
                + " (" + MyDate.getMonthName(originalMonth) + ")");
        System.out.println("Attempting external tampering: emp.getBirthDate().setMonth(9)...");
        santos.getBirthDate().setMonth(9);
        System.out.println("Employee's Actual Birth Date after tampering attempt: " + santos.getBirthDate());
        if (santos.getBirthDate().getMonth() == originalMonth) {
            System.out.println("Result: SUCCESS (Internal state protected via defensive copying)");
        } else {
            System.out.println("Result: FAILED (Internal state was modified)");
        }

        // 2. Exceptions instead of silent fixes
        System.out.println();
        System.out.println(LINE);
        System.out.println("2. TESTING EXCEPTION HANDLING & INPUT VALIDATION");
        System.out.println(LINE);

        System.out.println("Attempting to create HourlyEmployee with rate: -150.00...");
        try {
            new HourlyEmployee(103, new Name("Paolo", "Ramos", "Garcia"),
                    new MyDate(5, 3, 2000), new MyDate(1, 6, 2024), 40.0f, -150.00);
            System.out.println("No exception thrown.");
        } catch (IllegalArgumentException e) {
            printCaught(e);
        }

        System.out.println();
        System.out.println("Attempting to assign invalid calendar date: 31 Feb 2026...");
        try {
            new MyDate(31, 2, 2026);
            System.out.println("No exception thrown.");
        } catch (IllegalArgumentException e) {
            printCaught(e);
        }

        // 3. Polymorphic payroll
        EmployeeRoster roster = new EmployeeRoster();
        roster.addEmployee(new HourlyEmployee(101, new Name("Carlos", "Miguel", "Reyes"),
                new MyDate(14, 9, 2001), new MyDate(15, 7, 2022), 46.0f, 210.00));
        roster.addEmployee(new PieceWorkerEmployee(201, new Name("Bryan", "Castro", "Jones", "Jr."),
                new MyDate(25, 1, 1996), new MyDate(11, 11, 2020), 260, 16.00));
        roster.addEmployee(new CommissionEmployee(301, new Name("Elena", "Rose", "Marquez"),
                new MyDate(21, 9, 1997), new MyDate(10, 1, 2020), 85000.00));
        roster.addEmployee(new BasePlusCommissionEmployee(401, new Name("Henry", "Jose", "Tan"),
                new MyDate(12, 12, 1995), new MyDate(1, 8, 2019), 120000.00, 18500.00));

        System.out.println();
        System.out.println(LINE);
        System.out.println("3. POLYMORPHIC PAYROLL EXECUTION (Target Month: " + MyDate.getMonthName(9) + ")");
        System.out.println("[Dynamic Dispatch via Abstract Contract computeSalary()]");
        System.out.println(LINE);
        roster.displayPayroll(9);
        System.out.println(LINE);
    }

    private static void printCaught(Exception e) {
        System.out.println("Caught Expected Exception: [" + e.getClass().getSimpleName() + "] "
                + e.getMessage());
    }
}
