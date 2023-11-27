package edu.ntnu.stud;

import java.util.InputMismatchException;
import java.util.Scanner;

public class InputValidator {

  private InputValidator() {}

  protected static int validateIntegerInput(String prompt, int min, int max) {
    Scanner sc = new Scanner(System.in);
    int input;
    while (true) {
      System.out.println(prompt);
      try {
        input = sc.nextInt();
        if (input >= min && input <= max) {
          break;
        } else {
          System.out.println("Invalid input. Enter an integer between " + min + " and " + max);
        }
      } catch (InputMismatchException e) {
        System.out.println("Invalid input. Enter an integer between " + min + " and " + max);
        sc.next();
      }
    }
    return input;
  }

  protected static String validateStringInput(String prompt) {
    Scanner sc = new Scanner(System.in);
    String input;
    while (true) {
      System.out.println(prompt);
      input = sc.next();
      if (input != null && !input.isEmpty()) {
        break;
      } else {
        System.out.println("Invalid input. Enter a non-empty string");
      }
    }
    return input;
  }

  protected static String promptYesOrNo(String prompt) {
    Scanner sc = new Scanner(System.in);
    String input;
    while (true) {
      System.out.println(prompt);
      input = sc.next();
      if (input.equalsIgnoreCase("y") || input.equalsIgnoreCase("n")) {
        break;
      } else {
        System.out.println("Please enter y or n");
      }
    }
    return input;
  }
}