package com.shiva.practice.GenaralPractice;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Practice3 {
    public static void main(String[] args) {
        Map<Boolean, List<Integer>> partitionedNumbers = IntStream.range(0, 10).boxed().collect(Collectors.partitioningBy(i -> i % 2 == 0));
        List<Integer> evenNumbers = partitionedNumbers.get(true);
        List<Integer> oddNumbers = partitionedNumbers.get(false);
        System.out.println("Even numbers: " + evenNumbers);
        System.out.println("Odd numbers: " + oddNumbers);

        String str = "Shiva";

        char [] c=str.toCharArray();

        for(int i=c.length-1;i>=0;i--){
            System.out.print(c[i]);
        }


        StringBuilder builder = new StringBuilder(str);
        builder.reverse();

        System.out.println(builder);


        String k = "@dsfdf#$%m^kD*&jkkj(nj)";

        String ne = k.replaceAll("[^a-zA-Z0-9]","");
        System.out.println(ne);
    }
}
