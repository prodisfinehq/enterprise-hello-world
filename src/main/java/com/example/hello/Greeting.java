package com.example.hello;

public final class Greeting {
    private final String greeting;
    private final String approvedBy;

    public Greeting(String greeting, String approvedBy) {
        this.greeting = greeting;
        this.approvedBy = approvedBy;
    }

    public String getGreeting() {
        return greeting;
    }

    public String getApprovedBy() {
        return approvedBy;
    }
}
