// Add refactoring use case 

public class EmployeeWage {
    static final int IS_PART_TIME = 1;
    static final int IS_FULL_TIME = 2;
    static final int WAGE_PER_HOUR = 20;
    static final int MAX_WORKING_DAYS = 20;
    static final int MAX_WORKING_HOURS = 100;

    public static int computeEmpWage() {
        int totalHours = 0;
        int totalDays = 0;

        while (totalHours < MAX_WORKING_HOURS && totalDays < MAX_WORKING_DAYS) {
            totalDays++;
            int empHours = 0;
            int empCheck = (int) (Math.random() * 3);

            switch (empCheck) {
                case IS_PART_TIME:
                    System.out.println("Day " + totalDays + ": Present (Part-time)");
                    empHours = 8;
                    break;
                case IS_FULL_TIME:
                    System.out.println("Day " + totalDays + ": Present (Full-time)");
                    empHours = 8;
                    break;
                default:
                    System.out.println("Day " + totalDays + ": Absent");
                    empHours = 0;
            }

            if (totalHours + empHours > MAX_WORKING_HOURS) {
                empHours = MAX_WORKING_HOURS - totalHours;
            }
            totalHours += empHours;
        }

        int totalWage = totalHours * WAGE_PER_HOUR;
        System.out.println("\nTotal Days: " + totalDays);
        System.out.println("Total Hours: " + totalHours);
        System.out.println("Total Wage: " + totalWage);
        return totalWage;
    }

    public static void main(String[] args) {
        System.out.println("Welcome to Employee Wage Computation Program");
        computeEmpWage();
    }
}