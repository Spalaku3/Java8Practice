package com.shiva.practice.GenaralPractice;

import java.util.Arrays;

public class Practice4 {
    public static void main(String[] args) {
        String s =" j a v a Sh i va";
        System.out.println(s.replaceAll(" ",""));

        char l = 'a';
        String k ="ShivaSharanPalakurthi";
        char []c = k.toCharArray();
        int cnt =1;
        for(int i=0;i<c.length;i++){
            if(c[i] == l) {
                c[i] = String.valueOf(cnt).charAt(0);
                cnt++;
            }
        }

        System.out.println(Arrays.toString(c));
    }
}
