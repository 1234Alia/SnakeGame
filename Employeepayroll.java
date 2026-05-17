/**
 * Employee Payroll System
 * Calculates monthly salary and handles invalid working hours.
 */
public class EmployeePayroll {

    private String employeeName;
    private double hourlyRate;
    private int hoursWorked;

    /**
     * Constructor to initialize employee data.
     *
     * @param employeeName Name of the employee
     * @param hourlyRate   Hourly pay rate
     * @param hoursWorked  Number of hours worked in a month
     */
    public EmployeePayroll(String employeeName, double hourlyRate, int hoursWorked) {
        this.employeeName = employeeName;
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    /**
     * Calculates monthly salary.
     *
     * @return monthly salary
     * @throws InvalidHoursException if hoursWorked < 0 or > 240
     */
    public double calculateSalary() throws InvalidHoursException {
        if (hoursWorked < 0 || hoursWorked > 240) {
            throw new InvalidHoursException("Invalid hours: Must be between 0 and 240.");
        }
        return hourlyRate * hoursWorked;
    }

    /**
     * Displays employee salary details.
     */
    public void displaySalary() {
        try {
            double salary = calculateSalary();
            System.out.println("Employee: " + employeeName);
            System.out.println("Monthly Salary: $" + salary);
        } catch (InvalidHoursException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // Test cases
        EmployeePayroll emp1 = new EmployeePayroll("Ali", 10.5, 160);
        emp1.displaySalary();

        EmployeePayroll emp2 = new EmployeePayroll("Sara", 12.0, 300); // Invalid
        emp2.displaySalary();
    }
}