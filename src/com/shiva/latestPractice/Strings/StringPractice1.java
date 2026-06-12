package com.shiva.latestPractice.Strings;

public class StringPractice1 {
    public static void main(String[] args){
//        String s1 = new String("Hello");
//        String s2 = new String("Hello");
//
//        StringBuffer s3 = new StringBuffer("Hello");
//        StringBuffer s4 = new StringBuffer("Hello");
//
//        StringBuilder s5 = new StringBuilder("Hello");
//        StringBuilder s6 = new StringBuilder("Hello");

        StringBuffer s7   = new StringBuffer();


//        System.out.println(s1.equals(s2));
//        System.out.println(s3.equals(s4));
//        System.out.println(s5.equals(s6));

        Thread t1 = new Thread(() -> {
                for(int i=0;i<1000;i++){
                    s7.append("a");
        }
        });

        Thread t2 = new Thread(() -> {
            for(int i=0;i<1000;i++){
                s7.append("a");
            }
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Final Length : " + s7.length());
    }
}
