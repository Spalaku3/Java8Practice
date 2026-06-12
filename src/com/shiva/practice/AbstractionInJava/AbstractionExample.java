package com.shiva.practice.AbstractionInJava;


class Cat extends Animal {

    @Override
    void eat() {
        System.out.println("cat eat");
    }

    @Override
    void sleep() {
        System.out.println("cat sleep");
    }
}

class Dog extends Animal {
    @Override
    void eat() {
        System.out.println("dog eat");
    }

    @Override
    void sleep() {
        System.out.println("dog sleep");
    }
}



public class AbstractionExample {
    public static void main(String[] args) {
        Cat c = new Cat();
        Dog d = new Dog();
        c.eat();
        c.sleep();
        d.eat();
        d.sleep();
    }
}
