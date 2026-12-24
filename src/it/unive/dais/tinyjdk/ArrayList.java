package it.unive.dais.tinyjdk;

import java.util.Objects;

/** List backed by an array that doubles in size when it is full. */
public class ArrayList<T> implements List<T> {

    private static final int INITIAL_CAPACITY = 100;

    private T[] a;
    private int sz;

    public ArrayList() {
        clear();
    }

    @Override
    public void add(T o) {
        if (sz == a.length) {
            T[] bigger = newArray(a.length * 2);
            System.arraycopy(a, 0, bigger, 0, sz);
            a = bigger;
        }
        a[sz++] = o;
    }

    @Override
    public boolean contains(T t) {
        return indexOf(t) >= 0;
    }

    @Override
    public int size() {
        return sz;
    }

    @Override
    public void remove(T o) {
        int index = indexOf(o);
        if (index < 0) {
            return;
        }
        // Shift the following elements one place to the left
        System.arraycopy(a, index + 1, a, index, sz - index - 1);
        a[--sz] = null;
    }

    @Override
    public void clear() {
        a = newArray(INITIAL_CAPACITY);
        sz = 0;
    }

    @Override
    public T get(int index) {
        checkIndex(index);
        return a[index];
    }

    @Override
    public void set(int index, T element) {
        checkIndex(index);
        a[index] = element;
    }

    private int indexOf(T t) {
        for (int i = 0; i < sz; i++) {
            if (Objects.equals(a[i], t)) {
                return i;
            }
        }
        return -1;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= sz) {
            throw new IndexOutOfBoundsException("Index " + index + ", size " + sz);
        }
    }

    // Java can't create a generic array directly, so an Object array is cast instead
    @SuppressWarnings("unchecked")
    private T[] newArray(int length) {
        return (T[]) new Object[length];
    }
}
