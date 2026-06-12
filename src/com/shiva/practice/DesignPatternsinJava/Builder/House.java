package com.shiva.practice.DesignPatternsinJava.Builder;

public class House {

    private int houseNo;
    private int stories;
    private int noOfRooms;
    private int noOfEntries;
    private int noOfExits;
    private int noOfHouses;

    private House(HouseBuilder houseBuilder)
    {
        this.stories = houseBuilder.stories;
        this.noOfRooms = houseBuilder.noOfRooms;
        this.noOfExits = houseBuilder.noOfExits;
        this.noOfHouses = houseBuilder.noOfHouses;
        this.noOfEntries = houseBuilder.noOfEntries;
        this.houseNo = houseBuilder.houseNo;

    }

    @Override
    public String toString() {
        return "House{" +
                "houseNo=" + houseNo +
                ", stories=" + stories +
                ", noOfRooms=" + noOfRooms +
                ", noOfEntries=" + noOfEntries +
                ", noOfExits=" + noOfExits +
                ", noOfHouses=" + noOfHouses +
                '}';
    }

    public int getHouseNo() {
        return houseNo;
    }

    public int getStories() {
        return stories;
    }

    public int getNoOfRooms() {
        return noOfRooms;
    }

    public int getNoOfEntries() {
        return noOfEntries;
    }

    public int getNoOfExits() {
        return noOfExits;
    }

    public int getNoOfHouses() {
        return noOfHouses;
    }

    public static class HouseBuilder {
        private int houseNo;
        private int stories;
        private int noOfRooms;
        private int noOfEntries;
        private int noOfExits;
        private int noOfHouses;

        public HouseBuilder setHouseNo(int houseNo) {
            this.houseNo = houseNo;
            return this;
        }
        public HouseBuilder setStories(int stories) {
            this.stories = stories;
            return this;
        }

        public HouseBuilder setNoOfRooms(int noOfRooms) {
            this.noOfRooms = noOfRooms;
            return this;
        }

        public HouseBuilder setNoOfEntries(int noOfEntries) {
            this.noOfEntries = noOfEntries;
            return this;
        }
        public HouseBuilder setNoOfExits(int noOfExits) {
            this.noOfExits = noOfExits;
            return this;
        }
        public HouseBuilder setNoOfHouses(int noOfHouses) {
            this.noOfHouses = noOfHouses;
            return this;
        }

        public House build() {
            return new House(this);
        }
    }
}
