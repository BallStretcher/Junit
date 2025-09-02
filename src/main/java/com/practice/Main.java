package com.practice;
import org.junit.jupiter.api.*;

import java.util.Scanner;
import java.util.stream.DoubleStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

    }
    @Test
    @DisplayName("Add 2 nums")
    void add() {
        assertEquals(4, 2 + 2);
        System.out.println("nums added");
    }

    static double add(double... operands) {
        return DoubleStream.of(operands)
                .sum();
    }

    @Test
    @DisplayName("Mult 2 nums")
    void multiply()
    {
        assertEquals(4, multiply(2, 2));
        System.out.println("nums multiplied");
    }

    static double multiply(double... operands) {
        return DoubleStream.of(operands)
                .reduce(1, (a, b) -> a * b);
    }
    @Test
    @DisplayName("said smth")
    void say() {
        assertEquals("You said: Hello World!", say("Hello World!"));
        System.out.println("said correctly");
    }
    static String say(String said){
        return "You said: " + said;
    }
}