package com.codingNinjas.carDealership;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import org.junit.jupiter.api.Test;
import org.springframework.context.support.ClassPathXmlApplicationContext;

class CarSelectionWorkflowTest {

    @Test
    void selectsFamilyCarWithSportsTyre() {
        try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml")) {
            CarSelectionWorkflow workflow = new CarSelectionWorkflow(
                    context,
                    scannerFor("Bipin", "1", "2")
            );

            String output = ConsoleTestSupport.captureOutput(workflow::run);

            assertTrue(output.contains("Welcome to the Car Dealership Application"));
            assertTrue(output.contains("Please select your car of choice:"));
            assertTrue(output.contains("Please select the tyre type for the family car:"));
            assertTrue(output.contains("Bipin owns a family car with sports tyre"));
        }
    }

    @Test
    void selectsSportsCarWithHeavyTyre() {
        try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml")) {
            CarSelectionWorkflow workflow = new CarSelectionWorkflow(
                    context,
                    scannerFor("Anaya", "2", "2")
            );

            String output = ConsoleTestSupport.captureOutput(workflow::run);

            assertTrue(output.contains("Please select the tyre type for the sports car:"));
            assertTrue(output.contains("Anaya owns a sports car with heavy tyre"));
        }
    }

    @Test
    void retriesInvalidMenuChoiceBeforeContinuing() {
        try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml")) {
            CarSelectionWorkflow workflow = new CarSelectionWorkflow(
                    context,
                    scannerFor("Bipin", "9", "3")
            );

            String output = ConsoleTestSupport.captureOutput(workflow::run);

            assertTrue(output.contains("Invalid choice."));
            assertTrue(output.contains("Bipin owns a truck with heavy tyre"));
        }
    }

    @Test
    void retriesBlankOwnerNameBeforeContinuing() {
        try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml")) {
            CarSelectionWorkflow workflow = new CarSelectionWorkflow(
                    context,
                    scannerFor("", "Bipin", "3")
            );

            String output = ConsoleTestSupport.captureOutput(workflow::run);

            assertTrue(output.contains("Value cannot be blank. Please try again."));
            assertTrue(output.contains("Bipin owns a truck with heavy tyre"));
        }
    }

    private Scanner scannerFor(String... lines) {
        String input = String.join(System.lineSeparator(), lines) + System.lineSeparator();
        return new Scanner(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
    }
}
