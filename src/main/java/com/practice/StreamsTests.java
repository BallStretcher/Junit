package com.practice;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StreamsTests {
    record Car(String type,String maker, String model, String color,Integer engineCapacity) {}
    public static List<Car> cars = List.of(
            new Car("Sedan", "Toyota", "Camry", "Black", 2500),
            new Car("Sedan", "Toyota", "Corolla", "White", 1800),
            new Car("SUV", "Honda", "CR-V", "Black", 2000),
            new Car("SUV", "Honda", "HR-V", "Gray", 1500),
            new Car("Hatchback", "Volkswagen", "Golf", "Blue", 1600),
            new Car("Hatchback", "Volkswagen", "Polo", "Red", 1200),
            new Car("Coupe", "BMW", "M4", "Black", 3000),
            new Car("Sedan", "BMW", "3 Series", "White", 2000),
            new Car("SUV", "Toyota", "RAV4", "White", 2500),
            new Car("Pickup", "Ford", "Ranger", "Blue", 2800)
    );//проще попросить ИИ помочь с заполнением
    public static void main(String[] args) {

        List<Car> whiteSedans = cars.stream().filter(car -> car.type.equals("Sedan") && car.color.equals("White")).toList();//лямбда для выборки двух нужных значений
        long a = cars.stream().count();

        for (Car car : whiteSedans) {
            System.out.println(car);
        }
        List<String> makerModelColor = cars.stream().flatMap(car -> Stream.of(car.maker,car.model, car.color)).toList();
        for(String maker : makerModelColor) {
            System.out.print(maker);
        }

    }
    @Test
    @DisplayName("bigTankCars")
    void bigTankCars() {
        assertEquals(0, bigTankCars(4000,cars),"Должно быть ноль");
        assertEquals(6, bigTankCars(2000,cars),"Должно быть шесть");
        assertEquals(9, bigTankCars(1500,cars),"Должно быть девять");


    }
    public static long bigTankCars(Integer size, List<Car> list) {
        return cars.stream().filter(car -> car.engineCapacity>=size).count();
    }
}
