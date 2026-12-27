package com.example.hello;

// TODO: a manager for the provider
public final class GreetingStrategyFactoryProvider {
    private GreetingStrategyFactoryProvider() {}

    public static GreetingStrategyFactory getGreetingStrategyFactory() {
        return DefaultGreetingStrategy::new;
    }
}
