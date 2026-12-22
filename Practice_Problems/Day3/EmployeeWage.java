class Employee {
    public static final int IS_PART_TIME = 1;
    public static final int IS_FULL_TIME = 2;

    private final int wagePerHour;
    private final int fullDayHours;
    private final int partTimeHours;
    private final int maxWorkingDays;
    private final int maxWorkingHours;

    public Employee(int wagePerHour, int fullDayHours, int partTimeHours, int maxWorkingDays, int maxWorkingHours) {
        this.wagePerHour = wagePerHour;
        this.fullDayHours = fullDayHours;
        this.partTimeHours = partTimeHours;
        this.maxWorkingDays = maxWorkingDays;
        this.maxWorkingHours = maxWorkingHours;
    }

    public int getDailyHours() {
        int empCheck = (int) (Math.random() * 3); // 0 = Absent, 1 = Part-time, 2 = Full-time

        switch (empCheck) {
            case IS_PART_TIME:
                System.out.println("Employee is Present (Part-time)");
                return partTimeHours;
            case IS_FULL_TIME:
                System.out.println("Employee is Present (Full-time)");
                return fullDayHours;
            default:
                System.out.println("Employee is Absent");
                return 0;
        }
    }

    public int calculateMonthlyWage() {
        int totalHours = 0;
        System.out.println("\n--- Monthly Wage ---");
        for (int day = 1; day <= maxWorkingDays; day++) {
            System.out.print("Day " + day + ": ");
            totalHours += getDailyHours();
        }
        return totalHours * wagePerHour;
    }

    public int calculateConditionalWage() {
        int totalHours = 0;
        int totalDays = 0;

        System.out.println("\n--- Wage Till " + maxWorkingHours + " Hours or " + maxWorkingDays + " Days ---");
        while (totalHours < maxWorkingHours && totalDays < maxWorkingDays) {
            totalDays++;
            System.out.print("Day " + totalDays + ": ");
            int empHours = getDailyHours();

            if (totalHours + empHours > maxWorkingHours) {
                empHours = maxWorkingHours - totalHours;
            }
            totalHours += empHours;
        }

        System.out.println("Total Days Worked: " + totalDays + " | Total Hours: " + totalHours);
        return totalHours * wagePerHour;
    }
}

public class EmployeeWage {
    public static void main(String[] args) {
        System.out.println("Welcome to Employee Wage Computation Program");

        Employee emp = new Employee(20, 8, 8, 20, 100);

        System.out.println("\n--- Single Day Check ---");
        int dailyHours = emp.getDailyHours();
        System.out.println("Daily Wage: " + (dailyHours * 20));

        int monthlyWage = emp.calculateMonthlyWage();
        System.out.println("Total Monthly Wage (20 Days): " + monthlyWage);

        int conditionalWage = emp.calculateConditionalWage();
        System.out.println("Total Monthly Wage (Conditional): " + conditionalWage);
    }
}