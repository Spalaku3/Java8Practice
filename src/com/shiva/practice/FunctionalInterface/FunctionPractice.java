package com.shiva.practice.FunctionalInterface;

import java.util.function.Function;

public class FunctionPractice {
    public static void main(String[] args) {
        Function<Integer, Integer> f = x -> x + 2;
        System.out.println(f.apply(5));
    }
}
