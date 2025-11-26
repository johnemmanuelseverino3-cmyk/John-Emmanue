public class Main {
    public static void main(String[] args) {
      
        Employee emp = new Employee(101, "John Doe", 50000);

       
        System.out.println("Employee Details (using getters):");
        System.out.println("Employee ID: " + emp.getEmployeeId());
        System.out.println("Employee Name: " + emp.getEmployeeName());
        System.out.println("Employee Salary: " + emp.getEmployeeSalary());
        System.out.println();

        
        emp.setEmployeeName("Johnathan Doe");
        emp.setEmployeeSalary(55000);

        
        System.out.println("Updated Employee Details:");
        emp.displayInfo();
        System.out.println();

       
        emp.giveRaise(5000);

        System.out.println("After Raise:");
        emp.displayInfo();
        System.out.println();

       
        if(emp.isHighEarner(60000)) {
            System.out.println(emp.getEmployeeName() + " is a high earner!");
        } else {
            System.out.println(emp.getEmployeeName() + " is not a high earner yet.");
        }
    }
}


class Employee {
   
    private int employeeId;
    private String employeeName;
    private double employeeSalary;

   
    public Employee(int employeeId, String employeeName, double employeeSalary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.employeeSalary = employeeSalary;
    }

   
    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public double getEmployeeSalary() {
        return employeeSalary;
    }

  
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public void setEmployeeSalary(double employeeSalary) {
        this.employeeSalary = employeeSalary;
    }

    
    public void giveRaise(double amount) {
        if(amount > 0) {
            employeeSalary += amount;
            System.out.println(employeeName + " received a raise of " + amount);
        } else {
            System.out.println("Raise amount must be positive.");
        }
    }

   
    public void displayInfo() {
        System.out.println("Employee ID: " + employeeId);
