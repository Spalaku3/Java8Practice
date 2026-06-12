package com.shiva.latestPractice.Multithreading;

public class MultithreadMain {
    public static void main(String[] args) {
//        Multithreading multithreading = new Multithreading();
//        Multithreading multithreading1 = new Multithreading();
//        multithreading.start();
//        multithreading1.start();
        for (int i = 0; i < 4; i++) {
            Multithreading multithreading = new Multithreading(i);
            Thread thread = new Thread(multithreading);
            thread.start();
        }
    }
}
