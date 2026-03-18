package com.codingNinjas.carDealership;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class CarTest {

    @ParameterizedTest
    @MethodSource("carCases")
    void storesOwnerAndReturnsCarInfo(Car car, String owner, String expectedInfo) {
        car.setOwnerName(owner);

        assertEquals(owner, car.getOwnerName());
        assertEquals(expectedInfo, car.getInfo());
    }

    private static Stream<Arguments> carCases() {
        SportsCar sportsCarWithSportsTyre = new SportsCar();
        sportsCarWithSportsTyre.setTyre(new SportsTyre());

        return Stream.of(
                Arguments.of(new FamilyCar(new NormalTyre()), "Bipin", "a family car with normal tyre"),
                Arguments.of(new FamilyCar(new SportsTyre()), "Anaya", "a family car with sports tyre"),
                Arguments.of(sportsCarWithSportsTyre, "Rahul", "a sports car with sports tyre"),
                Arguments.of(new Truck(new HeavyTyre()), "Riya", "a truck with heavy tyre")
        );
    }
}
