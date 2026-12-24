package it.unive.dais.tinyjdk;

/** Visits the elements of a collection in order. */
public interface Iterator<T> {

    boolean hasNext();

    /** Returns the next element, or throws NoSuchElementException if there are none left. */
    T next();
}
