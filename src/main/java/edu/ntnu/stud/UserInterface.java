package edu.ntnu.stud;

import java.time.LocalTime;
import java.util.ArrayList;

/**
 * This class represents the user interface for the train dispatch application.
 * It is responsible for all user interaction.
 * It is also responsible for creating and maintaining the train list.
 * The class responds to invalid data by throwing an InputMismatchException.
 *
 * @author Edvard Harbo
 *
 * @version 0.3
 * @since 0.1
 */
public class UserInterface {

  //Static variables for the menu
  private static final int PRINT_THE_TRAIN_LIST_SORTED_BY_DEPARTURE_TIME = 1;
  private static final int ADD_A_TRAIN_DEPARTURE_TO_THE_LIST = 2;
  private static final int ASSIGN_A_TRACK_TO_A_TRAIN_DEPARTURE = 3;
  private static final int ADD_DELAY_TO_TRAIN_DEPARTURE = 4;
  private static final int SEARCH_FOR_TRAIN_DEPARTURES = 5;
  private static final int SORT_THE_LIST_OF_TRAIN_DEPARTURES = 6;
  private static final int UPDATE_THE_CURRENT_TIME = 7;
  private static final int DELETE_A_TRAIN_DEPARTURE_FROM_THE_LIST = 8;
  private static final int EXIT_THE_PROGRAM = 9;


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

  //Class variables
  private TrainList trainList;
  private LocalTime currentTime;


  /**
   * Initializes the user interface.
   * Creates a train list with some train departures.
   * The current time is set to 00:00.
   */
  public void init() {
    currentTime = LocalTime.of(0, 0);
    trainList = new TrainList();
    trainList.addTrainDepartureWithoutTrackAndDelay(13, 0, "F4", 102, "Bergen");
    trainList.addTrainDepartureWithoutDelay(12, 5, "G4", 101, "Trondheim", 2);
    trainList.addTrainDepartureWithoutTrack(14, 0, "L2", 103, "Kristiansand", 0, 15);
    trainList.addTrainDeparture(15, 0, "F4", 104, "Bergen", 1, 0, 15);
    trainList.addTrainDepartureWithoutTrackAndDelay(16, 0, "L2", 105, "Kristiansand");
    trainList.addTrainDepartureWithoutDelay(17, 0, "G4", 106, "Trondheim", 3);
    trainList.addTrainDepartureWithoutTrack(18, 0, "G4", 107, "Hamar", 0, 15);
    trainList.addTrainDeparture(19, 0, "G4", 108, "Hamar", 1, 0, 15);
  }

  /**
   * Starts the user interface.
   * The user interface is controlled by a while loop.
   * The user is presented with a menu.
   * The user can choose an option from the menu.
   * The user can choose to exit the program.
   */
  public void start() {
    System.out.println("Welcome to the Train Dispatch App!");
    boolean run = true;

    while (run) {
      MenuPrinter.printMainMenu();
      int choice = InputValidator.validateIntegerInput("Please enter an option below:", 1, 9);
      switch (choice) {

        case PRINT_THE_TRAIN_LIST_SORTED_BY_DEPARTURE_TIME:
          printTrainListSortedByDepartureTime();
          break;

        case ADD_A_TRAIN_DEPARTURE_TO_THE_LIST:
          addTrainDeparture();
          break;

        case ASSIGN_A_TRACK_TO_A_TRAIN_DEPARTURE:
          assignTrackToTrainDeparture();
          break;

        case ADD_DELAY_TO_TRAIN_DEPARTURE:
          addDelayToTrainDeparture();
          break;

        case SEARCH_FOR_TRAIN_DEPARTURES:
          searchRegister();
          break;

        case SORT_THE_LIST_OF_TRAIN_DEPARTURES:
          sortRegister();
          break;

        case UPDATE_THE_CURRENT_TIME:
          updateCurrentTime();
          break;

        case DELETE_A_TRAIN_DEPARTURE_FROM_THE_LIST:
          deleteTrain();
          break;

        case EXIT_THE_PROGRAM:
          run = false;
          exitProgram();
          break;

        default:
      }

    }
  }

