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
  private static final int PRINT_LIST_OF_TRAIN_DEPARTURES = 1;
  private static final int ADD_TRAIN_DEPARTURE = 2;
  private static final int ASSIGN_TRACK_TO_TRAIN_DEPARTURE = 3;
  private static final int ADD_DELAY_TO_TRAIN_DEPARTURE = 4;
  private static final int SEARCH_FOR_TRAIN_DEPARTURES = 5;
  private static final int SORT_LIST_OF_TRAIN_DEPARTURES = 6;
  private static final int UPDATE_CURRENT_TIME = 7;
  private static final int DELETE_TRAIN = 8;
  private static final int EXIT_PROGRAM = 9;


  //Static variables for the search menu
  private static final int SEARCH_FOR_TRAIN_DEPARTURES_WITH_LINE = 1;
  private static final int SEARCH_FOR_TRAIN_DEPARTURE_WITH_TRAIN_NUMBER = 2;
  private static final int SEARCH_FOR_TRAIN_DEPARTURES_WITH_DESTINATION = 3;
  private static final int SEARCH_FOR_TRAIN_DEPARTURES_WITH_TRACK = 4;


  //Static variables for the sort menu
  private static final int SORT_BY_DEPARTURE_TIME = 1;
  private static final int SORT_BY_LINE = 2;
  private static final int SORT_BY_TRAIN_NUMBER = 3;
  private static final int SORT_BY_DESTINATION = 4;
  private static final int SORT_BY_TRACK = 5;

  //Back to main menu
  private static final int BACK_TO_MAIN_MENU = 0;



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
    trainList.addTrainDepartureWithoutDelayAndTrack(16, 0, "L2", 105, "Ål");
    trainList.addTrainDepartureWithoutDelay(17, 0, "F4", 106, "Bergen", 3);
    trainList.addTrainDepartureWithoutTrack(18, 0, "L2", 107, "Ål", 0, 15);
    trainList.addTrainDeparture(19, 0, "F4", 108, "Bergen", 1, 0, 15);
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
        5. Search for train departures
        6. Sort list of train departures
        7. Update current time
        8. Delete train
        9. Exit the program
        """);

    int choice = validateIntegerInput("", 1, 8);
    switch (choice) {

      case PRINT_LIST_OF_TRAIN_DEPARTURES:
        printListOfTrainDepartures();
        break;

      case ADD_TRAIN_DEPARTURE:
        addTrainDeparture();
        break;

      case ASSIGN_TRACK_TO_TRAIN_DEPARTURE:
        assignTrackToTrainDeparture();
        break;

      case ADD_DELAY_TO_TRAIN_DEPARTURE:
        addDelayToTrainDeparture();
        break;

      case SEARCH_FOR_TRAIN_DEPARTURES:
        searchRegister();
        break;

      case SORT_LIST_OF_TRAIN_DEPARTURES:
        sortRegister();
        break;

      case UPDATE_CURRENT_TIME:
        updateCurrentTime();
        break;

      case DELETE_TRAIN:
        deleteTrain();
        break;

      case EXIT_PROGRAM:
        exitProgram();
        break;

      default:
    }
  }

  private void printListOfTrainDepartures() {
    if (trainList.getTrainList().isEmpty()) {
      System.out.println("No trains found");
    } else {
      trainList.sortTrainListBasedOnDepartureTime();
      for (TrainDeparture trainDeparture : trainList.getTrainList()) {
        System.out.println(trainDeparture);
      }
    }
  }

  private void addTrainDeparture() {

    int departureHour = validateIntegerInput("Please enter the departure hour:", 0, 23);
    int departureMinute = validateIntegerInput("Please enter the departure minute:", 0, 59);
    String line = validateStringInput("Please enter the line");
    int trainNumber = validateIntegerInput("Please enter the train number:", 0, 999);

    if (checkDuplicateTrainNumber(trainNumber)) {
      System.out.println("Train number already exists");
      return;
    }

    String destination = validateStringInput("Please enter the destination");
    String trackAssigned = promptYesOrNo("Has the train been assigned a track? (y/n)");

    if (trackAssigned.equals("y")) {
      int track = validateIntegerInput("Please enter the track number:", 0, 99);

      String delayed = promptYesOrNo("Is the train currently delayed? (y/n)");

      if (delayed.equals("y")) {
        int delay = validateIntegerInput("Please enter the delay in minutes:", 0, 1439);
        int delayHour = delay / 60;
        int delayMinute = delay % 60;

        trainList.addTrainDeparture(departureHour, departureMinute, line, trainNumber,
            destination, track, delayHour, delayMinute);

      } else {
        trainList.addTrainDepartureWithoutDelay(departureHour, departureMinute, line,
            trainNumber, destination, track);
      }

    } else {
      String delayed = promptYesOrNo("Is the train currently delayed? (y/n)");

      if (delayed.equals("y")) {
        int delay = validateIntegerInput("Please enter the delay in minutes:", 0, 1439);
        int delayHour = delay / 60;
        int delayMinute = delay % 60;

        trainList.addTrainDepartureWithoutTrack(departureHour, departureMinute, line, trainNumber,
            destination, delayHour, delayMinute);

      } else {
        trainList.addTrainDepartureWithoutDelayAndTrack(departureHour, departureMinute, line,
            trainNumber, destination);
      }
    }
    System.out.println("Train " + trainNumber + " has been added to the train list.");
  }

  private void assignTrackToTrainDeparture() {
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
  }

  private void addDelayToTrainDeparture() {
    int trainNumber = validateIntegerInput("Please enter the train number:", 0, 999);
    boolean trainFound = false;
    for (TrainDeparture traindeparture : trainList.getTrainList()) {
      if (traindeparture.getTrainNumber() == trainNumber) {
        int delay = validateIntegerInput("Please enter the delay in minutes:", 0, 1439);

        int newHour = (traindeparture.getDepartureTime().getHour() * 60 + delay) / 60;

        if (newHour > 23) {
          System.out.println("The train will depart the next day, "
              + "and is therefore removed from the list");
          trainList.deleteTrainDeparture(traindeparture.getTrainNumber());
          return;
        }

        System.out.println(newHour);
        traindeparture.setDelay(delay / 60, delay % 60);
        System.out.println("Delay is set to " + LocalTime.of(delay / 60, delay % 60)
            + " on train " + trainNumber + ".");
        trainFound = true;
        break;
      }
    }
    if (!trainFound) {
      System.out.println("Train not found");
    }
  }

  private void searchForTrainDeparturesWithLine() {
    String line = validateStringInput("Please enter the line:");
    ArrayList<TrainDeparture> trainsWithLine = trainList.searchForTrainDeparturesWithLine(line);
    if (trainsWithLine.isEmpty()) {
      System.out.println("No trains found");
    } else {
      for (TrainDeparture trainDeparture : trainsWithLine) {
        System.out.println(trainDeparture);
      }
    }
  }

  private void searchForTrainDepartureWithTrainNumber() {
    int trainNumber = validateIntegerInput("Please enter the train number:", 0, 999);
    TrainDeparture traindeparture = trainList.searchForTrainDepartureWithTrainNumber(trainNumber);
    if (traindeparture == null) {
      System.out.println("Train not found");
    } else {
      System.out.println(traindeparture);
    }
  }

  private void searchForTrainDeparturesWithDestination() {
    String destination = validateStringInput("Please enter the destination:");
    ArrayList<TrainDeparture> trainsWithDestination =
        trainList.searchForTrainDeparturesWithDestination(destination);
    if (trainsWithDestination.isEmpty()) {
      System.out.println("No trains found");
    } else {
      for (TrainDeparture trainDeparture : trainsWithDestination) {
        System.out.println(trainDeparture);
      }
    }
  }

  private void sortRegisterByDepartureTime() {
    trainList.sortTrainListBasedOnDepartureTime();
    for (TrainDeparture trainDeparture : trainList.getTrainList()) {
      System.out.println(trainDeparture);
    }
  }

  private void sortRegisterByLine() {
    trainList.sortTrainListBasedOnLine();
    for (TrainDeparture trainDeparture : trainList.getTrainList()) {
      System.out.println(trainDeparture);
    }
  }

  private void sortRegisterByTrainNumber() {
    trainList.sortTrainListBasedOnTrainNumber();
    for (TrainDeparture trainDeparture : trainList.getTrainList()) {
      System.out.println(trainDeparture);
    }
  }

  private void sortRegisterByDestination() {
    trainList.sortTrainListBasedOnDestination();
    for (TrainDeparture trainDeparture : trainList.getTrainList()) {
      System.out.println(trainDeparture);
    }
  }

  private void sortRegisterByTrack() {
    trainList.sortTrainListBasedOnTrack();
    for (TrainDeparture trainDeparture : trainList.getTrainList()) {
      System.out.println(trainDeparture);
    }
  }

  private void searchForTrainDeparturesWithTrack() {
    int track = validateIntegerInput("Please enter the track number:", 0, 99);
    ArrayList<TrainDeparture> trainsWithTrack = trainList.searchForTrainDeparturesWithTrack(track);
    if (trainsWithTrack.isEmpty()) {
      System.out.println("No trains found");
    } else {
      for (TrainDeparture trainDeparture : trainsWithTrack) {
        System.out.println(trainDeparture);
      }
    }
  }

  private void updateCurrentTime() {
    int currentHour = validateIntegerInput("Please enter the current hour:", 0, 23);
    int currentMinute = validateIntegerInput("Please enter the current minute:", 0, 59);
    if (LocalTime.of(currentHour, currentMinute).isBefore(currentTime)) {
      System.out.println("The selected time can't be earlier than the current time");
    } else {
      trainList.removeTrainDeparturesAlreadyDeparted(currentHour, currentMinute);
      currentTime = LocalTime.of(currentHour, currentMinute);
      System.out.println("The current time is now " + currentTime + ".");
    }
  }

  private void deleteTrain() {
    int trainNumber = validateIntegerInput("Please enter the train number:", 0, 999);
    boolean trainFound = false;
    for (TrainDeparture traindeparture : trainList.getTrainList()) {
      if (traindeparture.getTrainNumber() == trainNumber) {
        trainList.deleteTrainDeparture(traindeparture.getTrainNumber());
        System.out.println("Train " + trainNumber + " has been deleted.");
        trainFound = true;
        break;
      }
    }
    if (!trainFound) {
      System.out.println("Train not found");
    }
  }

  private void exitProgram() {
    System.out.println("Thank you for using the Train Dispatch App!");
    run = false;
  }

  private void searchRegister() {
    boolean run = true;
    while (run) {
      System.out.println("""
          
          Please choose an option from the menu below:
          1. Search for train departures with line
          2. Search for train departure with train number
          3. Search for train departures with destination
          4. Search for train departures with track
          0. Back to main menu
          """);

      int choice = validateIntegerInput("", 0, 4);
      switch (choice) {

        case SEARCH_FOR_TRAIN_DEPARTURES_WITH_LINE:
          searchForTrainDeparturesWithLine();
          break;

        case SEARCH_FOR_TRAIN_DEPARTURE_WITH_TRAIN_NUMBER:
          searchForTrainDepartureWithTrainNumber();
          break;

        case SEARCH_FOR_TRAIN_DEPARTURES_WITH_DESTINATION:
          searchForTrainDeparturesWithDestination();
          break;

        case SEARCH_FOR_TRAIN_DEPARTURES_WITH_TRACK:
          searchForTrainDeparturesWithTrack();
          break;

        case BACK_TO_MAIN_MENU:
          run = false;
          break;

        default:
      }
    }
  }

  private void sortRegister() {
    boolean run = true;
    while (run) {
      System.out.println("""
          
          Please choose an option from the menu below:
          1. Sort by departure time
          2. Sort by line
          3. Sort by train number
          4. Sort by destination
          5. Sort by track
          0. Back to main menu
          """);

      int choice = validateIntegerInput("", 0, 5);
      switch (choice) {

        case SORT_BY_DEPARTURE_TIME:
          sortRegisterByDepartureTime();
          break;

        case SORT_BY_LINE:
          sortRegisterByLine();
          break;

        case SORT_BY_TRAIN_NUMBER:
          sortRegisterByTrainNumber();
          break;

        case SORT_BY_DESTINATION:
          sortRegisterByDestination();
          break;

        case SORT_BY_TRACK:
          sortRegisterByTrack();
          break;

        case BACK_TO_MAIN_MENU:
          run = false;
          break;

        default:
      }
    }
  }
}