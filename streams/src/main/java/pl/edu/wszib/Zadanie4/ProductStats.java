package pl.edu.wszib.Zadanie4;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ProductStats {
    private String productName;
    private long orderCount;
}
