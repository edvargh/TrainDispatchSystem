package edu.ntnu.stud;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * This class contains methods for validating user input.
 * It is responsible for validating user input for integers, strings and yes or no.
 * It is used by the UserInterface class.
 *
 * @author Edvard Harbo
 *
 * @version 0.3
 * @since 0.3
 */
public final class InputValidator {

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
  public static int validateIntegerInput(String prompt, int min, int max) {
    Scanner sc = new Scanner(System.in);
    int input = min - 1;
    boolean validInput = false;
    do {
      System.out.println(prompt);
      try {
        input = sc.nextInt();
        if (input >= min && input <= max) {
          validInput = true;
        } else {
          System.out.println("Invalid input. Enter an integer between " + min + " and " + max);
        }
      } catch (InputMismatchException e) {
        System.out.println("Invalid input. Enter an integer between " + min + " and " + max);
        sc.next();
      }
    } while (!validInput);
    return input;
  }

  /**
   * Validates user input for strings.
   *
   * @param prompt the prompt to display to the user
   * @return the validated input
   */
  public static String validateStringInput(String prompt) {
    Scanner sc = new Scanner(System.in);
    String input;
    boolean validInput = false;
    do {
      System.out.println(prompt);
      input = sc.next();
      if (input != null && !input.isEmpty()) {
        validInput = true;
      } else {
        System.out.println("Invalid input. Enter a non-empty string");
      }
    } while (!validInput);
    return input;
  }

  /**
   * Validates user input for yes or no.
   *
   * @param prompt the prompt to display to the user
   * @return boolean true if yes, false if no
   */
  public static boolean promptYesOrNo(String prompt) {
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