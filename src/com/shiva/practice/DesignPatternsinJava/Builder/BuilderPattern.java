package com.shiva.practice.DesignPatternsinJava.Builder;

public class BuilderPattern {
    public static void main(String[] args) {
        House house = new House.HouseBuilder().setHouseNo(1).setNoOfHouses(2).setNoOfEntries(2).setNoOfRooms(2).build();

        System.out.println(house.toString());
    }
}
