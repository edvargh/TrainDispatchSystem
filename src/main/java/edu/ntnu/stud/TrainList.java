package edu.ntnu.stud;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * This class represents a list of train departures.
 * The list is implemented as an ArrayList.
 * The class provides methods for adding train departures to the list,
 * finding train departures in the list, and printing the list.
 * The class also provides methods for removing train departures that
 * have already departed, and sorting the list based on departure time.
 * The class also provides a method for printing an ArrayList of
 * TrainDeparture objects.
 *
 * @author Edvard Harbo
 * @version 0.2
 * @since 0.2
 */
public class TrainList {
  private ArrayList<TrainDeparture> trainList;

  public TrainList() {
    trainList = new ArrayList<TrainDeparture>();
  }

  public ArrayList<TrainDeparture> getTrainList() {
    return trainList;
  }

  /**
   * Adds a train departure to the list.
   *
   * @param departureHour the hour of the day the train leaves the station
   * @param departureMinute the minute of the hour the train leaves the station
   * @param line the line is the route the train follows
   * @param trainNumber a unique number representing a train departure within a 24-hour window
   * @param destination the ending station
   * @param track the specific track within the station the train departs from
   * @param delayHour the number of hours the train is delayed
   * @param delayMinute the number of minutes the train is delayed
   * @throws IllegalArgumentException if departureHour is not between 0 and 23,
   *     or departureMinute is not between 0 and 59
   * @throws IllegalArgumentException if line is null or blank
   * @throws IllegalArgumentException if trainNumber is not between 0 and 999
   * @throws IllegalArgumentException if destination is null or blank
   * @throws IllegalArgumentException if track is not between 1 and 99
   * @throws IllegalArgumentException if delayHour is not between 0 and 23,
   *     or delayMinute is not between 0 and 59
   */
  public void addTrainDeparture(int departureHour, int departureMinute, String line, int trainNumber, String destination, int track, int delayHour, int delayMinute) {
    for (TrainDeparture train : trainList) {
      if (train.getTrainNumber() == trainNumber) {
        throw new IllegalArgumentException("Train number already exists");
      }
    }
    if (departureHour < 0 || departureHour > 23 || departureMinute < 0 || departureMinute > 59) {
      throw new IllegalArgumentException("Departure hour must be an integer between 0 and 23, and departure minute must be an integer between 0 and 59");
    }
    if (line == null || line.isBlank()) {
      throw new IllegalArgumentException("Line can't be zero or blank");
    }
    if (trainNumber < 0 || trainNumber > 999) {
      throw new IllegalArgumentException("Train number must be an integer between 0 and 999");
    }
    if (destination == null || destination.isBlank()) {
      throw new IllegalArgumentException("Destination can't be zero or blank");
    }
    if (track < 1 || track > 99) {
      throw new IllegalArgumentException("Track must be an integer between 1 and 99");
    }
    if (delayHour < 0 || delayHour > 23 || delayMinute < 0 || delayMinute > 59) {
      throw new IllegalArgumentException("Delay hour must be an integer between 0 and 23, and delay minute must be an integer between 0 and 59");
    }
    TrainDeparture train = new TrainDeparture(departureHour, departureMinute, line, trainNumber, destination, track, delayHour, delayMinute);
    trainList.add(train);
  }

