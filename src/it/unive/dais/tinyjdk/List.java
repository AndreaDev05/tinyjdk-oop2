package it.unive.dais.tinyjdk;

import java.util.NoSuchElementException;

/** An ordered collection with access by index. */
public interface List<T> extends Collection<T> {

    T get(int index);

    void set(int index, T element);

    /** Default iterator based on get. Lists with slow access by index should override it. */
    @Override
    default Iterator<T> iterator() {
        return new Iterator<>() {
            private int pos = 0;

            @Override
            public boolean hasNext() {
                return pos < size();
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return get(pos++);
            }
        };
    }
}
