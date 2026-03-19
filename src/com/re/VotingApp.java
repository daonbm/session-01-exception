package com.re;

import com.re.exception.InvalidAgeException;

import java.util.Scanner;

public class VotingApp {
    private static final Scanner scanner = new Scanner(System.in);

    public static void validate(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("not valid");
        } else {
            System.out.println("welcome to vote");
        }
    }

    static void main(String args[]) {
        try {
            System.out.print("Please enter your age: ");
            int age = scanner.nextInt();
            scanner.nextLine();

            validate(age);
        } catch (Exception m) {
            System.out.println("Exception occur: " + m);
        } finally {
            scanner.close();
        }

        System.out.println("rest of the code...");
    }
}