  /**
   * Prints the train list sorted by departure time.
   */
  private void printTrainListSortedByDepartureTime() {
    trainList.sortTrainListBasedOnDepartureTime();
    printListOfTrainDepartures(trainList.getTrainList());
  }

  /**
   * Adds a train departure to the train list.
   * Checks if the train number already exists.
   * Checks if the track is assigned.
   * Checks if the train is delayed.
   * Checks if the train departs the next day.
   */
  private void addTrainDeparture() {

    int trainNumber = InputValidator.validateIntegerInput("Please enter the train number:", 0, 999);
    if (checkDuplicateTrainNumber(trainNumber)) {
      System.out.println("The train departure already exists in the list.");
      return;
    }

    int departureHour = InputValidator.validateIntegerInput(
        "Please enter the departure hour:", 0, 23);
    int departureMinute = InputValidator.validateIntegerInput(
        "Please enter the departure minute:", 0, 59);
    String line = InputValidator.validateStringInput("Please enter the line");
    String destination = InputValidator.validateStringInput("Please enter the destination");

    boolean trackAssigned = InputValidator.promptYesOrNo(
        "Has the train been assigned a track? Type y for yes, n for no");
    if (trackAssigned) {
      int track = InputValidator.validateIntegerInput("Please enter the track number:", 1, 99);
      boolean conflictFound = checkTrackDepartureTimeConflict(
          track, departureHour, departureMinute);
      if (conflictFound) {
        System.out.println("There is already a train departure on track " + track
            + " at " + LocalTime.of(departureHour, departureMinute) + ".");
        return;
      }

      boolean delayed = InputValidator.promptYesOrNo(
          "Is the train currently delayed? Type y for yes, n for no");
      if (delayed) {
        int delay = InputValidator.validateIntegerInput(
            "Please enter the delay in minutes:", 0, 1439);
        if (isNextDay(departureHour, delay)) {
          System.out.println("The train will depart the next day and cannot be added to the list.");
          return;
        }
        int delayHour = delay / 60;
        int delayMinute = delay % 60;

        trainList.addTrainDeparture(departureHour, departureMinute, line, trainNumber,
            destination, track, delayHour, delayMinute);

      } else {
        trainList.addTrainDepartureWithoutDelay(departureHour, departureMinute, line,
            trainNumber, destination, track);
      }

    } else {
      boolean delayed = InputValidator.promptYesOrNo(
          "Is the train currently delayed? Type y for yes, n for no");

      if (delayed) {
        int delay = InputValidator.validateIntegerInput(
            "Please enter the delay in minutes:", 0, 1439);
        if (isNextDay(departureHour, delay)) {
          System.out.println("The train will depart the next day and cannot be added to the list.");
          return;
        }
        int delayHour = delay / 60;
        int delayMinute = delay % 60;

        trainList.addTrainDepartureWithoutTrack(departureHour, departureMinute, line, trainNumber,
            destination, delayHour, delayMinute);

      } else {
        trainList.addTrainDepartureWithoutTrackAndDelay(departureHour, departureMinute, line,
            trainNumber, destination);
      }
    }
    System.out.println("Train departure " + trainNumber + " has been added to the train list.");
    System.out.println(trainList.searchForTrainDepartureWithTrainNumber(trainNumber));
  }

  /**
   * Assigns a track to a train departure.
   * Checks if the train departure exists.
   * Checks if the train departure already has a track assigned.
   * Checks if the user wants to assign a new track.
   */
  private void assignTrackToTrainDeparture() {
    TrainDeparture trainDeparture = findTrainDeparture();
    if (trainDeparture == null) {
      System.out.println("Train departure not found");
      return;
    }
    if (trainDeparture.getTrack() != -1) {
      boolean assignNewTrack = InputValidator.promptYesOrNo(
          "Train departure already has a track assigned. "
              + "Do you want to assign a new track? Type y for yes, n for no");
      if (!assignNewTrack) {
        return;
      }
    }
    int track = InputValidator.validateIntegerInput("Please enter the track number:", 1, 99);
    boolean conflictFound = checkTrackDepartureTimeConflict(track,
        trainDeparture.getDepartureTime().getHour(), trainDeparture.getDepartureTime().getMinute());
    if (conflictFound) {
      System.out.println("There is already a train departure on track " + track
          + " at " + trainDeparture.getDepartureTime() + ".");
      return;
    }
    trainDeparture.setTrack(track);
    System.out.println("Track " + track + " has been assigned to train "
        + trainDeparture.getTrainNumber() + ".");
  }

