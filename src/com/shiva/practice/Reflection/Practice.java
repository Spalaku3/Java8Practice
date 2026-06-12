package com.shiva.practice.Reflection;

import java.lang.reflect.Method;

public class Practice {
    public void display(){
        System.out.println("Hello World");
    }
}

class Reflection{
    public static void main(String[] args) {
        Practice p = new Practice();
        Class<? extends Practice> c =p.getClass();
        System.out.println(c.getSimpleName());
        System.out.println(c.getSuperclass());
        Method[] f = c.getDeclaredMethods();
        for(Method m : f){
            System.out.println(m.getName());
        }

    }
}
