public class EmployeeWage {
    public static void main(String[] args) {
        System.out.println("Welcome to Employee Wage Computation Program");

        int totalHours = 0;
        int totalDays = 0;
        int wagePerHour = 20;

        while (totalHours < 100 && totalDays < 20) {
            totalDays++;
            // 0 = Absent, 1 = Part-time, 2 = Full-time
            int empHours = 0;
            int empCheck = (int) (Math.random() * 3); 

            switch (empCheck) {
                case 1:
                    System.out.println("Day " + totalDays + ": Present (Part-time)");
                    empHours = 8;
                    break;
                case 2:
                    System.out.println("Day " + totalDays + ": Present (Full-time)");
                    empHours = 8;
                    break;
                default:
                    System.out.println("Day " + totalDays + ": Absent");
                    empHours = 0;
            }

            if (totalHours + empHours > 100) {
                empHours = 100 - totalHours;
            }
            totalHours += empHours;
        }

        System.out.println("\nTotal Days: " + totalDays);
        System.out.println("Total Hours: " + totalHours);
        System.out.println("Total Wage: " + (totalHours * wagePerHour));
    }
}