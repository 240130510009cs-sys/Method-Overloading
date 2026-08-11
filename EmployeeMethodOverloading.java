public class EmployeeMethodOverloadingClass {

    // Variables
    private int employeeId;
    private String employeeName;
    private String employeeGender;
    private String post;
    private double salary;

    // Getter and Setter - Employee ID
    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    // Getter and Setter - Employee Name
    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    // Getter and Setter - Employee Gender
    public String getEmployeeGender() {
        return employeeGender;
    }

    public void setEmployeeGender(String employeeGender) {
        this.employeeGender = employeeGender;
    }

    // Getter and Setter - Post
    public String getPost() {
        return post;
    }

    public void setPost(String post) {
        this.post = post;
    }

    // Getter and Setter - Salary
    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // Method Overloading - Method 1
    public void displayEmployee() {

        System.out.println("Employee Name : " + employeeName);
        System.out.println("Post          : " + post);
    }

    // Method Overloading - Method 2
    public void displayEmployee(boolean showSalary) {

        System.out.println("Employee Name : " + employeeName);
        System.out.println("Post          : " + post);

        if (showSalary) {
            System.out.println("Salary        : " + salary);
        }
    }
}