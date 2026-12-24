# TinyJDK

![Java](https://img.shields.io/badge/Java-B5541C?style=flat-square&logo=openjdk&logoColor=white)

A small version of the Java Collections Framework, written to learn how it works inside: interfaces, generics, iterators and lambdas. It started as an exercise for the Object-Oriented Programming course at Ca' Foscari University of Venice.

## Example

```java
List<Integer> numbers = new LinkedList<>();
for (int i = 1; i <= 6; i++) {
    numbers.add(i);
}
numbers.remove(4);

List<Integer> even = Lambda.filter(numbers, n -> n % 2 == 0);
List<Integer> squares = Lambda.map(even, n -> n * n);
Lambda.iter(squares, n -> System.out.println(n)); // 4, then 36
```

## What's inside

| Type | Description |
|---|---|
| `Iterable`, `Iterator` | Generic iteration |
| `Collection`, `List`, `Map` | Interfaces, with some default methods |
| `ArrayList` | List on an array that doubles in size when full |
| `LinkedList` | Singly linked list with a reference to the last node |
| `ListMap` | Map stored as a list of key and value pairs |
| `Lambda` | `iter`, `map`, `filter` and `generate`, which take functions as parameters |

## Cost of the main operations

| Operation | `ArrayList` | `LinkedList` |
|---|---|---|
| `add` at the end | O(1) amortised | O(1) |
| `get`, `set` | O(1) | O(n) |
| `contains`, `remove` | O(n) | O(n) |

In `ListMap`, `put`, `get` and `containsKey` are O(n), because each search reads the list from the start. A hash table would make them faster.

## Run it

You need a Java Development Kit (JDK), version 9 or later.

```bash
git clone https://github.com/AndreaDev05/tinyjdk-oop2.git
cd tinyjdk-oop2
javac -d out $(find src test -name '*.java')

java -cp out it.unive.dais.Demo         # short example
java -cp out it.unive.dais.TinyJdkTest  # tests
```

The tests cover edge cases, such as empty lists and removing the first or last element. They also run thousands of random operations on these collections and on Java's own, and check that the results match.

## Author

[Andrea Matteazzi](https://github.com/AndreaDev05)
