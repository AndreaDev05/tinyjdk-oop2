package it.unive.dais.tinyjdk;

import java.util.NoSuchElementException;
import java.util.Objects;

/** Singly linked list. It keeps a reference to the last node, so adding at the end is fast. */
public class LinkedList<T> implements List<T> {

    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int sz;

    @Override
    public T get(int index) {
        return seek(index).data;
    }

    @Override
    public void set(int index, T element) {
        seek(index).data = element;
    }

    @Override
    public void add(T o) {
        Node<T> node = new Node<>(o);
        if (head == null) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;
        sz++;
    }

    @Override
    public boolean contains(T t) {
        for (Node<T> n = head; n != null; n = n.next) {
            if (Objects.equals(n.data, t)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int size() {
        return sz;
    }

    @Override
    public void remove(T o) {
        Node<T> previous = null;
        for (Node<T> n = head; n != null; n = n.next) {
            if (Objects.equals(n.data, o)) {
                if (previous == null) {
                    head = n.next;
                } else {
                    previous.next = n.next;
                }
                if (n == tail) {
                    tail = previous;
                }
                sz--;
                return;
            }
            previous = n;
        }
    }

    @Override
    public void clear() {
        head = null;
        tail = null;
        sz = 0;
    }

    /** Follows the links, so a full visit doesn't restart from the head for every element. */
    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private Node<T> current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                if (current == null) {
                    throw new NoSuchElementException();
                }
                T data = current.data;
                current = current.next;
                return data;
            }
        };
    }

    private Node<T> seek(int index) {
        if (index < 0 || index >= sz) {
            throw new IndexOutOfBoundsException("Index " + index + ", size " + sz);
        }
        Node<T> n = head;
        for (int i = 0; i < index; i++) {
            n = n.next;
        }
        return n;
    }
}
