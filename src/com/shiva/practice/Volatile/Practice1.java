package com.shiva.practice.Volatile;

import com.shiva.practice.Reflection.Practice;

public class Practice1 extends Thread{
 private static volatile int i = 1;
 private String name;

 public Practice1(String name){
     this.name = name;
     System.out.println(Thread.currentThread().getName() + " " + name);
 }

    public void  run() {
        synchronized (Practice1.class) {
            i++;
            System.out.println(i);
        }
    }



    public static void main(String[] args) {
      Practice1 practice1 = new Practice1("Practice1 Thread1");
        Practice1 practice2 = new Practice1("Practice2 Thread2");
      practice1.start();
      practice2.start();

    }
}
