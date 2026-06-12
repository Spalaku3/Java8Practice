package com.shiva.practice.StaticAndNonStatic;

public class Boomer {

    final int j = 10;
    static final int i =1;
    public static void main(String[] args) {
        Boomer boomer = new Boomer();
        System.out.println(i);
        System.out.println(boomer.j);
    }
}
