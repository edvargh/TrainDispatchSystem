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
  private TrainList trainList;
  private LocalTime currentTime;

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

    while (true) {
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
    Scanner sc = new Scanner(System.in);
    int choice;

    while (true) {
      try {
        choice = sc.nextInt();
        if (choice >= 1 && choice <= 8) {
          break;
        } else {
          System.out.println("Invalid input. Enter an integer between 1 and 8");
        }
      } catch (InputMismatchException e) {
        System.out.println("Invalid input. Enter an integer between 1 and 8");
        sc.next();
      }

    }


    switch (choice) {

      case 1:
        if (trainList.getTrainList().isEmpty()) {
          System.out.println("No trains found");
        } else {
          trainList.sortTrainListBasedOnDepartureTime();
          for (TrainDeparture trainDeparture : trainList.getTrainList()) {
            System.out.println(trainDeparture);
          }
        }
        break;

      case 2:

        String trackAssigned;
        while (true) {
          System.out.println("Has the train been assigned a track? (y/n)");
          trackAssigned = sc.next();
          if ("y".equals(trackAssigned) || "n".equals(trackAssigned)) {
            break;
          } else {
            System.out.println("Please enter y or n");
          }
        }

        String delayed;
        while (true) {
          System.out.println("Is the train currently delayed? (y/n)");
          delayed = sc.next();
          if ("y".equals(delayed) || "n".equals(delayed)) {
            break;
          } else {
            System.out.println("Please enter y or n");
          }
        }

        if (trackAssigned.equals("y") && delayed.equals("y")) {
          int departureHour;
          while (true) {
            System.out.println("Please enter the departure hour:");
            try {
              departureHour = sc.nextInt();
              if (departureHour >= 0 && departureHour <= 23) {
                break;
              } else {
                System.out.println("Invalid input. Enter an integer between 0 and 23");
              }
            } catch (InputMismatchException e) {
              System.out.println("Invalid input. Enter an integer between 0 and 23");
              sc.next();
            }
          }

          int departureMinute;
          while (true) {
            System.out.println("Please enter the departure minute:");
            try {
              departureMinute = sc.nextInt();
              if (departureMinute >= 0 && departureMinute <= 59) {
                break;
              } else {
                System.out.println("Invalid input. Enter an integer between 0 and 59");
              }
            } catch (InputMismatchException e) {
              System.out.println("Invalid input. Enter an integer between 0 and 59");
              sc.next();
            }
          }

          String line;
          System.out.println("Please enter the line");
          line = sc.next();

          int trainNumber;
          while (true) {
            System.out.println("Please enter the train number:");
            try {
              trainNumber = sc.nextInt();
              if (trainNumber >= 0 && trainNumber <= 999) {
                for (TrainDeparture trainDeparture : trainList.getTrainList()) {
                  if (trainDeparture.getTrainNumber() == trainNumber) {
                    System.out.println("Train already exists");
                    return;
                  }
                }
                break;
              } else {
                System.out.println("Invalid input. Enter an integer between 0 and 999");
              }
            } catch (InputMismatchException e) {
              System.out.println("Invalid input. Enter an integer between 0 and 999");
              sc.next();
            }
          }

          String destination;
          System.out.println("Please enter the destination:");
          destination = sc.next();

          int track;
          while (true) {
            System.out.println("Please enter the track number:");
            try {
              track = sc.nextInt();
              if (track >= 0 && track <= 99) {
                break;
              } else {
                System.out.println("Invalid input. Enter an integer between 0 and 99");
              }
            } catch (InputMismatchException e) {
              System.out.println("Invalid input. Enter an integer between 0 and 99");
              sc.next();
            }
          }

          int delay;
          while (true) {
            System.out.println("Please enter the delay in minutes:");
            try {
              delay = sc.nextInt();
              if (delay >= 0 && delay <= 1439) {
                break;
              } else {
                System.out.println("Invalid input. Enter an integer between 0 and 1439");
              }
            } catch (InputMismatchException e) {
              System.out.println("Invalid input. Enter an integer between 0 and 1439");
              sc.next();
            }
          }
          int delayHour = delay / 60;
          int delayMinute = delay % 60;

          trainList.addTrainDeparture(departureHour, departureMinute, line, trainNumber,
              destination, track, delayHour, delayMinute);
          System.out.println("Train " + trainNumber + " has been added to the train list.");
        }

        if (trackAssigned.equals("y") && delayed.equals("n")) {

          int departureHour;
          while (true) {
            System.out.println("Please enter the departure hour:");
            try {
              departureHour = sc.nextInt();
              if (departureHour >= 0 && departureHour <= 23) {
                break;
              } else {
                System.out.println("Invalid input. Enter an integer between 0 and 23");
              }
            } catch (InputMismatchException e) {
              System.out.println("Invalid input. Enter an integer between 0 and 23");
              sc.next();
            }
          }

          int departureMinute;
          while (true) {
            System.out.println("Please enter the departure minute:");
            try {
              departureMinute = sc.nextInt();
              if (departureMinute >= 0 && departureMinute <= 59) {
                break;
              } else {
                System.out.println("Invalid input. Enter an integer between 0 and 59");
              }
            } catch (InputMismatchException e) {
              System.out.println("Invalid input. Enter an integer between 0 and 59");
              sc.next();
            }
          }

          String line;
          System.out.println("Please enter the line");
          line = sc.next();

          int trainNumber;
          while (true) {
            System.out.println("Please enter the train number:");
            try {
              trainNumber = sc.nextInt();
              if (trainNumber >= 0 && trainNumber <= 999) {
                for (TrainDeparture trainDeparture : trainList.getTrainList()) {
                  if (trainDeparture.getTrainNumber() == trainNumber) {
                    System.out.println("Train already exists");
                    return;
                  }
                }
                break;
              } else {
                System.out.println("Invalid input. Enter an integer between 0 and 999");
              }
            } catch (InputMismatchException e) {
              System.out.println("Invalid input. Enter an integer between 0 and 999");
              sc.next();
            }
          }

          String destination;
          System.out.println("Please enter the destination:");
          destination = sc.next();

          int track;
          while (true) {
            System.out.println("Please enter the track number:");
            try {
              track = sc.nextInt();
              if (track >= 0 && track <= 99) {
                break;
              } else {
                System.out.println("Invalid input. Enter an integer between 0 and 99");
              }
            } catch (InputMismatchException e) {
              System.out.println("Invalid input. Enter an integer between 0 and 99");
              sc.next();
            }
          }

          trainList.addTrainDepartureWithoutDelay(departureHour, departureMinute, line,
              trainNumber, destination, track);
          System.out.println("Train " + trainNumber + " has been added to the train list.");
        }

        if (trackAssigned.equals("n") && delayed.equals("y")) {

          int departureHour;
          while (true) {
            System.out.println("Please enter the departure hour:");
            try {
              departureHour = sc.nextInt();
              if (departureHour >= 0 && departureHour <= 23) {
                break;
              } else {
                System.out.println("Invalid input. Enter an integer between 0 and 23");
              }
            } catch (InputMismatchException e) {
              System.out.println("Invalid input. Enter an integer between 0 and 23");
              sc.next();
            }
          }

          int departureMinute;
          while (true) {
            System.out.println("Please enter the departure minute:");
            try {
              departureMinute = sc.nextInt();
              if (departureMinute >= 0 && departureMinute <= 59) {
                break;
              } else {
                System.out.println("Invalid input. Enter an integer between 0 and 59");
              }
            } catch (InputMismatchException e) {
              System.out.println("Invalid input. Enter an integer between 0 and 59");
              sc.next();
            }
          }

          String line;
          System.out.println("Please enter the line");
          line = sc.next();

          int trainNumber;
          while (true) {
            System.out.println("Please enter the train number:");
            try {
              trainNumber = sc.nextInt();
              if (trainNumber >= 0 && trainNumber <= 999) {
                for (TrainDeparture trainDeparture : trainList.getTrainList()) {
                  if (trainDeparture.getTrainNumber() == trainNumber) {
                    System.out.println("Train already exists");
                    return;
                  }
                }
                break;
              } else {
                System.out.println("Invalid input. Enter an integer between 0 and 999");
              }
            } catch (InputMismatchException e) {
              System.out.println("Invalid input. Enter an integer between 0 and 999");
              sc.next();
            }
          }

          String destination;
          System.out.println("Please enter the destination:");
          destination = sc.next();

          int delay;
          while (true) {
            System.out.println("Please enter the delay in minutes:");
            try {
              delay = sc.nextInt();
              if (delay >= 0 && delay <= 1439) {
                break;
              } else {
                System.out.println("Invalid input. Enter an integer between 0 and 1439");
              }
            } catch (InputMismatchException e) {
              System.out.println("Invalid input. Enter an integer between 0 and 1439");
              sc.next();
            }
          }
          int delayHour = delay / 60;
          int delayMinute = delay % 60;

          trainList.addTrainDepartureWithoutTrack(departureHour, departureMinute, line, trainNumber,
              destination, delayHour, delayMinute);
          System.out.println("Train " + trainNumber + " has been added to the train list.");
        }

        if (trackAssigned.equals("n") && delayed.equals("n")) {

          int departureHour;
          while (true) {
            System.out.println("Please enter the departure hour:");
            try {
              departureHour = sc.nextInt();
              if (departureHour >= 0 && departureHour <= 23) {
                break;
              } else {
                System.out.println("Invalid input. Enter an integer between 0 and 23");
              }
            } catch (InputMismatchException e) {
              System.out.println("Invalid input. Enter an integer between 0 and 23");
              sc.next();
            }
          }

          int departureMinute;
          while (true) {
            System.out.println("Please enter the departure minute:");
            try {
              departureMinute = sc.nextInt();
              if (departureMinute >= 0 && departureMinute <= 59) {
                break;
              } else {
                System.out.println("Invalid input. Enter an integer between 0 and 59");
              }
            } catch (InputMismatchException e) {
              System.out.println("Invalid input. Enter an integer between 0 and 59");
              sc.next();
            }
          }

          String line;
          System.out.println("Please enter the line");
          line = sc.next();

          int trainNumber;
          while (true) {
            System.out.println("Please enter the train number:");
            try {
              trainNumber = sc.nextInt();
              if (trainNumber >= 0 && trainNumber <= 999) {
                for (TrainDeparture trainDeparture : trainList.getTrainList()) {
                  if (trainDeparture.getTrainNumber() == trainNumber) {
                    System.out.println("Train already exists");
                    return;
                  }
                }
                break;
              } else {
                System.out.println("Invalid input. Enter an integer between 0 and 999");
              }
            } catch (InputMismatchException e) {
              System.out.println("Invalid input. Enter an integer between 0 and 999");
              sc.next();
            }
          }

          String destination;
          System.out.println("Please enter the destination:");
          destination = sc.next();
          trainList.addTrainDepartureWithoutDelayAndTrack(departureHour, departureMinute, line,
              trainNumber, destination);
          System.out.println("Train " + trainNumber + " has been added to the train list.");
        }
        break;

      case 3:

        int trainNumber;
        while (true) {
          System.out.println("Please enter the train number:");
          try {
            trainNumber = sc.nextInt();
            if (trainNumber >= 0 && trainNumber <= 999) {
              break;
            } else {
              System.out.println("Invalid input. Enter an integer between 0 and 999");
            }
          } catch (InputMismatchException e) {
            System.out.println("Invalid input. Enter an integer between 0 and 999");
            sc.next();
          }
        }
        boolean trainFound = false;
        for (TrainDeparture traindeparture : trainList.getTrainList()) {
          if (traindeparture.getTrainNumber() == trainNumber) {
            int track;
            while (true) {
              System.out.println("Please enter the track number:");
              try {
                track = sc.nextInt();
                if (track >= 0 && track <= 99) {
                  traindeparture.setTrack(track);
                  System.out.println("Track " + track + " has been assigned to train "
                      + trainNumber + ".");
                  trainFound = true;
                  break;
                } else {
                  System.out.println("Invalid input. Enter an integer between 0 and 99");
                }
              } catch (InputMismatchException e) {
                System.out.println("Invalid input. Enter an integer between 0 and 99");
                sc.next();
              }
            }
            break;
          }
        }
        if (!trainFound) {
          System.out.println("Train not found");
        }
        break;

      case 4:

        int trainNumber2;
        while (true) {
          System.out.println("Please enter the train number:");
          try {
            trainNumber2 = sc.nextInt();
            if (trainNumber2 >= 0 && trainNumber2 <= 999) {
              break;
            } else {
              System.out.println("Invalid input. Enter an integer between 0 and 999");
            }
          } catch (InputMismatchException e) {
            System.out.println("Invalid input. Enter an integer between 0 and 999");
            sc.next();
          }
        }
        boolean trainFound2 = false;
        for (TrainDeparture traindeparture : trainList.getTrainList()) {
          if (traindeparture.getTrainNumber() == trainNumber2) {
            int delay;
            while (true) {
              System.out.println("Please enter the delay in minutes:");
              try {
                delay = sc.nextInt();
                if (delay >= 0 && delay <= 1439) {
                  traindeparture.setDelay(delay / 60, delay % 60);
                  System.out.println("Delay is set to " + LocalTime.of(delay / 60, delay % 60)
                      + " on train " + trainNumber2 + ".");
                  trainFound2 = true;
                  break;
                } else {
                  System.out.println("Invalid input. Enter an integer between 0 and 1439");
                }
              } catch (InputMismatchException e) {
                System.out.println("Invalid input. Enter an integer between 0 and 1439");
                sc.next();
              }
            }
            break;
          }
        }
        if (!trainFound2) {
          System.out.println("Train not found");
        }
        break;

      case 5:
        int trainNumber3;
        while (true) {
          System.out.println("Please enter the train number:");
          try {
            trainNumber3 = sc.nextInt();
            if (trainNumber3 >= 0 && trainNumber3 <= 999) {
              break;
            } else {
              System.out.println("Invalid input. Enter an integer between 0 and 999");
            }
          } catch (InputMismatchException e) {
            System.out.println("Invalid input. Enter an integer between 0 and 999");
            sc.next();
          }
        }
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

      case 6:
        System.out.println("Please enter the destination:");
        String destination = sc.next();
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

      case 7:
        int currentHour;
        while (true) {
          System.out.println("Please enter the current hour:");
          try {
            currentHour = sc.nextInt();
            if (currentHour >= 0 && currentHour <= 23) {
              break;
            } else {
              System.out.println("Invalid input. Enter an integer between 0 and 23");
            }
          } catch (InputMismatchException e) {
            System.out.println("Invalid input. Enter an integer between 0 and 23");
            sc.next();
          }
        }

        int currentMinute;
        while (true) {
          System.out.println("Please enter the current minute:");
          try {
            currentMinute = sc.nextInt();
            if (currentMinute >= 0 && currentMinute <= 59) {
              break;
            } else {
              System.out.println("Invalid input. Enter an integer between 0 and 59");
            }
          } catch (InputMismatchException e) {
            System.out.println("Invalid input. Enter an integer between 0 and 59");
            sc.next();
          }
        }
        LocalTime enteredTime = LocalTime.of(currentHour, currentMinute);
        if (enteredTime.isBefore(currentTime)) {
          System.out.println("The selected time can't be earlier than the current time");
        } else {
          trainList.removeTrainsAlreadyDeparted(currentHour, currentMinute);
          currentTime = LocalTime.of(currentHour, currentMinute);
          System.out.println("The current time is now " + currentTime + ".");
        }
        break;


      case 8:
        System.out.println("Thank you for using the Train Dispatch App!");
        System.exit(0);
        break;

      default:
        System.out.println("Invalid input. Enter an integer between 1 and 8");
        break;
    }
  }
}