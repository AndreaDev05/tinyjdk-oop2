package it.unive.dais;

import it.unive.dais.lambda.Lambda;
import it.unive.dais.tinyjdk.LinkedList;
import it.unive.dais.tinyjdk.List;
import it.unive.dais.tinyjdk.ListMap;
import it.unive.dais.tinyjdk.Map;

/** Short example of the collections and the higher-order functions. */
public class Demo {

    public static void main(String[] args) {
        List<Integer> numbers = new LinkedList<>();
        for (int i = 1; i <= 6; i++) {
            numbers.add(i);
        }
        numbers.remove(4);

        List<Integer> even = Lambda.filter(numbers, n -> n % 2 == 0);
        List<Integer> squares = Lambda.map(even, n -> n * n);
        System.out.println("Squares of the even numbers:");
        Lambda.iter(squares, n -> System.out.println("  " + n));

        Map<String, Integer> stock = new ListMap<>();
        stock.put("apples", 3);
        stock.put("pears", 5);
        stock.put("apples", 10);
        System.out.println("Stock:");
        Lambda.iter(stock, p -> System.out.println("  " + p.key + ": " + p.value));
    }
}
