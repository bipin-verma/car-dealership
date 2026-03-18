package com.codingNinjas.carDealership;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.context.support.ClassPathXmlApplicationContext;

class ApplicationContextTest {

    @Test
    void loadsAllCarBeansFromXmlConfiguration() {
        try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml")) {
            Car familyCarNormalTyre = context.getBean("familyCarNormalTyre", Car.class);
            Car familyCarSportsTyre = context.getBean("familyCarSportsTyre", Car.class);
            Car sportsCarSportsTyre = context.getBean("sportsCarSportsTyre", Car.class);
            Car sportsCarHeavyTyre = context.getBean("sportsCarHeavyTyre", Car.class);
            Car truck = context.getBean("truck", Car.class);

            assertNotNull(familyCarNormalTyre);
            assertNotNull(familyCarSportsTyre);
            assertNotNull(sportsCarSportsTyre);
            assertNotNull(sportsCarHeavyTyre);
            assertNotNull(truck);

            assertEquals("a family car with normal tyre", familyCarNormalTyre.getInfo());
            assertEquals("a family car with sports tyre", familyCarSportsTyre.getInfo());
            assertEquals("a sports car with sports tyre", sportsCarSportsTyre.getInfo());
            assertEquals("a sports car with heavy tyre", sportsCarHeavyTyre.getInfo());
            assertEquals("a truck with heavy tyre", truck.getInfo());
        }
    }
}
