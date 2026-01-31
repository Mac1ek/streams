package pl.edu.wszib;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import pl.edu.wszib.Zadanie2.Product;
import pl.edu.wszib.Zadanie3.Employee;
import pl.edu.wszib.Zadanie4.Order;
import pl.edu.wszib.Zadanie4.OrderItem;
import pl.edu.wszib.Zadanie4.ProductStats;
import pl.edu.wszib.Zadanie1.Zadanie1;
import pl.edu.wszib.Zadanie2.Zadanie2;
import pl.edu.wszib.Zadanie3.Zadanie3;
import pl.edu.wszib.Zadanie4.Zadanie4;

public class App {
    public static void main(String[] args) throws Exception {

        // Zadanie 1
        List<Integer> numbers = Arrays.asList(15, 8, 23, 4, 42, 16, 11, 30, 7, 19, 2,
                35, 28, 13, 6);
        List<Integer> evenNumbers = Zadanie1.filterNumbers(numbers);
        System.out.println(evenNumbers);
        // Oczekiwany wynik: [2, 4, 6, 8, 16, 28, 30, 42]

        // Zadanie 2
        List<Product> products = Arrays.asList(
                new Product("Laptop Dell", "Elektronika", 3500.00),
                new Product("Mysz Logitech", "Elektronika", 150.00),
                new Product("Monitor Samsung", "Elektronika", 1200.00),
                new Product("Klawiatura Razer", "Elektronika", 450.00),
                new Product("Smartfon iPhone", "Elektronika", 4500.00),
                new Product("Krzesło biurowe", "Meble", 800.00),
                new Product("Słuchawki Sony", "Elektronika", 350.00),
                new Product("Tablet Samsung", "Elektronika", 2200.00),
                new Product("Biurko", "Meble", 1500.00),
                new Product("Drukarka HP", "Elektronika", 900.00));
        List<Product> filteredProducts = Zadanie2.filterProducts(products);
        filteredProducts.forEach(p -> System.out.println(p.getName()));
        // Oczekiwany wynik:
        // Smartfon iPhone
        // Laptop Dell
        // Tablet Samsung
        // Monitor Samsung

        // Zadanie 3
        List<Employee> employees = Arrays.asList(
                new Employee("Anna Kowalska", "IT", 8000.00),
                new Employee("Jan Nowak", "IT", 7500.00),
                new Employee("Maria Wiśniewska", "HR", 4500.00),
                new Employee("Piotr Zieliński", "IT", 9000.00),
                new Employee("Katarzyna Lewandowska", "HR", 4800.00),
                new Employee("Tomasz Kamiński", "Sprzedaż", 5500.00),
                new Employee("Agnieszka Wójcik", "Sprzedaż", 6000.00),
                new Employee("Michał Kowalczyk", "IT", 8500.00),
                new Employee("Ewa Szymańska", "HR", 5000.00),
                new Employee("Paweł Dąbrowski", "Sprzedaż", 5800.00),
                new Employee("Magdalena Król", "Marketing", 6500.00),
                new Employee("Krzysztof Piotrowski", "Marketing", 7000.00),
                new Employee("Joanna Grabowska", "HR", 4200.00),
                new Employee("Adam Pawlak", "Sprzedaż", 6200.00));
        Map<String, Double> averageSalaries = Zadanie3.filterEmployees(employees);
        averageSalaries
                .forEach((department, avgSalary) -> System.out
                        .println(department + " = " + String.format("%.2f", avgSalary)));
        // Oczekiwany wynik:
        // IT = 8250.0
        // Sprzedaż = 5875.0
        // Marketing = 6750.0

        // Zadanie 4
        List<Order> orders = Arrays.asList(
                new Order("ORD001", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
                        new OrderItem("Mysz Logitech", "Elektronika", 2, 150),
                        new OrderItem("Biurko Ikea", "Meble", 1, 800))),
                new Order("ORD002", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
                        new OrderItem("Monitor Samsung", "Elektronika", 1, 1200),
                        new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500))),
                new Order("ORD003", "W TRAKCIE", Arrays.asList(
                        new OrderItem("Smartfon iPhone", "Elektronika", 1, 4500))),
                new Order("ORD004", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Monitor Samsung", "Elektronika", 2, 1200),
                        new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
                        new OrderItem("Lampa LED", "Oświetlenie", 3, 120))),
                new Order("ORD005", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
                        new OrderItem("Biurko Ikea", "Meble", 1, 800),
                        new OrderItem("Lampa LED", "Oświetlenie", 2, 120))),
                new Order("ORD006", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Mysz Logitech", "Elektronika", 1, 150),
                        new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
                        new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500))),
                new Order("ORD007", "ANULOWANE", Arrays.asList(
                        new OrderItem("Tablet Samsung", "Elektronika", 1, 2200))),
                new Order("ORD008", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Monitor Samsung", "Elektronika", 1, 1200),
                        new OrderItem("Lampa LED", "Oświetlenie", 1, 120),
                        new OrderItem("Dywan", "Dekoracje", 1, 350))),
                new Order("ORD009", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Mysz Logitech", "Elektronika", 3, 150),
                        new OrderItem("Biurko Ikea", "Meble", 1, 800))),
                new Order("ORD010", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
                        new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500),
                        new OrderItem("Dywan", "Dekoracje", 1, 350))));
        Map<String, List<ProductStats>> productStats = Zadanie4.analyzeOrders(orders);
        productStats.forEach((category, stats) -> {
            System.out.println(category + ":");
            stats.forEach(stat -> System.out.println("  " + stat.getProductName() + " - " + stat.getOrderCount()));
        });
        // Oczekiwany wynik:
        // Elektronika:
        // Laptop Dell - 3
        // Monitor Samsung - 3
        // Mysz Logitech - 3
        // Meble:
        // Biurko Ikea - 3
        // Krzesło Herman Miller - 3
        // Oświetlenie:
        // Lampa LED - 3
        // Dekoracje:
        // Dywan - 2
    }
}
