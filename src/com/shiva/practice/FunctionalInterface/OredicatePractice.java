package com.shiva.practice.FunctionalInterface;

import java.util.function.Predicate;

public class OredicatePractice {
    public static void main(String[] args) {
        Predicate<Integer> predicate = x -> x % 2 == 0;
        System.out.println(predicate.test(5));
    }
}
