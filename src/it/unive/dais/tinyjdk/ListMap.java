package it.unive.dais.tinyjdk;

import java.util.NoSuchElementException;

public class ListMap<K,V> implements Map<K,V> {

    private List<Map.Pair<K,V>> l;

    public ListMap() {
        l = new ArrayList<>();
    }

    @Override
    public void put(K key, V value) {
        l.add(new Map.Pair<>(key, value));
    }

    @Override
    public V get(K key) {
        Iterator<Map.Pair<K,V>> i = iterator();
        while (i.hasNext()) {
            Map.Pair<K,V> p = i.next();
            if (p.key.equals(key)) {
                return p.value;
            }
        }
        throw new NoSuchElementException(); // guarda bene la differenza tra eccezioni checked e unchecked
    }

    @Override
    public int size() {
        return l.size();
    }

    @Override
    public boolean containsKey(K key) {
        Iterator<Map.Pair<K,V>> i = iterator();
        while (i.hasNext()) {
            Map.Pair<K,V> p = i.next();
            if (p.key.equals(key)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public Iterator<Pair<K, V>> iterator() {
        return l.iterator();
    }
}
