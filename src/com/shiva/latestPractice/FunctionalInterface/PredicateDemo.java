package com.shiva.latestPractice.FunctionalInterface;

import java.util.function.Predicate;

public class PredicateDemo {
    public static void main(String[] args) {
        Predicate<Integer> predicate = (i) -> {

            if (i % 2 == 0) {
                return true;
            }
            return false;
        };
        System.out.println("The number is " + predicate.test(5));
    }
}
