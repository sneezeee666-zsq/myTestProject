package com.nuist.test1HashMap;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Entry<K,V> {
    K key;
    V value;

}
