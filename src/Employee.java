// Сщздаем класс
public class Employee {//
    private static int counter = 0;
    private final int id;
    private String name;
    private int department;
    private int salary;

    public Employee(String name, int department, int salary) {
        this.id = ++counter;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getDepartment() {
        return department;
    }

    public int getSalary() {
        return salary;
    }

    public void setDepartment(int department) {
        this.department = department;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Employee employee = (Employee) obj;
        return salary == employee.salary;
    }

    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + '\'' + ", department=" + department + ", salary=" + salary + '}';
    }

    public void printShortInfo() {
        System.out.println("Name: " + name + ", Salary: " + salary);
    }
}
