package it.unive.dais.tinyjdk;

public class LinkedList<T> implements List<T> {

    protected class Node {
        T data;
        Node next;

        public Node(T o) {
            this.data = o;
            this.next = null; // non necessaria, in java sono gia inizializzati a null i reference type
        }
    }

    protected Node head;
    protected int sz;

    public LinkedList() {
        clear();
    }

    private Node seek(int index) {
        // se index non valido
        if (index < 0 || index >= size()) {throw new RuntimeException();}

        // trovo elemento la posizione indicata
        Node it = head;
        for (int i = 0; i < index; i++) {
            it = it.next;
        }

        return it;
    }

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
        seek(size()-1).next = new Node(o);
        sz++;
    }

    @Override
    public boolean contains(T t)
    {
        if(size() == 0)return false;
        while(head != null) {
            if(head.data.equals(t))return true;
            head = head.next;
        }
        return false;
    }

    @Override
    public int size() {
        return sz;
    }

    @Override
    public void remove(T o) {

    }

    @Override
    public void clear()
    {
        head = null;
        sz = 0;
    }

    @Override
    public boolean isEmpty(){
        return size() == 0;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            Node current = head;
            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                T d = current.data;
                current = current.next;
                return d;
            }
        };
    }
}
