package com.example.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HelloWorldTest {

    @Test
    void greetsByName() {
        assertEquals("Hello, World!", HelloWorld.greeting("World"));
    }
}
