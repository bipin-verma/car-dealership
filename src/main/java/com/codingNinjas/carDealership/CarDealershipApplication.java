package com.codingNinjas.carDealership;

import java.util.Scanner;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class CarDealershipApplication {

    public static void main(String[] args) {
        try (
                ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
                Scanner scanner = new Scanner(System.in)
        ) {
            new CarSelectionWorkflow(context, scanner).run();
        }
    }

}
