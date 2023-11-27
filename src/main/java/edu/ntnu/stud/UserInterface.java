package edu.ntnu.stud;

import java.time.LocalTime;
import java.util.ArrayList;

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



  private TrainList trainList;
  private LocalTime currentTime;
  private boolean run = true;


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
    trainList.addTrainDepartureWithoutDelay(12, 5, "G4", 101, "Trondheim", 2);
    trainList.addTrainDepartureWithoutTrack(14, 0, "L2", 103, "Ål", 0, 15);
    trainList.addTrainDeparture(15, 0, "F4", 104, "Bergen", 1, 0, 15);
    trainList.addTrainDepartureWithoutDelayAndTrack(16, 0, "L2", 105, "Ål");
    trainList.addTrainDepartureWithoutDelay(17, 0, "G4", 106, "Trondheim", 3);
    trainList.addTrainDepartureWithoutTrack(18, 0, "G4", 107, "Bodø", 0, 15);
    trainList.addTrainDeparture(19, 0, "G4", 108, "Bodø", 1, 0, 15);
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
    Menu.printMainMenu();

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
        exitProgram();
        break;

      default:
    }
  }

  private void printTrainListSortedByDepartureTime() {
    trainList.sortTrainListBasedOnDepartureTime();
    printListOfTrainDepartures(trainList.getTrainList());
  }

  private void addTrainDeparture() {

    int trainNumber = InputValidator.validateIntegerInput("Please enter the train number:", 0, 999);

    if (checkDuplicateTrainNumber(trainNumber)) {
      String tryAgain = InputValidator.promptYesOrNo("Train number already exists. "
          + "Do you want to try again with a new train number? (y/n)");
      if (tryAgain.equalsIgnoreCase("y")) {
        addTrainDeparture();
      }
      return;
    }
    int departureHour = InputValidator.validateIntegerInput(
        "Please enter the departure hour:", 0, 23);
    int departureMinute = InputValidator.validateIntegerInput(
        "Please enter the departure minute:", 0, 59);
    String line = InputValidator.validateStringInput("Please enter the line");


    String destination = InputValidator.validateStringInput("Please enter the destination");
    String trackAssigned = InputValidator.promptYesOrNo(
        "Has the train been assigned a track? (y/n)");

    if (trackAssigned.equalsIgnoreCase("y")) {
      int track = InputValidator.validateIntegerInput("Please enter the track number:", 0, 99);

      String delayed = InputValidator.promptYesOrNo("Is the train currently delayed? (y/n)");

      if (delayed.equalsIgnoreCase("y")) {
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
      String delayed = InputValidator.promptYesOrNo("Is the train currently delayed? (y/n)");

      if (delayed.equalsIgnoreCase("y")) {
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
        trainList.addTrainDepartureWithoutDelayAndTrack(departureHour, departureMinute, line,
            trainNumber, destination);
      }
    }
    System.out.println("Train " + trainNumber + " has been added to the train list.");
  }

  private void assignTrackToTrainDeparture() {
    int trainNumber = InputValidator.validateIntegerInput("Please enter the train number:", 0, 999);
    boolean trainFound = false;
    for (TrainDeparture traindeparture : trainList.getTrainList()) {
      if (traindeparture.getTrainNumber() == trainNumber) {
        int track = InputValidator.validateIntegerInput("Please enter the track number:", 0, 99);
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
    int trainNumber = InputValidator.validateIntegerInput("Please enter the train number:", 0, 999);
    boolean trainFound = false;
    for (TrainDeparture traindeparture : trainList.getTrainList()) {
      if (traindeparture.getTrainNumber() == trainNumber) {
        int delay = InputValidator.validateIntegerInput(
            "Please enter the delay in minutes:", 0, 1439);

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
    String line = InputValidator.validateStringInput("Please enter the line:");
    ArrayList<TrainDeparture> trainsWithLine = trainList.searchForTrainDeparturesWithLine(line);
    printListOfTrainDepartures(trainsWithLine);
  }

  private void searchForTrainDepartureWithTrainNumber() {
    int trainNumber = InputValidator.validateIntegerInput("Please enter the train number:", 0, 999);
    TrainDeparture traindeparture = trainList.searchForTrainDepartureWithTrainNumber(trainNumber);
    if (traindeparture == null) {
      System.out.println("Train not found");
    } else {
      System.out.println(traindeparture);
    }
  }

  private void searchForTrainDeparturesWithDestination() {
    String destination = InputValidator.validateStringInput("Please enter the destination:");
    ArrayList<TrainDeparture> trainsWithDestination =
        trainList.searchForTrainDeparturesWithDestination(destination);
    printListOfTrainDepartures(trainsWithDestination);
  }

  private void searchForTrainDeparturesWithTrack() {
    int track = InputValidator.validateIntegerInput("Please enter the track number:", 0, 99);
    ArrayList<TrainDeparture> trainsWithTrack = trainList.searchForTrainDeparturesWithTrack(track);
    printListOfTrainDepartures(trainsWithTrack);
  }

  private void sortRegisterByDepartureTime() {
    trainList.sortTrainListBasedOnDepartureTime();
    printListOfTrainDepartures(trainList.getTrainList());
  }

  private void sortRegisterByLine() {
    trainList.sortTrainListBasedOnLine();
    printListOfTrainDepartures(trainList.getTrainList());
  }

  private void sortRegisterByTrainNumber() {
    trainList.sortTrainListBasedOnTrainNumber();
    printListOfTrainDepartures(trainList.getTrainList());
  }

  private void sortRegisterByDestination() {
    trainList.sortTrainListBasedOnDestination();
    printListOfTrainDepartures(trainList.getTrainList());
  }

  private void sortRegisterByTrack() {
    trainList.sortTrainListBasedOnTrack();
    printListOfTrainDepartures(trainList.getTrainList());
  }

  private void updateCurrentTime() {
    int currentHour = InputValidator.validateIntegerInput("Please enter the current hour:", 0, 23);
    int currentMinute = InputValidator.validateIntegerInput(
        "Please enter the current minute:", 0, 59);
    if (LocalTime.of(currentHour, currentMinute).isBefore(currentTime)) {
      System.out.println("The selected time can't be earlier than the current time");
    } else {
      trainList.removeTrainDeparturesAlreadyDeparted(currentHour, currentMinute);
      currentTime = LocalTime.of(currentHour, currentMinute);
      System.out.println("The current time is now " + currentTime + ".");
    }
  }

  private void deleteTrain() {
    int trainNumber = InputValidator.validateIntegerInput("Please enter the train number:", 0, 999);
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

  private boolean checkDuplicateTrainNumber(int trainNumber) {
    for (TrainDeparture traindeparture : trainList.getTrainList()) {
      if (traindeparture.getTrainNumber() == trainNumber) {
        return true;
      }
    }
    return false;
  }

  private boolean isNextDay(int departureHour, int delay) {
    int newHour = (departureHour * 60 + delay) / 60;
    return newHour > 23;
  }

  private void printListOfTrainDepartures(ArrayList<TrainDeparture> trainDepartures) {
    if (trainDepartures.isEmpty()) {
      System.out.println("No trains found");
    } else {
      for (TrainDeparture trainDeparture : trainDepartures) {
        System.out.println(trainDeparture);
      }
    }

  }

  private void searchRegister() {
    boolean run = true;
    while (run) {
      Menu.printSearchMenu();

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

  private void sortRegister() {
    boolean run = true;
    while (run) {
      Menu.printSortMenu();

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