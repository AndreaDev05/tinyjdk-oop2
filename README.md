# TinyJDK

Reimplementazione in **Java** di un piccolo insieme di strutture dati e collezioni in stile
JDK, costruite da zero. Progetto del corso di **Programmazione a Oggetti** all'Università
Ca' Foscari di Venezia (package `it.unive.dais`).

## Contenuto

Gerarchia di interfacce e implementazioni che ricalca la Java Collections Framework:

- `Iterable` / `Iterator` — iterazione generica
- `Collection`, `List` → `ArrayList`, `LinkedList`
- `Map` → `ListMap`
- `Lambda` — funzioni come oggetti

Il progetto mette in pratica **incapsulamento, interfacce, generics e astrazione**,
riscrivendo "in piccolo" le collezioni che di solito diamo per scontate.

## Struttura

```
src/
├── it/unive/dais/tinyjdk/   # collezioni: List, ArrayList, LinkedList, Map, Iterator...
└── it/unive/dais/lamda/     # Lambda
```

## Compilazione

```bash
javac -d out $(find src -name '*.java')
```

## Autore

Andrea Matteazzi — Università Ca' Foscari di Venezia.
