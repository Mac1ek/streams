package pl.edu.wszib.Zadanie4;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Zadanie4 {
    public static Map<String, List<ProductStats>> analyzeOrders(List<Order> orders) {

        return orders.stream()
                .filter(order -> order.getStatus().equals("ZREALIZOWANE"))
                .flatMap(order -> order.getItems().stream())
                .collect(Collectors.groupingBy(
                        OrderItem::getCategory,
                        Collectors.collectingAndThen(
                                Collectors.groupingBy(
                                        OrderItem::getProductName,
                                        Collectors.counting()),
                                productCountMap -> productCountMap.entrySet().stream()
                                        .sorted((e1, e2) -> Long.compare(e2.getValue(), e1.getValue()))
                                        .limit(3)
                                        .map(e -> new ProductStats(e.getKey(), e.getValue()))
                                        .collect(Collectors.toList()))));

    }
}