  /**
   * Adds a train departure without delay to the list.
   *
   * @param departureHour the hour of the day the train leaves the station
   * @param departureMinute the minute of the hour the train leaves the station
   * @param line the line is the route the train follows
   * @param trainNumber a unique number representing a train departure within a 24-hour window
   * @param destination the ending station
   * @param track the specific track within the station the train departs from
   * @throws IllegalArgumentException if departureHour is not between 0 and 23,
   *     or departureMinute is not between 0 and 59
   * @throws IllegalArgumentException if line is null or blank
   * @throws IllegalArgumentException if trainNumber is not between 0 and 999
   * @throws IllegalArgumentException if destination is null or blank
   * @throws IllegalArgumentException if track is not between 1 and 99
   */
  public void addTrainDepartureWithoutDelay(int departureHour, int departureMinute, String line, int trainNumber, String destination, int track) {
    for (TrainDeparture train : trainList) {
      if (train.getTrainNumber() == trainNumber) {
        throw new IllegalArgumentException("Train number already exists");
      }
    }
    if (departureHour < 0 || departureHour > 23 || departureMinute < 0 || departureMinute > 59) {
      throw new IllegalArgumentException("Departure hour must be an integer between 0 and 23, and departure minute must be an integer between 0 and 59");
    }
    if (line == null || line.isBlank()) {
      throw new IllegalArgumentException("Line can't be zero or blank");
    }
    if (trainNumber < 0 || trainNumber > 999) {
      throw new IllegalArgumentException("Train number must be an integer between 0 and 999");
    }
    if (destination == null || destination.isBlank()) {
      throw new IllegalArgumentException("Destination can't be zero or blank");
    }
    if (track < 1 || track > 99) {
      throw new IllegalArgumentException("Track must be an integer between 1 and 99");
    }
    TrainDeparture train = new TrainDeparture(departureHour, departureMinute, line, trainNumber, destination, track);
    trainList.add(train);
  }

  /**
   * Adds a train departure without track to the list.
   *
   * @param departureHour the hour of the day the train leaves the station
   * @param departureMinute the minute of the hour the train leaves the station
   * @param line the line is the route the train follows
   * @param trainNumber a unique number representing a train departure within a 24-hour window
   * @param destination the ending station
   * @param delayHour the number of hours the train is delayed
   * @param delayMinute the number of minutes the train is delayed
   * @throws IllegalArgumentException if departureHour is not between 0 and 23,
   *     or departureMinute is not between 0 and 59
   * @throws IllegalArgumentException if line is null or blank
   * @throws IllegalArgumentException if trainNumber is not between 0 and 999
   * @throws IllegalArgumentException if destination is null or blank
   * @throws IllegalArgumentException if delayHour is not between 0 and 23,
   *     or delayMinute is not between 0 and 59
   */
  public void addTrainDepartureWithoutTrack(int departureHour, int departureMinute, String line, int trainNumber, String destination, int delayHour, int delayMinute) {
    for (TrainDeparture train : trainList) {
      if (train.getTrainNumber() == trainNumber) {
        throw new IllegalArgumentException("Train number already exists");
      }
    }
    if (departureHour < 0 || departureHour > 23 || departureMinute < 0 || departureMinute > 59) {
      throw new IllegalArgumentException("Departure hour must be an integer between 0 and 23, and departure minute must be an integer between 0 and 59");
    }
    if (line == null || line.isBlank()) {
      throw new IllegalArgumentException("Line can't be zero or blank");
    }
    if (trainNumber < 0 || trainNumber > 999) {
      throw new IllegalArgumentException("Train number must be an integer between 0 and 999");
    }
    if (destination == null || destination.isBlank()) {
      throw new IllegalArgumentException("Destination can't be zero or blank");
    }
    if (delayHour < 0 || delayHour > 23 || delayMinute < 0 || delayMinute > 59) {
      throw new IllegalArgumentException("Delay hour must be an integer between 0 and 23, and delay minute must be an integer between 0 and 59");
    }
    TrainDeparture train = new TrainDeparture(departureHour, departureMinute, line, trainNumber, destination, delayHour, delayMinute);
    trainList.add(train);
  }

