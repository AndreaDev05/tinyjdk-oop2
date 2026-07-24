package it.unive.dais.tinyjdk;

public interface Collection<T> extends Iterable<T>
{
    void add(T o); // in java fa un return di bool
    boolean contains(T t); // in java la contains prende qualsiasi cosa, prende generics
    int size();
    void remove(T o);
    void clear();
    default boolean isEmpty()
    {
        return size() == 0; // posso farlo perché size() non dipende da una classe, ma si appoggia solo
                            // ai metodi delle interfaccie
                            // usiamo size() e non sz perché facendo così modifichiamo il minimo possibile
    }
}
