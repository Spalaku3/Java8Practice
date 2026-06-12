package com.shiva.practice.Trees;

public class Main {

    public static void main(String[] args) {
        BinarySearch search = new BinarySearch();
        search.insert(8);
        search.insert(7);
        search.insert(12);
        search.insert(15);
        search.insert(2);
        search.insert(5);

        search.inOrder();
    }
}
