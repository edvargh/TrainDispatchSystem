package edu.ntnu.stud;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;


/**
 * This class represents a list of train departures.
 * The list is implemented as an ArrayList.
 * The class provides methods for adding train departures to the list,
 * finding train departures in the list, and printing the list.
 * The class also provides methods for removing train departures that
 * have already departed, and sorting the list based on departure time.
 *
 * @author Edvard Harbo
 *
 * @version 0.2
 * @since 0.2
 */
public class TrainList {
  private final ArrayList<TrainDeparture> trainList;

  public TrainList() {
    trainList = new ArrayList<>();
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
   */
  public void addTrainDeparture(int departureHour, int departureMinute, String line,
                                int trainNumber, String destination, int track,
                                int delayHour, int delayMinute) {

    checkDuplicateTrainNumber(trainNumber);
    validateTime(departureHour, departureMinute);
    validateStringNotEmptyOrNull(line);
    validateTrainNumber(trainNumber);
    validateStringNotEmptyOrNull(destination);
    validateTrack(track);
    validateTime(delayHour, delayMinute);

    TrainDeparture train = new TrainDeparture(departureHour, departureMinute, line,
        trainNumber, destination, track, delayHour, delayMinute);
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
   */
  public void addTrainDepartureWithoutDelay(int departureHour, int departureMinute, String line,
                                            int trainNumber, String destination, int track) {

    checkDuplicateTrainNumber(trainNumber);
    validateTime(departureHour, departureMinute);
    validateStringNotEmptyOrNull(line);
    validateTrainNumber(trainNumber);
    validateStringNotEmptyOrNull(destination);
    validateTrack(track);

    TrainDeparture train = new TrainDeparture(departureHour, departureMinute, line,
        trainNumber, destination, track);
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
   */
  public void addTrainDepartureWithoutTrack(int departureHour, int departureMinute, String line,
                                            int trainNumber, String destination, int delayHour,
                                            int delayMinute) {

    checkDuplicateTrainNumber(trainNumber);
    validateTime(departureHour, departureMinute);
    validateStringNotEmptyOrNull(line);
    validateTrainNumber(trainNumber);
    validateStringNotEmptyOrNull(destination);
    validateTime(delayHour, delayMinute);

    TrainDeparture train = new TrainDeparture(departureHour, departureMinute, line,
        trainNumber, destination, delayHour, delayMinute);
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
   */
  public void addTrainDepartureWithoutDelayAndTrack(int departureHour, int departureMinute,
                                                    String line, int trainNumber,
                                                    String destination) {

    checkDuplicateTrainNumber(trainNumber);
    validateTime(departureHour, departureMinute);
    validateStringNotEmptyOrNull(line);
    validateTrainNumber(trainNumber);
    validateStringNotEmptyOrNull(destination);

    TrainDeparture train = new TrainDeparture(departureHour, departureMinute, line,
        trainNumber, destination);
    trainList.add(train);
  }

  /**
   * Finds all train departures in the list with the given line.
   *
   * @param line the line is the route the train follows
   * @return an ArrayList of train departure objects with the given line
   */
  public ArrayList<TrainDeparture> searchForTrainDeparturesWithLine(String line) {
    validateStringNotEmptyOrNull(line);
    ArrayList<TrainDeparture> trainsWithLine = new ArrayList<>();
    for (TrainDeparture train : trainList) {
      if (train.getLine().equals(line)) {
        trainsWithLine.add(train);
      }
    }
    return trainsWithLine;
  }

  /**
   * Finds a train departure in the list based on train number.
   *
   * @param trainNumber a unique number representing a train departure within a 24-hour window
   * @return the train departure object with the given train number, or null if no such train exists
   */
  public TrainDeparture searchForTrainDepartureWithTrainNumber(int trainNumber) {
    validateTrainNumber(trainNumber);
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
  public ArrayList<TrainDeparture> searchForTrainDeparturesWithDestination(String destination) {
    validateStringNotEmptyOrNull(destination);
    ArrayList<TrainDeparture> trainsWithDestination = new ArrayList<>();
    for (TrainDeparture train : trainList) {
      if (train.getDestination().equals(destination)) {
        trainsWithDestination.add(train);
      }
    }
    return trainsWithDestination;
  }

  /**
   * Finds all train departures in the list with the given track.
   *
   * @param track the specific track within the station the train departs from
   * @return an ArrayList of train departure objects with the given track
   */
  public ArrayList<TrainDeparture> searchForTrainDeparturesWithTrack(int track) {
    validateTrack(track);
    ArrayList<TrainDeparture> trainsWithTrack = new ArrayList<>();
    for (TrainDeparture train : trainList) {
      if (train.getTrack() == track) {
        trainsWithTrack.add(train);
      }
    }
    return trainsWithTrack;
  }

  /**
   * Removes all train departures from the list that have already departed.
   *
   * @param currentHour the current hour of the day
   * @param currentMinute the current minute of the hour
   */
  public void removeTrainDeparturesAlreadyDeparted(int currentHour, int currentMinute) {
    validateTime(currentHour, currentMinute);
    ArrayList<TrainDeparture> trainsToRemove = new ArrayList<>();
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
    trainList.sort(Comparator.comparing(TrainDeparture::getDepartureTime));
    return trainList;
  }

  /**
   * Sorts the list based on line.
   *
   * @return the sorted list
   */
  public ArrayList<TrainDeparture> sortTrainListBasedOnLine() {
    trainList.sort(Comparator.comparing(TrainDeparture::getLine));
    return trainList;
  }

  /**
   * Sorts the list based on train number.
   *
   * @return the sorted list
   */
  public ArrayList<TrainDeparture> sortTrainListBasedOnTrainNumber() {
    trainList.sort(Comparator.comparing(TrainDeparture::getTrainNumber));
    return trainList;
  }

  /**
   * Sorts the list based on destination.
   *
   * @return the sorted list
   */
  public ArrayList<TrainDeparture> sortTrainListBasedOnDestination() {
    trainList.sort(Comparator.comparing(TrainDeparture::getDestination));
    return trainList;
  }

  /**
   * Sorts the list based on track.
   *
   * @return the sorted list
   */
  public ArrayList<TrainDeparture> sortTrainListBasedOnTrack() {
    trainList.sort(Comparator.comparing(TrainDeparture::getTrack));
    return trainList;
  }

  /**
   * Deletes a train departure from the list.
   *
   * @param trainNumber a unique number representing a train departure within a 24-hour window
   */
  public void deleteTrainDeparture(int trainNumber) {
    validateTrainNumber(trainNumber);
    for (TrainDeparture train : trainList) {
      if (train.getTrainNumber() == trainNumber) {
        trainList.remove(train);
        break;
      }
    }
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
   * This method validates the train number.
   * The train number must be an integer between 0 and 999.
   *
   * @param trainNumber the train number provided by the user
   */
  private void validateTrainNumber(int trainNumber) {
    if (trainNumber < 0 || trainNumber > 999) {
      throw new IllegalArgumentException("Train number must be an integer between 0 and 999");
    }
  }

  /**
   * This method validates the track.
   * The track must be an integer between 1 and 99.
   *
   * @param track the track provided by the user
   */
  private void validateTrack(int track) {
    if (track < 1 || track > 99) {
      throw new IllegalArgumentException("Track must be an integer between 1 and 99");
    }
  }

  /**
   * This method validates the time.
   * The time must be an integer between 0 and 23 for hours,
   * and an integer between 0 and 59 for minutes.
   *
   * @param hour the hour provided by the user
   * @param minute the minute provided by the user
   */
  private void validateTime(int hour, int minute) {
    if (hour < 0 || hour > 23 || minute < 0 || minute > 59) {
      throw new IllegalArgumentException("Hour must be an integer between 0 and 23,"
          + " and minute must be an integer between 0 and 59");
    }
  }

  /**
   * This method validates the string.
   * The string must be a string object that is not null or blank.
   *
   * @param string the string provided by the user
   */
  private void validateStringNotEmptyOrNull(String string) {
    if (string == null || string.isBlank()) {
      throw new IllegalArgumentException("String can't be zero or blank");
    }
  }

  /**
   * This method checks if the train number already exists in the list.
   * The train number must be unique within a 24-hour window.
   *
   * @param trainNumber the train number provided by the user
   */
  private void checkDuplicateTrainNumber(int trainNumber) {
    for (TrainDeparture train : trainList) {
      if (train.getTrainNumber() == trainNumber) {
        throw new IllegalArgumentException("Train number already exists");
      }
    }
  }
}