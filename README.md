# TinyJDK

![Java](https://img.shields.io/badge/Java-B5541C?style=flat-square&logo=openjdk&logoColor=white)

A small version of the Java Collections Framework, written to learn how it works inside: interfaces, generics, iterators and lambdas. Exercise for the Object-Oriented Programming course at Ca' Foscari University of Venice.

**Status:** work in progress. See [what still needs work](#what-still-needs-work).

## What's inside

| Type | Description |
|---|---|
| `Iterable`, `Iterator` | Generic iteration |
| `Collection`, `List`, `Map` | Interfaces, with some default methods |
| `ArrayList` | List on an array that doubles in size when full |
| `LinkedList` | Singly linked list |
| `ListMap` | Map stored as a list of key and value pairs |
| `Lambda` | `map`, `filter`, `iter` and `generate`, written with functional interfaces. It works on the standard Java collections |

## Compile

You need a Java Development Kit (JDK).

```bash
git clone https://github.com/AndreaDev05/tinyjdk-oop2.git
cd tinyjdk-oop2
javac -d out $(find src -name '*.java')
```

## What still needs work

- [ ] `ArrayList` and `LinkedList`: write `remove`
- [ ] `ArrayList.set`: stop throwing an exception after a valid update
- [ ] `LinkedList.add`: handle an empty list
- [ ] `LinkedList.contains`: search without changing the list
- [ ] `ListMap.put`: replace the value when the key already exists

## Author

[Andrea Matteazzi](https://github.com/AndreaDev05)
