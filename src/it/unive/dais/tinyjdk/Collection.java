package it.unive.dais.tinyjdk;

/** A group of elements. */
public interface Collection<T> extends Iterable<T> {

    void add(T o);

    boolean contains(T t);

    int size();

    /** Removes the first occurrence of the element. Does nothing if it isn't there. */
    void remove(T o);

    void clear();

    default boolean isEmpty() {
        return size() == 0;
    }
}
