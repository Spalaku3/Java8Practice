package com.shiva.practice.Volatile;

public class Singleton {
    public String configValue;
    public static Singleton instance;

    public Singleton(String value){
        System.out.println("Singleton Class private Constructor");
        this.configValue = value;
    }

    public static Singleton getInstance(String value){
        if(instance == null){
            instance = new Singleton(value);
        }
        return instance;
    }

    public String getConfigValue() {
        return configValue;
    }

}
