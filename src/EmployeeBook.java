// Создаем класс
Сpublic class EmployeeBook {
    private Employee[] employees = new Employee[10];

    public boolean addEmployee(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                return true;
            }
        }
        return false;
    }

    public void printAllEmployees() {
        for (Employee employee : employees) {
            if (employee != null) {
                System.out.println(employee);
            }
        }
    }

    public double calculateAverageSalary() {
        int sum = 0;
        int count = 0;
        for (Employee employee : employees) {
            if (employee != null) {
                sum += employee.getSalary();
                count++;
            } else {
                break;
            }
        }
        return count == 0 ? 0 : (double) sum / count;
    }

    public void printTaxes(String type) {
        for (Employee employee : employees) {
            if (employee != null) {
                double tax = 0;
                switch (type) {
                    case "PROPORTIONAL":
                        tax = employee.getSalary() * 0.13;
                        break;
                    case "PROGRESSIVE":
                        if (employee.getSalary() <= 150) {
                            tax = employee.getSalary() * 0.13;
                        } else if (employee.getSalary() <= 350) {
                            tax = employee.getSalary() * 0.17;
                        } else {
                            tax = employee.getSalary() * 0.21;
                        }
                        break;
                }
                System.out.println("Employee ID: " + employee.getId() + ", Tax: " + tax);
            }
        }
    }

    public void updateSalariesByDepartment(int department, double percentage) {
        for (Employee employee : employees) {
            if (employee != null && employee.getDepartment() == department) {
                int newSalary = (int) (employee.getSalary() * (1 + percentage / 100));
                if (newSalary != employee.getSalary()) {
                    employee.setSalary(newSalary);
                } else {
                    continue;
                }
            }
        }
    }

    public void printFirstEmployeeAboveSalary(int department, int wage) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] != null && employees[i].getDepartment() == department && employees[i].getSalary() > wage) {
                employees[i].printShortInfo();
                break;
            }
        }
    }

    public void printFirstEmployeesBelowWage(int wage, int employeeNumber) {
        int count = 0;
        int i = 0;
        while (i < employees.length && count < employeeNumber) {
            if (employees[i] != null && employees[i].getSalary() < wage) {
                employees[i].printShortInfo();
                count++;
            }
            i++;
        }
    }

    public boolean containsEmployee(Employee employee) {
        for (Employee emp : employees) {
            if (emp != null && emp.equals(employee)) {
                return true;
            }
        }
        return false;
    }

    public Employee getEmployeeById(int id) {
        for (Employee employee : employees) {
            if (employee != null && employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }
}
