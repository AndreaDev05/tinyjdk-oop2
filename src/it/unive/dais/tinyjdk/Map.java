package it.unive.dais.tinyjdk;

/** Links each key to one value. */
public interface Map<K, V> extends Iterable<Map.Pair<K, V>> {

    class Pair<K, V> {
        public final K key;
        public final V value;

        public Pair(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    /** Adds the pair, or replaces the value if the key is already there. */
    void put(K key, V value);

    /** Returns the value of the key, or throws NoSuchElementException if it isn't there. */
    V get(K key);

    int size();

    boolean containsKey(K key);

    default boolean isEmpty() {
        return size() == 0;
    }
}
