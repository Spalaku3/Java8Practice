package com.shiva.practice.FunctionalInterface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerPractice {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");

        // Create a Consumer to print each name
        Consumer<String> namePrinter = name -> System.out.println("Hello, " + name);

        // Iterate over the list and apply the Consumer
        names.forEach(namePrinter);
    }
}
