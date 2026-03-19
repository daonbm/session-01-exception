package com.re.service;

import java.util.Scanner;

public class CalculatorService {
    private static final Scanner scanner = new Scanner(System.in);

    public static int div(int a, int b) {
        int divAB = 0;

        try {
            if (b == 0) {
                do {
                    System.out.println("Invalid number b! Please enter again!");
                    System.out.print("Enter number b: ");
                    b = scanner.nextInt();
                    scanner.nextLine();
                } while (b == 0);
            }
            divAB = a / b;
        } catch (ArithmeticException e) {
            System.out.println("Invalid number b!");
//            e.printStackTrace(); // debug
        }

        return divAB;
    }
}
