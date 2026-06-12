package com.shiva.latestPractice.Strings;

import java.util.Arrays;
import java.util.*;
import java.util.stream.*;

public class StreamsPractice2 {

    public static void main(String[] args) {
        // Filter Even Numbers from the list of given Integers
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> newList = list.stream().filter(v -> v % 2 == 0).collect(Collectors.toList());
        System.out.println(newList);

        // Convert Strings into upperCase
        List<String> words = Arrays.asList("java", "stream", "api");
        List<String> newWords = words.stream().map(String::toUpperCase).toList();
        System.out.println(newWords);

        // Count how many numbers are greater than 5
        List<Integer> numbers = Arrays.asList(2, 5, 8, 3, 9, 1, 7);
        long count = numbers.stream().sorted().filter( v -> v > 5).count();
        System.out.println(count);

        // Find the first number greater than 5
        List<Integer> numbers1 = Arrays.asList(1, 2, 8, 3, 9, 4);
        int num1 = numbers.stream().filter( v -> v > 5).findFirst().orElse(0);
        System.out.println(num1);

        // Sum of all the Numbers in a list
        List<Integer> numbers2 = Arrays.asList(10, 20, 30, 40);
        int sum =numbers2.stream().reduce(0, Integer::sum);
        System.out.println(sum);

        // Group Numbers by even or odd
        List<Integer> numbers3 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);
        Map<String, List<Integer>> ll =numbers3.stream().collect(Collectors.groupingBy(n -> n % 2 == 0 ? "Even" : "Odd"));
        System.out.println(ll);

        // Find the missing Number from the list of Numbers
        int [] arr = {2,3,3,3,4,4,5,7,8,9,1};
        Set<Integer>lkp = Arrays.stream(arr)
                .boxed()
                .collect(Collectors.toSet());

        List<Integer> lpp = IntStream.rangeClosed(1,9).filter(y -> !lkp.contains(y)).boxed().collect(Collectors.toList());
        System.out.println(lpp);

        // Flat Map usuage

        List<Integer> l1 = Arrays.asList(1,2,3);
        List<Integer> l2 = Arrays.asList(3,4,5);
        List<Integer> l3 = Arrays.asList(5,6,8);
        List<List<Integer>> ls = Arrays.asList(l1, l2, l3);
        HashSet<Integer> hs = new HashSet<>();
        List<Integer> lsa = ls.stream().
                flatMap(l -> l.stream()).
                filter(j -> hs.add(j)).
                collect(Collectors.toList());
        List<Integer> lsp = ls.stream().
                flatMap(l -> l.stream()).
                distinct().
                collect(Collectors.toList());

        System.out.println(lsa);
        System.out.println(lsp);

    }
}
