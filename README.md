# data-structures-reimplementation

Java reimplementations of `ArrayList` and a doubly linked list, built from scratch
to learn how the Java Collections Framework works internally.

## Contents

- `ArrayList` — a resizable array-backed list. Grows by 1.5x when full.
- `LinkedList` — a doubly linked list with `head` and `tail` pointers, implementing the
  `List`, `Deque`, and `Queue` operations.
- `Collection`, `Queue`, `Deque` — interfaces that mirror the `java.util` versions.

## Design notes

- Null elements are rejected. Methods that insert a value throw `IllegalArgumentException`
  on `null`, and lookups such as `contains` return `false` for `null`.
- Out-of-range indexes throw `IndexOutOfBoundsException`.
- Removing from an empty list throws `NoSuchElementException`, while `poll`/`peek` return `null`.

## Usage

```java
ArrayList<String> list = new ArrayList<>();
list.add("a");
list.add("b");
System.out.println(list);
System.out.println(list.contains("a")); // true
```
OR
```java
List<String> list = new ArrayList<>();
list.add("a");
list.add("b");
System.out.println(list);
System.out.println(list.contains("a")); // true
```

## Status

Work in progress. Some methods, such as `clone`, are not yet implemented, and iterators
do not detect concurrent modification.

## License

Add a license file (for example, MIT) so others know how they can use the code.
