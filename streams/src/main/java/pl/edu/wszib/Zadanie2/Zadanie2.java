package pl.edu.wszib.Zadanie2;

import java.util.List;
import java.util.stream.Collectors;

public class Zadanie2 {
    public static List<Product> filterProducts(List<Product> products) {

        return products.stream()
                .filter(p -> p.getCategory().equals("Elektronika") && p.getPrice() > 1000)
                .sorted((p1, p2) -> Double.compare(p2.getPrice(), p1.getPrice()))
                .collect(Collectors.toList());
    }
}
