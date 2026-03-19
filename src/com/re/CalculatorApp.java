package com.re;

import com.re.service.CalculatorService;

import java.util.Scanner;

public class CalculatorApp {
    private static final Scanner scanner = new Scanner(System.in);

    static void main() {
        System.out.print("Enter number a: ");
        int numberA = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter number b: ");
        int numberB = scanner.nextInt();
        scanner.nextLine();

        int result = CalculatorService.div(numberA, numberB);
        System.out.println("Result of a/b is: " + result);
    }
}