  /**
   * Adds delay to a train departure.
   * Checks if the train departure exists.
   * Checks if the train departure already has a delay.
   * Checks if the train departs the next day.
   */
  private void addDelayToTrainDeparture() {
    TrainDeparture trainDeparture = findTrainDeparture();
    if (trainDeparture == null) {
      System.out.println("Train departure not found");
      return;
    }
    if (trainDeparture.getDelay().isAfter(LocalTime.of(0, 0))) {
      boolean replaceDelay = InputValidator.promptYesOrNo(
          "The train departure already has a delay: " + trainDeparture.getDelay()
              + ". Do you want to replace the delay? Type y for yes, n for no");
      if (!replaceDelay) {
        return;
      }
    }
    int delay = InputValidator.validateIntegerInput(
        "Please enter the delay in minutes:", 0, 1439);
    if (isNextDay(trainDeparture.getDepartureTime().getHour(), delay)) {
      System.out.println("The train will depart the next day, "
          + "and is therefore removed from the list");
      trainList.deleteTrainDeparture(trainDeparture.getTrainNumber());
      return;
    }
    trainDeparture.setDelay(delay / 60, delay % 60);
    System.out.println("Delay is set to " + LocalTime.of(delay / 60, delay % 60)
        + " on train " + trainDeparture.getTrainNumber() + ".");
  }

  /**
   * Searches for train departures with a specific line.
   */
  private void searchForTrainDeparturesWithLine() {
    String line = InputValidator.validateStringInput("Please enter the line:");
    ArrayList<TrainDeparture> trainsWithLine = trainList.searchForTrainDeparturesWithLine(line);
    printListOfTrainDepartures(trainsWithLine);
  }

  /**
   * Searches for a train departure with a specific train number.
   * Checks if the train departure exists.
   */
  private void searchForTrainDepartureWithTrainNumber() {
    TrainDeparture trainDeparture = findTrainDeparture();
    if (trainDeparture == null) {
      System.out.println("Train not found");
    } else {
      System.out.println(trainDeparture);
    }
  }

  /**
   * Searches for train departures with a specific destination.
   */
  private void searchForTrainDeparturesWithDestination() {
    String destination = InputValidator.validateStringInput("Please enter the destination:");
    ArrayList<TrainDeparture> trainsWithDestination =
        trainList.searchForTrainDeparturesWithDestination(destination);
    printListOfTrainDepartures(trainsWithDestination);
  }

  /**
   * Searches for train departures with a specific track.
   */
  private void searchForTrainDeparturesWithTrack() {
    int track = InputValidator.validateIntegerInput("Please enter the track number:", 0, 99);
    ArrayList<TrainDeparture> trainsWithTrack = trainList.searchForTrainDeparturesWithTrack(track);
    printListOfTrainDepartures(trainsWithTrack);
  }

  /**
   * Sorts the train list by departure time.
   */
  private void sortRegisterByDepartureTime() {
    trainList.sortTrainListBasedOnDepartureTime();
    printListOfTrainDepartures(trainList.getTrainList());
  }

  /**
   * Sorts the train list by line.
   */
  private void sortRegisterByLine() {
    trainList.sortTrainListBasedOnLine();
    printListOfTrainDepartures(trainList.getTrainList());
  }

  /**
   * Sorts the train list by train number.
   */
  private void sortRegisterByTrainNumber() {
    trainList.sortTrainListBasedOnTrainNumber();
    printListOfTrainDepartures(trainList.getTrainList());
  }

  /**
   * Sorts the train list by destination.
   */
  private void sortRegisterByDestination() {
    trainList.sortTrainListBasedOnDestination();
    printListOfTrainDepartures(trainList.getTrainList());
  }

