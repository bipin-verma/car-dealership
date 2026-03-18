package com.codingNinjas.carDealership;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;

public class CarSelectionWorkflow {

    private final ApplicationContext context;
    private final Scanner scanner;

    public CarSelectionWorkflow(ApplicationContext context, Scanner scanner) {
        this.context = context;
        this.scanner = scanner;
    }

    public void run() {
        System.out.println("Welcome to the Car Dealership Application");
        String ownerName = promptForNonBlank("Please enter your name:");
        Integer carChoice = promptForMenuChoice(
                "Please select your car of choice:",
                "1. Family car",
                "2. Sports car",
                "3. Truck"
        );

        Car car = getCarFromChoice(carChoice);
        car.setOwnerName(ownerName);
        System.out.println(car.getOwnerName() + " owns " + car.getInfo());
    }

    private Car getCarFromChoice(int carChoice) {
        return switch (carChoice) {
            case 1 -> context.getBean(getFamilyCarBeanId(), Car.class);
            case 2 -> context.getBean(getSportsCarBeanId(), Car.class);
            case 3 -> context.getBean("truck", Car.class);
            default -> throw new IllegalArgumentException("Unsupported car choice: " + carChoice);
        };
    }

    private String getFamilyCarBeanId() {
        Integer tyreChoice = promptForMenuChoice(
                "Please select the tyre type for the family car:",
                "1. Normal tyre",
                "2. Sports tyre"
        );

        return switch (tyreChoice) {
            case 1 -> "familyCarNormalTyre";
            case 2 -> "familyCarSportsTyre";
            default -> throw new IllegalArgumentException("Unsupported family car tyre choice: " + tyreChoice);
        };
    }

    private String getSportsCarBeanId() {
        Integer tyreChoice = promptForMenuChoice(
                "Please select the tyre type for the sports car:",
                "1. Sports tyre",
                "2. Heavy tyre"
        );

        return switch (tyreChoice) {
            case 1 -> "sportsCarSportsTyre";
            case 2 -> "sportsCarHeavyTyre";
            default -> throw new IllegalArgumentException("Unsupported sports car tyre choice: " + tyreChoice);
        };
    }

    private Integer promptForMenuChoice(String prompt, String... options) {
        while (true) {
            System.out.println(prompt);
            for (String option : options) {
                System.out.println(option);
            }

            Integer choice = parseInteger(readLine());
            if (choice != null && choice >= 1 && choice <= options.length) {
                return choice;
            }

            System.out.println("Invalid choice.");
        }
    }

    private String promptForNonBlank(String prompt) {
        while (true) {
            System.out.println(prompt);
            String value = readLine();
            if (value != null && !value.isBlank()) {
                return value;
            }

            System.out.println("Value cannot be blank. Please try again.");
        }
    }

    private String readLine() {
        if (!scanner.hasNextLine()) {
            return null;
        }

        return scanner.nextLine().trim();
    }

    private Integer parseInteger(String input) {
        if (input == null || input.isBlank()) {
            return null;
        }

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException exception) {
            return null;
        }
    }
}
