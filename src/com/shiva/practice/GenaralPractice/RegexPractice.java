package com.shiva.practice.GenaralPractice;

import java.util.Scanner;

public class RegexPractice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string: ");
        String s = sc.nextLine();
        validatePassword(s);
    }

    private static void validatePassword(String s) {
        String pattern = "[a-zA-Z0-9]";
        int count =0;
        if (s.equals(pattern)) {
            System.out.println("Your password is correct");
        }else{
            System.out.println("Your password is incorrect.Please try again");
            count++;

        }
    }
}
