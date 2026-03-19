package com.re;

import com.re.exception.InvalidAgeException;
import com.re.exception.InvalidEmailException;

import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class UserApp {
    private static final Scanner scanner = new Scanner(System.in);

    public static void registerUser(String name, String ageInput, String email)
            throws InvalidAgeException, InvalidEmailException {
        int age = Integer.parseInt(ageInput);
        if (age < 18) {
            throw new InvalidAgeException("Invalid age! Age must be larger than 18!");
        } else if (!email.contains("@")) {
            throw new InvalidEmailException("Invalid email! Email must have @ character!");
        }
    }

    public static void saveUserToFile(String userData)
            throws FileNotFoundException {
        throw new FileNotFoundException("File not found to save!");
    }

    public static void main(String[] args) {
        try {
            System.out.print("Please enter your name: ");
            String name = scanner.nextLine();

            System.out.print("Please enter your age: ");
            int age = scanner.nextInt();
            scanner.nextLine();
            String ageInput = String.valueOf(age);

            System.out.print("Please enter your email: ");
            String email = scanner.nextLine();

            registerUser(name, ageInput, email);
            saveUserToFile(null);

        } catch (NumberFormatException e) { // Unchecked Exception
            System.out.println("Invalid age! Error is: " + e);
        } catch (InputMismatchException e) { // Unchecked Exception
            System.out.println("Business error: Age not enough to register system!");
        } catch (Exception e) {
            System.out.println("Exception occur: " + e);
        } finally {
            System.out.println("Completed registration processing!...");
            scanner.close();
        }
    }
}
