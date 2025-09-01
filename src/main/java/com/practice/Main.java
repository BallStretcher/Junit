package com.practice;
import org.junit.jupiter.api.*;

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
        System.out.println("Nice");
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
    }

    static double multiply(double... operands) {
        return DoubleStream.of(operands)
                .reduce(1, (a, b) -> a * b);
    }
}