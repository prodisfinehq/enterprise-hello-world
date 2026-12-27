package com.example.hello;

public class DefaultGreetingStrategy implements GreetingStrategy {
    @Override
    public Greeting greet(String name) {
        String who = name == null || name.isBlank() ? "World" : name.strip();
        return new Greeting("Hello, " + who + "!", "The Hello Committee");
    }
}
