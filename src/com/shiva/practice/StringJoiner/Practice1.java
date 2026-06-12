package com.shiva.practice.StringJoiner;

import java.util.StringJoiner;

public class Practice1 {

    public static void main(String[] args) {
        //String s = "Shiva Sharan";
        StringJoiner joiner = new StringJoiner(",","[","]");
        joiner.add("Shiva")
                .add("Sharan")
                .add("Palakurthi");
        System.out.println(joiner.toString());
    }
}
