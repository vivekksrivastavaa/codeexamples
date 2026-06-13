package org.example.testtt;

import java.util.*;

public class CollectionExample {

    public static void main(String[] args) {

        List<String> list = new ArrayList<>();

        list.add("A");

        list.add("B");

        System.out.println(list);

        Set<String> set = new HashSet<>();

        set.add("A");

        set.add("A");

        System.out.println(set);

        Map<String, Integer> map = new HashMap<>();

        map.put("A", 1);

        System.out.println(map);

    }

}
