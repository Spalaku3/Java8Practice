package com.shiva.latestPractice.Strings;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamsPracticeUsingStrings {

    // Given a Sentence find the word that has the highest lenght
    public static void main(String[] args) {

        String s = "I am learning Streams API in Java";

        String longestWord = Arrays.stream(s.split(" "))
                // Compare words based purely on their length
                .max(Comparator.comparingInt(String::length))
                // Handle the case where the string might be empty
                .orElse("No words found");

        System.out.println(longestWord);

        // Remove Duplicates from a String and return the same Order
        String st = "dabcadefg";

        String nerw = st.chars().distinct().mapToObj(c -> String.valueOf((char) c))  // Converts each ASCII int back to a String character
                .collect(Collectors.joining());  ;
        System.out.println(nerw);

        String sp = "I am learning Streams API in Java";

        String second = Arrays.stream(sp.split(" "))
                // 1. Sort by length in reverse order (longest first)
                .sorted(Comparator.comparingInt(String::length).reversed())
                // 2. Skip the #1 longest word ("learning")
                .skip(1)
                // 3. Grab the new first element ("Streams")
                .findFirst()
                // 4. Safely unpack the Optional
                .orElse("No Word Found");

        System.out.println(second);

        // Find the occurance of each word in a String
        String sr = "I am Learning Streams API in Java Java";

        Map<String, Long> kl = Arrays.stream(sr.split(" ")).collect(
                Collectors.groupingBy(Function.identity(),Collectors.counting()));

        System.out.println(kl);

        int [] arr = {85,32,76,41,90,28};
        List<Integer> jk = Arrays.stream(arr).boxed().collect(Collectors.toList());
        System.out.println(jk);
        Map<Boolean,List<Integer>> pp = Arrays.stream(arr).boxed().collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println(pp);
    }

}
