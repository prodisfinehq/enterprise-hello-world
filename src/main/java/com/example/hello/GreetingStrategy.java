package com.example.hello;

/** There is one way to say hello. We are ready for the second. */
public interface GreetingStrategy {
    Greeting greet(String name);
}
