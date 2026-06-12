package com.shiva.practice.GenaralPractice;

import com.shiva.practice.FunctionalInterface.FunctionPractice;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Practice2 {
    public static void main(String[] args) {
        String str = "Shiva Sharan";

        Map<Character,Integer> map = new HashMap<>();

        for (char ch : str.toCharArray()) {
            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            } else {
                map.put(ch, 1);
            }
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        System.out.println("===================================================");
        Map<Character, Long> m = str.chars().mapToObj(ch -> (char) ch).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        for(Map.Entry<Character, Long> entry : m.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

    }
}
