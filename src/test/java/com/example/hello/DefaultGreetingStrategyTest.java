package com.example.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultGreetingStrategyTest {
    private final GreetingStrategy strategy =
            GreetingStrategyFactoryProvider.getGreetingStrategyFactory().createGreetingStrategy();

    @Test
    void saysHelloByName() {
        assertEquals("Hello, Dave!", strategy.greet(" Dave ").getGreeting());
    }

    @Test
    void saysHelloToEverybodyElse() {
        assertEquals("Hello, World!", strategy.greet(null).getGreeting());
        assertEquals("Hello, World!", strategy.greet("  ").getGreeting());
    }
}
