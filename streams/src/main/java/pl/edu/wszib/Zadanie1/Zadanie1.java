
/**
 * ## Zadanie 1 - BARDZO ŁATWE (1.5 punkta)
 * ### Filtrowanie liczb parzystych
 ** 
 * Opis:**
 * Otrzymujesz listę liczb całkowitych. Używając Stream API, wyfiltruj tylko
 * liczby parzyste, posortuj je rosnąco i zwróć jako listę.
 ** 
 * Dane wejściowe:**
 * ```java
 * List<Integer> numbers = Arrays.asList(15, 8, 23, 4, 42, 16, 11, 30, 7, 19, 2,
 * 35, 28, 13, 6);
 * ```
 ** 
 * Oczekiwany wynik:**
 * ```java
 * [2, 4, 6, 8, 16, 28, 30, 42]
 */

package pl.edu.wszib.Zadanie1;

import java.util.List;
import java.util.stream.Collectors;

public class Zadanie1 {
    public static List<Integer> filterNumbers(List<Integer> numbers) {
        return numbers.stream()
                .filter(n -> n % 2 == 0)
                .sorted()
                .collect(Collectors.toList());
    }
}
