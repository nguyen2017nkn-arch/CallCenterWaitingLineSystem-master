/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datastructure;

/**
 *
 * @author Administrator
 */
import java.util.HashMap;

public class MyHashMap<K, V> implements MyMap<K, V> {
    private final HashMap<K, V> coreMap = new HashMap<>();

    public MyHashMap() {}

    @Override
    public void put(K key, V value) {
        coreMap.put(key, value);
    }

    @Override
    public V get(K key) {
        return coreMap.get(key);
    }

    @Override
    public boolean containsKey(K key) {
        return coreMap.containsKey(key);
    }

    @Override
    public V remove(K key) {
        return coreMap.remove(key);
    }

    @Override
    public int size() {
        return coreMap.size();
    }

    @Override
    public boolean isEmpty() {
        return coreMap.isEmpty();
    }

    @Override
    public void clear() {
        coreMap.clear();
    }
}