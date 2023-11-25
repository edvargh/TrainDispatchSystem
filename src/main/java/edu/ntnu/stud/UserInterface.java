package edu.ntnu.stud;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * This class represents the user interface for the train dispatch application.
 * It is responsible for all user interaction.
 * It is also responsible for creating and maintaining the train list.
 * The class responds to invalid data by throwing an InputMismatchException.
 * author @Edvard Harbo
 *
 * @version 0.3
since 0.3
 */
public class UserInterface {

  //Static variables for the menu
  private static final int PRINT_LIST_OF_TRAINS = 1;
  private static final int ADD_TRAIN_DEPARTURE = 2;
  private static final int ASSIGN_TRACK_TO_TRAIN_DEPARTURE = 3;
  private static final int ADD_DELAY_TO_TRAIN_DEPARTURE = 4;
  private static final int FIND_TRAIN_WITH_TRAIN_NUMBER = 5;
  private static final int FIND_TRAINS_WITH_DESTINATION = 6;
  private static final int UPDATE_CURRENT_TIME = 7;
  private static final int EXIT_PROGRAM = 8;


  private TrainList trainList;
  private LocalTime currentTime;
  private boolean run = true;

  private int validateIntegerInput(String prompt, int min, int max) {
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

  private String validateStringInput(String prompt) {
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

  private boolean checkDuplicateTrainNumber(int trainNumber) {
    for (TrainDeparture traindeparture : trainList.getTrainList()) {
      if (traindeparture.getTrainNumber() == trainNumber) {
        System.out.println("Train number already exists");
        return true;
      }
    }
    return false;
  }

  private String promptYesOrNo(String prompt) {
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

  /**
   * Initializes the user interface.
   * Creates a train list with some train departures.
   * The current time is set to 00:00.
   *
   */
  public void init() {
    currentTime = LocalTime.of(0, 0);
    trainList = new TrainList();
    trainList.addTrainDepartureWithoutDelayAndTrack(13, 0, "F4", 102, "Bergen");
    trainList.addTrainDepartureWithoutDelay(12, 5, "L2", 101, "Bergen", 2);
    trainList.addTrainDepartureWithoutTrack(14, 0, "L2", 103, "Ål", 0, 15);
    trainList.addTrainDeparture(15, 0, "F4", 104, "Bergen", 1, 0, 15);
  }

  /**
   * Starts the user interface.
   * The user interface is controlled by a while loop.
   * The user is presented with a menu.
   * The user can choose an option from the menu.
   * The user can choose to exit the program.
   */
  public void start() {
    System.out.println("Welcome to the Train Dispatch App!" + "\n");

    while (run) {
      showMenu();
    }
  }

  /**
   * Shows the menu.
   * The user is presented with a menu.
   * The user can choose an option from the menu.
   * The user can choose to exit the program.
   */
  public void showMenu() {
    System.out.println("""
        
        Please choose an option from the menu below:
        1. Print list of trains
        2. Add train departure
        3. Assign track to a train departure
        4. Add delay to a train departure
        5. Find train with train number
        6. Find trains with destination
        7. Update current time
        8. Exit the program
        """);

    int choice = validateIntegerInput("", 1, 8);
    switch (choice) {

      case PRINT_LIST_OF_TRAINS:
        if (trainList.getTrainList().isEmpty()) {
          System.out.println("No trains found");
        } else {
          trainList.sortTrainListBasedOnDepartureTime();
          for (TrainDeparture trainDeparture : trainList.getTrainList()) {
            System.out.println(trainDeparture);
          }
        }
        break;

      case ADD_TRAIN_DEPARTURE:

        String trackAssigned = promptYesOrNo("Has the train been assigned a track? (y/n)");
        String delayed = promptYesOrNo("Is the train currently delayed? (y/n)");

        if (trackAssigned.equals("y") && delayed.equals("y")) {
          int departureHour = validateIntegerInput("Please enter the departure hour:", 0, 23);
          int departureMinute = validateIntegerInput("Please enter the departure minute:", 0, 59);
          String line = validateStringInput("Please enter the line");
          int trainNumber = validateIntegerInput("Please enter the train number:", 0, 999);
          if (checkDuplicateTrainNumber(trainNumber)) {
            break;
          }
          String destination = validateStringInput("Please enter the destination:");
          int track = validateIntegerInput("Please enter the track number:", 0, 99);
          int delay = validateIntegerInput("Please enter the delay in minutes:", 0, 1439);
          int delayHour = delay / 60;
          int delayMinute = delay % 60;

          trainList.addTrainDeparture(departureHour, departureMinute, line, trainNumber,
              destination, track, delayHour, delayMinute);
          System.out.println("Train " + trainNumber + " has been added to the train list.");
        }

        if (trackAssigned.equals("y") && delayed.equals("n")) {
          int departureHour = validateIntegerInput("Please enter the departure hour:", 0, 23);
          int departureMinute = validateIntegerInput("Please enter the departure minute:", 0, 59);
          String line = validateStringInput("Please enter the line");
          int trainNumber = validateIntegerInput("Please enter the train number:", 0, 999);
          if (checkDuplicateTrainNumber(trainNumber)) {
            return;
          }
          for (TrainDeparture traindeparture : trainList.getTrainList()) {
            if (traindeparture.getTrainNumber() == trainNumber) {
              System.out.println("Train number already exists");
              return;
            }
          }
          String destination = validateStringInput("Please enter the destination:");
          int track = validateIntegerInput("Please enter the track number:", 0, 99);

          trainList.addTrainDepartureWithoutDelay(departureHour, departureMinute, line,
              trainNumber, destination, track);
          System.out.println("Train " + trainNumber + " has been added to the train list.");
        }

        if (trackAssigned.equals("n") && delayed.equals("y")) {

          int departureHour = validateIntegerInput("Please enter the departure hour:", 0, 23);
          int departureMinute = validateIntegerInput("Please enter the departure minute:", 0, 59);
          String line = validateStringInput("Please enter the line");
          int trainNumber = validateIntegerInput("Please enter the train number:", 0, 999);
          if (checkDuplicateTrainNumber(trainNumber)) {
            return;
          }
          for (TrainDeparture traindeparture : trainList.getTrainList()) {
            if (traindeparture.getTrainNumber() == trainNumber) {
              System.out.println("Train number already exists");
              return;
            }
          }
          String destination = validateStringInput("Please enter the destination:");
          int delay = validateIntegerInput("Please enter the delay in minutes:", 0, 1439);

          int delayHour = delay / 60;
          int delayMinute = delay % 60;

          trainList.addTrainDepartureWithoutTrack(departureHour, departureMinute, line, trainNumber,
              destination, delayHour, delayMinute);
          System.out.println("Train " + trainNumber + " has been added to the train list.");
        }

        if (trackAssigned.equals("n") && delayed.equals("n")) {

          int departureHour = validateIntegerInput("Please enter the departure hour:", 0, 23);
          int departureMinute = validateIntegerInput("Please enter the departure minute:", 0, 59);
          String line = validateStringInput("Please enter the line");
          int trainNumber = validateIntegerInput("Please enter the train number:", 0, 999);
          if (checkDuplicateTrainNumber(trainNumber)) {
            return;
          }
          for (TrainDeparture traindeparture : trainList.getTrainList()) {
            if (traindeparture.getTrainNumber() == trainNumber) {
              System.out.println("Train number already exists");
              return;
            }
          }
          String destination = validateStringInput("Please enter the destination:");

          trainList.addTrainDepartureWithoutDelayAndTrack(departureHour, departureMinute, line,
              trainNumber, destination);
          System.out.println("Train " + trainNumber + " has been added to the train list.");
        }
        break;

      case ASSIGN_TRACK_TO_TRAIN_DEPARTURE:

        int trainNumber = validateIntegerInput("Please enter the train number:", 0, 999);
        boolean trainFound = false;
        for (TrainDeparture traindeparture : trainList.getTrainList()) {
          if (traindeparture.getTrainNumber() == trainNumber) {
            int track = validateIntegerInput("Please enter the track number:", 0, 99);
            traindeparture.setTrack(track);
            System.out.println("Track " + track + " has been assigned to train "
                + trainNumber + ".");
            trainFound = true;
            break;
          }
        }
        if (!trainFound) {
          System.out.println("Train not found");
        }
        break;

      case ADD_DELAY_TO_TRAIN_DEPARTURE:

        int trainNumber2 = validateIntegerInput("Please enter the train number:", 0, 999);
        boolean trainFound2 = false;
        for (TrainDeparture traindeparture : trainList.getTrainList()) {
          if (traindeparture.getTrainNumber() == trainNumber2) {
            int delay = validateIntegerInput("Please enter the delay in minutes:", 0, 1439);
            traindeparture.setDelay(delay / 60, delay % 60);
            System.out.println("Delay is set to " + LocalTime.of(delay / 60, delay % 60)
                + " on train " + trainNumber2 + ".");
            trainFound2 = true;
            break;
          }
        }
        if (!trainFound2) {
          System.out.println("Train not found");
        }
        break;

      case FIND_TRAIN_WITH_TRAIN_NUMBER:
        int trainNumber3 = validateIntegerInput("Please enter the train number:", 0, 999);
        boolean trainFound3 = false;
        for (TrainDeparture traindeparture : trainList.getTrainList()) {
          if (traindeparture.getTrainNumber() == trainNumber3) {
            System.out.println(traindeparture);
            trainFound3 = true;
            break;
          }
        }
        if (!trainFound3) {
          System.out.println("Train not found");
        }
        break;

      case FIND_TRAINS_WITH_DESTINATION:
        String destination = validateStringInput("Please enter the destination:");
        ArrayList<TrainDeparture> trainsWithDestination =
            trainList.findTrainsWithDestination(destination);
        if (trainsWithDestination.isEmpty()) {
          System.out.println("No trains found");
        } else {
          for (TrainDeparture trainDeparture : trainsWithDestination) {
            System.out.println(trainDeparture);
          }
        }
        break;

      case UPDATE_CURRENT_TIME:
        int currentHour = validateIntegerInput("Please enter the current hour:", 0, 23);
        int currentMinute = validateIntegerInput("Please enter the current minute:", 0, 59);
        if (LocalTime.of(currentHour, currentMinute).isBefore(currentTime)) {
          System.out.println("The selected time can't be earlier than the current time");
        } else {
          trainList.removeTrainsAlreadyDeparted(currentHour, currentMinute);
          currentTime = LocalTime.of(currentHour, currentMinute);
          System.out.println("The current time is now " + currentTime + ".");
        }
        break;


      case EXIT_PROGRAM:
        System.out.println("Thank you for using the Train Dispatch App!");
        run = false;
        break;

      default:
        System.out.println("Invalid input. Enter an integer between 1 and 8");
        break;
    }
  }
}