package com.example.hello;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class Main {
    private static final Logger LOG = LogManager.getLogger(Main.class);

    private Main() {}

    public static void main(String[] args) throws Exception {
        String name = args.length > 0 ? args[0] : "World";
        LOG.info("Somebody wants a greeting: {}", name);
        Greeting greeting = GreetingStrategyFactoryProvider.getGreetingStrategyFactory()
                .createGreetingStrategy()
                .greet(name);
        System.out.println(new ObjectMapper().writeValueAsString(greeting));
    }
}
