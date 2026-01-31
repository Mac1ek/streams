package pl.edu.wszib.Zadanie4;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class OrderItem {
    private String productName;
    private String category;
    private int quantity;
    private double price;
}