  /**
   * Adds a train departure without delay and track to the list.
   *
   * @param departureHour the hour of the day the train leaves the station
   * @param departureMinute the minute of the hour the train leaves the station
   * @param line the line is the route the train follows
   * @param trainNumber a unique number representing a train departure within a 24-hour window
   * @param destination the ending station
   * @throws IllegalArgumentException if departureHour is not between 0 and 23,
   *     or departureMinute is not between 0 and 59
   * @throws IllegalArgumentException if line is null or blank
   * @throws IllegalArgumentException if trainNumber is not between 0 and 999
   * @throws IllegalArgumentException if destination is null or blank
   */
  public void addTrainDepartureWithoutDelayAndTrack(int departureHour, int departureMinute, String line, int trainNumber, String destination) {
    for (TrainDeparture train : trainList) {
      if (train.getTrainNumber() == trainNumber) {
        throw new IllegalArgumentException("Train number already exists");
      }
    }
    if (departureHour < 0 || departureHour > 23 || departureMinute < 0 || departureMinute > 59) {
      throw new IllegalArgumentException("Departure hour must be an integer between 0 and 23, and departure minute must be an integer between 0 and 59");
    }
    if (line == null || line.isBlank()) {
      throw new IllegalArgumentException("Line can't be zero or blank");
    }
    if (trainNumber < 0 || trainNumber > 999) {
      throw new IllegalArgumentException("Train number must be an integer between 0 and 999");
    }
    if (destination == null || destination.isBlank()) {
      throw new IllegalArgumentException("Destination can't be zero or blank");
    }
    TrainDeparture train = new TrainDeparture(departureHour, departureMinute, line, trainNumber, destination);
    trainList.add(train);
  }

  /**
   * Finds a train departure in the list based on train number.
   *
   * @param trainNumber a unique number representing a train departure within a 24-hour window
   * @return the train departure object with the given train number, or null if no such train exists
   */
  public TrainDeparture findTrainWithTrainNumber(int trainNumber) {
    if (trainNumber < 0 || trainNumber > 999) {
      throw new IllegalArgumentException("Train number must be an integer between 0 and 999");
    }
    for (TrainDeparture train : trainList) {
      if (train.getTrainNumber() == trainNumber) {
        return train;
      }
    }
    return null;
  }

  /**
   * Finds all train departures in the list with the given destination.
   *
   * @param destination the ending station
   * @return an ArrayList of train departure objects with the given destination
   */
  public ArrayList<TrainDeparture> findTrainsWithDestination(String destination) {
    if (destination == null || destination.isBlank()) {
      throw new IllegalArgumentException("Destination can't be zero or blank");
    }
    ArrayList<TrainDeparture> trainsWithDestination = new ArrayList<TrainDeparture>();
    for (TrainDeparture train : trainList) {
      if (train.getDestination().equals(destination)) {
        trainsWithDestination.add(train);
      }
    }
    return trainsWithDestination;
  }

  /**
   * Removes all train departures from the list that have already departed.
   *
   * @param currentHour the current hour of the day
   * @param currentMinute the current minute of the hour
   */
  public void removeTrainsAlreadyDeparted(int currentHour, int currentMinute) {
    if (currentHour < 0 || currentHour > 23 || currentMinute < 0 || currentMinute > 59) {
      throw new IllegalArgumentException("Current hour must be an integer between 0 and 23, and current minute must be an integer between 0 and 59");
    }
    ArrayList<TrainDeparture> trainsToRemove = new ArrayList<TrainDeparture>();
    for (TrainDeparture train : trainList) {
      if (train.getDepartureTimePlusDelay().isBefore(LocalTime.of(currentHour, currentMinute))) {
        trainsToRemove.add(train);
      }
    }
    trainList.removeAll(trainsToRemove);
  }

  /**
   * Sorts the list based on departure time in rising order.
   *
   * @return the sorted list
   */
  public ArrayList<TrainDeparture> sortTrainListBasedOnDepartureTime() {
    Collections.sort(trainList, new Comparator<TrainDeparture>() {
      @Override
      public int compare(TrainDeparture o1, TrainDeparture o2) {
        return o1.getDepartureTime().compareTo(o2.getDepartureTime());
      }
    });
    return trainList;
  }

  /**
   * Prints the list.
   */
  public void printTrainList() {
    for (TrainDeparture train : trainList) {
      System.out.println(train);
    }
  }

  /**
   * Prints an ArrayList of TrainDeparture objects.
   *
   * @param listOfTrains the ArrayList of TrainDeparture objects to print
   */
  public static void printArrayListOfTrainDepartureObjects(ArrayList<TrainDeparture> listOfTrains) {
    for (TrainDeparture train : listOfTrains) {
      System.out.println(train);
    }
  }
}