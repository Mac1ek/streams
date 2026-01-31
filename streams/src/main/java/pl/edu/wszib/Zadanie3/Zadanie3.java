package pl.edu.wszib.Zadanie3;

import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;

public class Zadanie3 {
    public static Map<String, Double> filterEmployees(List<Employee> employees) {
        return employees.stream().collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.averagingDouble(Employee::getSalary)))
                .entrySet().stream()
                .filter(entry -> entry.getValue() > 5000)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> entry.getValue()));
    }
}
