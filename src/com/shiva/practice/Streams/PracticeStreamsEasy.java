package com.shiva.practice.Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class PracticeStreamsEasy {
    public static void main(String[] args) {

        /* 1. Print all Even numbers from a list */

        List<Integer> ls = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        ls.stream().filter(x -> x % 2 == 0).forEach(System.out::println);

        // 2. Count the number of strings with length > 3

        List<String> list = Arrays.asList("Java", "is", "fun", "Stream", "API");
        long count = list.stream().filter(x -> x.length() > 3).count();
        System.out.println("Count the number of strings with length > 3 : " + count);

        //  3. Convert a list of strings to uppercase
        List<String> lk =list.stream().map(String::toUpperCase).toList();
        System.out.println("List of String Converted to UpperCase elements :" + lk);

        //  4. Find the first element in a list (if present)
        Optional<Integer> first = ls.stream().findFirst();
        first.ifPresent(System.out::println);
    }
}
