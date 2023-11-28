package edu.ntnu.stud;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * This class contains methods for validating user input.
 * It is used by the UserInterface class.
 *
 * @author Edvard Harbo
 *
 * @version 0.3
 * @since 0.3
 */
public class InputValidator {

  /**
   * Private constructor to prevent instantiation.
   */
  private InputValidator() {}

  /**
   * Validates user input for integers.
   *
   * @param prompt the prompt to display to the user
   * @param min the minimum value for the input
   * @param max the maximum value for the input
   * @return the validated input
   */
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
        sc.next();  // Consume the invalid input to prevent an infinite loop
      }
    }
    return input;
  }

  /**
   * Validates user input for strings.
   *
   * @param prompt the prompt to display to the user
   * @return the validated input
   */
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

  /**
   * Validates user input for yes or no.
   *
   * @param prompt the prompt to display to the user
   * @return boolean true if yes, false if no
   */
  protected static boolean promptYesOrNo(String prompt) {
    Scanner sc = new Scanner(System.in);
    String input;
    while (true) {
      System.out.println(prompt);
      input = sc.next();
      if (input.equalsIgnoreCase("y")) {
        return true;
      } else if (input.equalsIgnoreCase("n")) {
        return false;
      } else {
        System.out.println("Please enter y or n");
      }
    }
  }
}