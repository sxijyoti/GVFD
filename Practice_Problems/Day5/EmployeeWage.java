public class EmployeeWage {
    public static int computeEmpWage(String company, int wagePerHour, int maxDays, int maxHours) {
        int totalHours = 0;
        int totalDays = 0;

        System.out.println("\nCompany: " + company);

        while (totalHours < maxHours && totalDays < maxDays) {
            totalDays++;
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

            if (totalHours + empHours > maxHours) {
                empHours = maxHours - totalHours;
            }
            totalHours += empHours;
        }

        int totalWage = totalHours * wagePerHour;
        System.out.println("Total Days: " + totalDays);
        System.out.println("Total Hours: " + totalHours);
        System.out.println("Total Wage for " + company + ": " + totalWage);
        return totalWage;
    }

    public static void main(String[] args) {
        System.out.println("Welcome to Employee Wage Computation Program");

        computeEmpWage("TCS", 20, 20, 100);
        computeEmpWage("Infosys", 25, 22, 120);
        computeEmpWage("Wipro", 18, 20, 90);
    }
}