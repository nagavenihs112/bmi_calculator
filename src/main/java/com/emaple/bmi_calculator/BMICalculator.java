package com.emaple.bmi_calculator;

import java.util.Scanner;

public class BMICalculator {

    public static double calculateBMI(double weight, double height) {

        if (weight <= 0 || height <= 0) {
            throw new IllegalArgumentException(
                "Weight and height must be positive."
            );
        }

        double bmi = weight / (height * height);

        return Math.round(bmi * 100.0) / 100.0;
    }

    public static String getCategory(double bmi) {

        if (bmi <= 0) {
            throw new IllegalArgumentException(
                "BMI must be positive."
            );
        }

        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25.0) {
            return "Normal weight";
        } else if (bmi < 30.0) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== BMI CALCULATOR =====");

        System.out.print("Enter weight in kg: ");
        double weight = scanner.nextDouble();

        System.out.print("Enter height in meters: ");
        double height = scanner.nextDouble();

        try {
            double bmi = calculateBMI(weight, height);

            String category = getCategory(bmi);

            System.out.println("\n===== BMI REPORT =====");
            System.out.println("Weight: " + weight + " kg");
            System.out.println("Height: " + height + " m");
            System.out.println("BMI: " + bmi);
            System.out.println("Category: " + category);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        scanner.close();
    }
}
