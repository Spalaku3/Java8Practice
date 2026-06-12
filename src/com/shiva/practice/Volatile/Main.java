package com.shiva.practice.Volatile;

public class Main {
    public static void main(String[] args) {
        Singleton s = Singleton.getInstance("Shiva");
        Singleton s1 = Singleton.getInstance("Sharan");

        System.out.println("First call"+ s.getConfigValue());
        System.out.println("First call"+ s1.getConfigValue());
    }
}