  /**
   * Sorts the train list by track.
   */
  private void sortRegisterByTrack() {
    trainList.sortTrainListBasedOnTrack();
    printListOfTrainDepartures(trainList.getTrainList());
  }

  /**
   * Updates the current time.
   * Removes train departures that have already departed from the train List.
   */
  private void updateCurrentTime() {
    int currentHour = InputValidator.validateIntegerInput("Please enter the current hour:", 0, 23);
    int currentMinute = InputValidator.validateIntegerInput(
        "Please enter the current minute:", 0, 59);
    if (LocalTime.of(currentHour, currentMinute).isBefore(currentTime)) {
      System.out.println("The updated time can't be earlier than the current time");
    } else {
      trainList.removeTrainDeparturesAlreadyDeparted(currentHour, currentMinute);
      currentTime = LocalTime.of(currentHour, currentMinute);
      System.out.println("The current time is now " + currentTime + ".");
    }
  }

  /**
   * Deletes a train departure from the train list.
   * Checks if the train departure exists.
   */
  private void deleteTrain() {
    TrainDeparture trainDeparture = findTrainDeparture();
    if (trainDeparture == null) {
      System.out.println("Train not found");
      return;
    }
    trainList.deleteTrainDeparture(trainDeparture.getTrainNumber());
    System.out.println("Train departure " + trainDeparture.getTrainNumber() + " has been deleted.");
  }

  /**
   * Exits the program.
   */
  private void exitProgram() {
    System.out.println("Thank you for using the Train Dispatch App!");
  }

  /**
   * Checks if the train number already exists.
   *
   * @param trainNumber a unique number representing a train departure within a 24-hour window
   * @return true if the train number already exists, false otherwise
   */
  private boolean checkDuplicateTrainNumber(int trainNumber) {
    TrainDeparture trainDeparture = trainList.searchForTrainDepartureWithTrainNumber(trainNumber);
    return trainDeparture != null;
  }

  /**
   * Checks if the train departs the next day.
   *
   * @param departureHour the hour of the day the train leaves the station
   * @param delay the delay in minutes
   * @return true if the train departs the next day, false otherwise
   */
  private boolean isNextDay(int departureHour, int delay) {
    return (departureHour * 60 + delay) / 60 > 23;
  }

  private boolean checkTrackDepartureTimeConflict(
      int track, int departureHour, int departureMinute) {
    boolean conflictFound = false;
    for (TrainDeparture trainDeparture : trainList.getTrainList()) {
      if (trainDeparture.getTrack() == track) {
        if (trainDeparture.getDepartureTime().equals(
            LocalTime.of(departureHour, departureMinute))) {
          conflictFound = true;
        }
      }
    }
    return conflictFound;
  }

  private TrainDeparture findTrainDeparture() {
    int trainNumber = InputValidator.validateIntegerInput("Please enter the train number:", 0, 999);
    return trainList.searchForTrainDepartureWithTrainNumber(trainNumber);
  }

  /**
   * Prints a list of train departures.
   * If the list is empty, a message is printed.
   *
   * @param trainDepartures the list of train departures to print
   */
  private void printListOfTrainDepartures(ArrayList<TrainDeparture> trainDepartures) {
    if (trainDepartures.isEmpty()) {
      System.out.println("No trains found");
    } else {
      for (TrainDeparture trainDeparture : trainDepartures) {
        System.out.println(trainDeparture);
      }
    }
  }

  /**
   * Prints the search menu.
   * The user can choose an option from the menu.
   * The user can choose to go back to the main menu.
   */
  private void searchRegister() {
    boolean run = true;
    while (run) {
      MenuPrinter.printSearchMenu();

      int choice = InputValidator.validateIntegerInput("Please enter an option below:", 0, 4);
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

  /**
   * Prints the sort menu.
   * The user can choose an option from the menu.
   * The user can choose to go back to the main menu.
   */
  private void sortRegister() {
    boolean run = true;
    while (run) {
      MenuPrinter.printSortMenu();

      int choice = InputValidator.validateIntegerInput("Please enter an option below:", 0, 5);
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