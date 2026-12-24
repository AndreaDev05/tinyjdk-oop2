package it.unive.dais.tinyjdk;

/** Anything whose elements can be visited one by one. */
public interface Iterable<T> {

    Iterator<T> iterator();
}
