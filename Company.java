package Fig3;

public class Company {
    private final Employee employee;

    // Company depends on abstraction (Employee interface)
    public Company(Employee employee) {
        this.employee = employee;
    }

    public void getEmployeeInfo() {
        System.out.println("Company employs a " + employee.getEmployeeType());
        employee.performDuties();
    }
}

