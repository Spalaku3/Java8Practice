package com.shiva.latestPractice.Multithreading;

//public class Multithreading extends Thread{
public class Multithreading implements Runnable{
    private int threadNumber;
    public Multithreading(int threadNumber){
        this.threadNumber = threadNumber;
    }

    public void run() {
        for (int j = 0; j < 5; j++) {
            System.out.println(j + " from thread" + threadNumber);

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
