package com.shiva.practice.GenaralPractice;

// Online Java Compiler
// Use this editor to write, compile and run your Java code online

class Singleton {
    private static Singleton instance;

    Singleton() {
        System.out.println("This is the Singleton Constructor");
    }

    public String getInstance(){
        return "Shiva";
    }

//    public static Singleton getInstance() {
//        if(instance == null){
//            synchronized(Singleton.class){
//            instance  = new Singleton();
//        }
//        }
//        return instance;
//    }
    }


class Practice5 {
    public static void main(String[] args) {

        //Singleton singleton1 = Singleton.getInstance();
        //Singleton singleton2 = Singleton.getInstance();
        Singleton s1 = new Singleton();
        Singleton s2 = new Singleton();
//        if (singleton1 == singleton2) {
//            System.out.println("Both objects are the same instance.");
//        }
        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());

    }
}