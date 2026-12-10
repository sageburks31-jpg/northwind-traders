package com.pluralsight;

public class App {
    public static void main(String[] args) {
        System.getenv("DB_PASSWORD");
        System.out.println(System.getenv("DB_PASSWORD").length());
    }
}