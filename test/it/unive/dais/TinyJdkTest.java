package it.unive.dais;

import it.unive.dais.lambda.Lambda;
import it.unive.dais.tinyjdk.ArrayList;
import it.unive.dais.tinyjdk.Iterator;
import it.unive.dais.tinyjdk.LinkedList;
import it.unive.dais.tinyjdk.List;
import it.unive.dais.tinyjdk.ListMap;
import it.unive.dais.tinyjdk.Map;

import java.util.HashMap;
import java.util.NoSuchElementException;
import java.util.Random;

/** Tests without external libraries. Run the main method: it stops with an error if a check fails. */
public class TinyJdkTest {

    private static int checks = 0;

    public static void main(String[] args) {
        testList(new ArrayList<>());
        testList(new LinkedList<>());
        testAgainstJava(new ArrayList<>());
        testAgainstJava(new LinkedList<>());
        testMap();
        testMapAgainstJava();
        testLambda();
        System.out.println("All " + checks + " checks passed");
    }

    private static void testList(List<String> list) {
        check(list.isEmpty(), "a new list is empty");
        check(!list.contains("a"), "an empty list contains nothing");
        list.remove("a");
        check(list.size() == 0, "removing from an empty list does nothing");

        list.add("a");
        list.add("b");
        list.add("c");
        list.add("b");
        checkContent(list, "a", "b", "c", "b");

        check(list.contains("c") && !list.contains("z"), "contains");
        checkContent(list, "a", "b", "c", "b"); // contains must not change the list

        list.set(2, "C");
        checkContent(list, "a", "b", "C", "b");

        list.remove("b"); // only the first one
        checkContent(list, "a", "C", "b");
        list.remove("b"); // last element
        list.add("d"); // adding after removing the last element
        checkContent(list, "a", "C", "d");
        list.remove("a"); // first element
        checkContent(list, "C", "d");
        list.remove("missing");
        checkContent(list, "C", "d");

        list.add(null);
        check(list.contains(null), "null elements are allowed");
        list.remove(null);
        checkContent(list, "C", "d");

        checkThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        checkThrows(IndexOutOfBoundsException.class, () -> list.get(2));
        checkThrows(IndexOutOfBoundsException.class, () -> list.set(2, "x"));

        list.clear();
        check(list.isEmpty(), "clear");
        list.add("again");
        checkContent(list, "again");

        Iterator<String> it = list.iterator();
        it.next();
        checkThrows(NoSuchElementException.class, it::next);
    }

    /** Runs the same random operations on this list and on Java's own, then compares them. */
    private static void testAgainstJava(List<Integer> list) {
        java.util.List<Integer> expected = new java.util.ArrayList<>();
        Random random = new Random(1);
        for (int step = 0; step < 5000; step++) {
            Integer value = random.nextInt(200);
            int operation = random.nextInt(10);
            if (operation < 5) {
                list.add(value);
                expected.add(value);
            } else if (operation < 8) {
                list.remove(value);
                expected.remove(value);
            } else if (!expected.isEmpty()) {
                int index = random.nextInt(expected.size());
                list.set(index, value);
                expected.set(index, value);
            }
            check(list.size() == expected.size(), "same size as Java");
            check(list.contains(value) == expected.contains(value), "same contains as Java");
        }
        checkContent(list, expected.toArray(new Integer[0]));
    }

    private static void testMap() {
        Map<String, Integer> map = new ListMap<>();
        check(map.isEmpty(), "a new map is empty");
        checkThrows(NoSuchElementException.class, () -> map.get("a"));
        map.put("a", 1);
        map.put("b", 2);
        map.put("a", 3);
        check(map.size() == 2, "an existing key isn't added twice");
        check(map.get("a") == 3 && map.get("b") == 2, "put replaces the value");
        check(map.containsKey("b") && !map.containsKey("z"), "containsKey");
    }

    private static void testMapAgainstJava() {
        Map<Integer, Integer> map = new ListMap<>();
        java.util.Map<Integer, Integer> expected = new HashMap<>();
        Random random = new Random(2);
        for (int step = 0; step < 2000; step++) {
            int key = random.nextInt(300);
            map.put(key, step);
            expected.put(key, step);
        }
        check(map.size() == expected.size(), "same map size as Java");
        Iterator<Map.Pair<Integer, Integer>> it = map.iterator();
        while (it.hasNext()) {
            Map.Pair<Integer, Integer> pair = it.next();
            check(expected.get(pair.key).equals(pair.value), "same map value as Java");
        }
    }

    private static void testLambda() {
        List<Integer> numbers = new LinkedList<>();
        Lambda.iter(Lambda.generate(3, () -> 7), numbers::add);
        checkContent(numbers, 7, 7, 7);
        numbers.set(1, 8);
        checkContent(Lambda.map(numbers, n -> "n" + n), "n7", "n8", "n7");
        checkContent(Lambda.filter(numbers, n -> n % 2 == 0), 8);
    }

    /** Compares the list with the expected elements, both by index and with the iterator. */
    @SafeVarargs
    private static <T> void checkContent(List<T> list, T... expected) {
        check(list.size() == expected.length, "size");
        Iterator<T> it = list.iterator();
        for (int i = 0; i < expected.length; i++) {
            check(expected[i].equals(list.get(i)), "element " + i);
            check(it.hasNext() && expected[i].equals(it.next()), "iterator at " + i);
        }
        check(!it.hasNext(), "end of the iterator");
    }

    private static void check(boolean condition, String message) {
        checks++;
        if (!condition) {
            throw new AssertionError("Failed: " + message);
        }
    }

    private static void checkThrows(Class<? extends Exception> type, Runnable action) {
        checks++;
        try {
            action.run();
        } catch (Exception e) {
            if (type.isInstance(e)) {
                return;
            }
            throw new AssertionError("Expected " + type.getSimpleName() + ", got " + e);
        }
        throw new AssertionError("Expected " + type.getSimpleName());
    }
}
