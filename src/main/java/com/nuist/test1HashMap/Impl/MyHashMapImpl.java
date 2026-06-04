package com.nuist.test1HashMap.Impl;

import com.nuist.test1HashMap.Entry;
import com.nuist.test1HashMap.MyHashMap;

import java.util.LinkedList;


//手撕HashMap
public class MyHashMapImpl<K,V> implements MyHashMap<K,V> {
    private final LinkedList<Entry<K,V>>[] table;
    private static final int CAPACITY = 2000;
    int size = 0;
    public MyHashMapImpl() {
        table = new LinkedList[CAPACITY];
    }

    @Override
    public V put(K key, V value) {
        size++;
        int hash = key.hashCode() % CAPACITY;
        //如果链表为空，则创建一个链表
        if(table[hash] == null){
            table[hash] = new LinkedList<>();
        }
        //遍历链表，如果key已经存在，则更新value
        for(Entry<K,V> entry : table[hash]){
            if(entry.getKey().equals(key)){
                V oldValue = entry.getValue();
                entry.setValue(value);
                return oldValue;
            }
        }
        table[hash].add(new Entry<>(key,value));
        return null;
    }

    @Override
    public V get(K key) {
        int hash = key.hashCode() % CAPACITY;
        if(table[hash]== null){
            return null;
        }
        for(Entry<K,V> entry : table[hash]){
            if(entry.getKey().equals(key)){
                return entry.getValue();
            }
        }
        return null;
    }
}
