package it.unive.dais.tinyjdk;

import java.util.NoSuchElementException;
import java.util.Objects;

/** Map stored as a list of pairs. Simple, but each search reads the list from the start. */
public class ListMap<K, V> implements Map<K, V> {

    private final List<Map.Pair<K, V>> pairs = new ArrayList<>();

    @Override
    public void put(K key, V value) {
        Map.Pair<K, V> pair = new Map.Pair<>(key, value);
        int index = indexOf(key);
        if (index < 0) {
            pairs.add(pair);
        } else {
            pairs.set(index, pair);
        }
    }

    @Override
    public V get(K key) {
        int index = indexOf(key);
        if (index < 0) {
            throw new NoSuchElementException("Key not found: " + key);
        }
        return pairs.get(index).value;
    }

    @Override
    public int size() {
        return pairs.size();
    }

    @Override
    public boolean containsKey(K key) {
        return indexOf(key) >= 0;
    }

    @Override
    public Iterator<Map.Pair<K, V>> iterator() {
        return pairs.iterator();
    }

    private int indexOf(K key) {
        for (int i = 0; i < pairs.size(); i++) {
            if (Objects.equals(pairs.get(i).key, key)) {
                return i;
            }
        }
        return -1;
    }
}
