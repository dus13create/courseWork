//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
            EmployeeBook employeeBook = new EmployeeBook();
            System.out.println(employeeBook.addEmployee(new Employee("Ivanov Ivan", 1, 300))); // true
            System.out.println(employeeBook.addEmployee(new Employee("Petrov Petr", 2, 400))); // true
            System.out.println(employeeBook.addEmployee(new Employee("Sidorov Sidor", 3, 200))); // true
            System.out.println(employeeBook.addEmployee(new Employee("Vasiliev Vasily", 4, 150))); // true
            System.out.println(employeeBook.addEmployee(new Employee("Alexeev Alex", 5, 450))); // true
            System.out.println(employeeBook.addEmployee(new Employee("Semenov Semyon", 1, 350))); // true
            System.out.println(employeeBook.addEmployee(new Employee("Nikolayev Nikolay", 2, 100))); // true
            System.out.println(employeeBook.addEmployee(new Employee("Dmitriev Dmitry", 3, 120))); // true
            System.out.println(employeeBook.addEmployee(new Employee("Egorov Egor", 4, 180))); // true
            System.out.println(employeeBook.addEmployee(new Employee("Vladimirov Vlad", 5, 260))); // true
            System.out.println(employeeBook.addEmployee(new Employee("Artemov Artem", 1, 350))); // true
            System.out.println(employeeBook.addEmployee(new Employee("Maximov Maxim", 2, 390))); // false

            employeeBook.printAllEmployees();
            System.out.println("Average Salary: " + employeeBook.calculateAverageSalary());
            employeeBook.printTaxes("PROPORTIONAL");
            employeeBook.printTaxes("PROGRESSIVE");
            employeeBook.updateSalariesByDepartment(1, 10);
            employeeBook.printAllEmployees();
            employeeBook.printFirstEmployeeAboveSalary(2, 120);
            employeeBook.printFirstEmployeesBelowWage(200, 3);
        }
}