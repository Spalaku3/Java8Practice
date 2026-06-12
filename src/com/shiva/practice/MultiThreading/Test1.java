package com.shiva.practice.MultiThreading;

public class Test1 extends Thread{
    public void run(){
        try {
            for (int i = 0; i <= 5; i++) {
                System.out.println(Thread.currentThread().getName() + ":" + i);
                Thread.sleep(1000);
            }
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Test1 t = new Test1();
        t.start();
        t.join();
        try {
            for (int i = 0; i <= 5; i++) {
                System.out.println(Thread.currentThread().getName() + ":" + i);
                Thread.sleep(1000);
            }
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}
