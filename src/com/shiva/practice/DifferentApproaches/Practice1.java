package com.shiva.practice.DifferentApproaches;

import java.util.Arrays;
import java.util.*;

public class Practice1 {
    // Find the sum of all elements in a List using streams
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,2,3,4,5);

//        Integer s =nums.stream().reduce(Integer::sum).get();
//        int sum = nums.stream().mapToInt(Integer::intValue).sum();

//        System.out.println(s);
//        System.out.println(sum);

        // Find the max element using Streams

//        int mm=nums.stream().max(Comparator.naturalOrder()).get();
//        System.out.println(mm);

        // Find the count of strings that start with a character using streams
        List<String> fruits = Arrays.asList("Apple","Banana","cherry","berry","coconut","cantalopue");
//        Long c=fruits.stream().filter(v -> v.startsWith("b")).count();
//        System.out.println(c);

        //Convert a List into the Uppercase using streams
//        List<String> ls= fruits.stream().map(String::toUpperCase).collect(Collectors.toList());
//        System.out.println(ls);

        // Find the even numbers using streams
        // Count the number of elements in a list that satisfy  a specific condition using streams

//        Long nu=nums.stream().filter( n -> n%2 != 0).count();
//        System.out.println(nu);

        // Find the averages of a List of Floating point numbers using streams
        List<Double> floatNums = Arrays.asList(1.1,1.2,1.3,1.4,1.5,1.6);
//
//            double d =floatNums.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
//            System.out.println(d);

//        String d =fruits.stream().collect(Collectors.joining("+"));
//        System.out.println(d);

        //remove duplicate elements from the list using streams
//        List<Double> doubleNums = Arrays.asList(1.1,1.2,1.1,1.4,1.2,1.6);
//        List<Double> k =doubleNums.stream().distinct().collect(Collectors.toList());
//        System.out.println(k);

//        List<String> words = Arrays.asList("Apple","Banana","cherry","coconut","cantalopue");
//        words.stream().mapToInt(String::length).forEach(System.out::println);


        List<Integer> pk = Arrays.asList(1,2,3,4,5,5,2,22,10 ,15);
//
//        int c =pk.stream().reduce(1, (a,b)->a*b);
//        System.out.println(c);
//
//
//        Stream.iterate(new int[]{0,1}, pair -> new int[]{pair[1],pair[0]+pair[1]}).limit(20).map(pair -> pair[0]).
//                forEach(System.out::println);

//        pk.stream().map( n -> {
//            if(n%2 == 0){
//                return "Even";
//            }else{
//                return "Odd";
//            }
//        }).forEach(System.out::println);


//        Set<Integer> n = new HashSet<>();
//        pk.stream().filter(n::add).forEach(System.out::println);




    }




}
