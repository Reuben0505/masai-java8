import com.java8.Entity.Employee;
import com.java8.Interface.BonusCalculator;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Alice", "IT", 60000),
                new Employee(2, "Bob", "Finance", 45000),
                new Employee(3, "Charlie", "IT", 70000),
                new Employee(4, "David", "HR", 40000),
                new Employee(5, "Eva", "Finance", 80000)
        );

        //Filter for salary > 50000
        List<Employee> highEarners = employees.stream()
                .filter(e -> e.getEmployeeSalary() > 50000)
                .collect(Collectors.toList());
        System.out.println("Employees with salary > 50000 → " + highEarners);

        //Map transformation(Uppercase)
        List<String> employeeToUppercase = employees.stream()
                .map(e -> e.getEmployeeName().toUpperCase())
                .collect(Collectors.toList());
        System.out.println("Names in uppercase → " + employeeToUppercase);

        //Group by department
        Map<String,List<Employee>> deptGroup = employees.stream()
                .collect(Collectors.groupingBy(Employee::getEmployeeDept));
        System.out.println("Grouped by department → " + deptGroup);

        //salary sort(desc)
        List<Employee> salarySort = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getEmployeeSalary).reversed())
                .collect(Collectors.toList());
        System.out.println("Sorted by salary → " + salarySort);

        //avgSalary
        double avgSalary = employees.stream()
                .collect(Collectors.averagingDouble(Employee::getEmployeeSalary));
        System.out.println("Average salary → " + avgSalary);

        //  Optional → first employee
        Optional<Employee> firstEmp = employees.stream().findFirst();
        System.out.println("First employee (Optional) → " + firstEmp.orElse(null));

        // 7. Bonus Calculation using Functional Interface
        BonusCalculator bonusCalc = salary -> salary * 1.10;

        System.out.println("Bonus salaries printed →");
        employees.forEach(e -> {
            double newSalary = bonusCalc.calculate(e.getEmployeeSalary());
            e.setEmployeeSalary(newSalary);
            System.out.println(e.getEmployeeName() + " new salary: " + newSalary);
        });

    }
}

