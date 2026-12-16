package com.example.hello;

public final class HelloWorld {

    private HelloWorld() {
    }

    static String greeting(String name) {
        return "Hello, " + name + "!";
    }

    public static void main(String[] args) {
        System.out.println(greeting("World") + " Java " + System.getProperty("java.version"));
    }
}
