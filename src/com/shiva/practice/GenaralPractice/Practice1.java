package com.shiva.practice.GenaralPractice;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Practice1 {
    public static void main(String[] args) {
        List<List<String>> str = Arrays.asList(Arrays.asList("Shiva","Sharan","Palakurthi"),Arrays.asList("Raja","Karthik","Palakurthi"));
        //List<List<String>> str3 = Arrays.asList(Arrays.asList("Shiva","Sharan","Palakurthi"),Arrays.asList("Raja","Karthik","Palakurthi"));

        List<List<String>> str1 = str.stream().map(x->x).toList();
        System.out.println(str1);

        List<String> str2 = str.stream().flatMap(Collection::stream).toList();
        System.out.println(str2);

        IntStream.range(0,10).mapToObj(j -> j+" "+( j%2 == 0 ? "is even":"is odd")).forEach(System.out::println);

        String s = "Shiva";
        s= "sharan";
        System.out.println(s);

        StringBuffer buffer = new StringBuffer();
        buffer.append("shiva");
        buffer.append("sharan");
        buffer.append("palakurthi");

        System.out.println(buffer);

        StringBuilder builder = new StringBuilder();
        builder.append("shiva");
        builder.append("sharan");
        builder.append("palakurthi");
        System.out.println(builder);

    }
}
