// =========================================================
// CLASS EMPLOYEE
// =========================================================
class Employee implements Comparable<Employee> {

    int employeeId;
    String name;
    String department;

    // Constructor
    public Employee(int employeeId, String name, String department) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
    }

    // Compare Employee Based on ID
    @Override
    public int compareTo(Employee other) {
        return Integer.compare(this.employeeId, other.employeeId);
    }

    @Override
    public String toString() {
        return "[ID: " + employeeId +
                ", Name: " + name +
                ", Department: " + department + "]";
    }
}
