public class EmployeeMethodOverloadingClass {

    public static void main(String[] args) {

        // Create Employee object
        Employee emp = new Employee();

        // Setter methods
        emp.setEmployeeId(109);
        emp.setEmployeeName("Mahir");
        emp.setEmployeeGender("Male");
        emp.setPost("Software Developer");
        emp.setSalary(50000);

        // Getter methods
        System.out.println("Employee ID     : " + emp.getEmployeeId());
        System.out.println("Employee Name   : " + emp.getEmployeeName());
        System.out.println("Employee Gender : " + emp.getEmployeeGender());
        System.out.println("Post            : " + emp.getPost());
        System.out.println("Salary          : " + emp.getSalary());

        // Calling first method
        emp.displayEmployee();

        System.out.println();

        // Calling overloaded second method
        emp.displayEmployee(true);
    }
}