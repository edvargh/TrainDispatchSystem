package edu.ntnu.stud;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Optional;


/**
 * This class represents a list of train departures.
 * It is responsible for storing train departures in a list.
 * The list is implemented as an ArrayList.
 * The class provides methods for adding train departures to the list,
 * searching for train departures in the list, sorting the list, and printing the list.
 * The class also provides methods for removing train departures that
 * have already departed, and deleting a train departure from the list.
 *
 * @author Edvard Harbo
 *
 * @version 1.0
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
    checkTrackDepartureTimeConflict(track, departureHour, departureMinute);
    validateTime(departureHour, departureMinute);
    validateStringNotEmptyOrNull(line);
    validateTrainNumber(trainNumber);
    validateStringNotEmptyOrNull(destination);
    validateTrack(track);
    validateTime(delayHour, delayMinute);

    TrainDeparture trainDeparture = new TrainDeparture(departureHour, departureMinute, line,
        trainNumber, destination, track, delayHour, delayMinute);
    trainList.add(trainDeparture);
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

    TrainDeparture trainDeparture = new TrainDeparture(departureHour, departureMinute, line,
        trainNumber, destination, delayHour, delayMinute);
    trainList.add(trainDeparture);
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
    checkTrackDepartureTimeConflict(track, departureHour, departureMinute);
    validateTime(departureHour, departureMinute);
    validateStringNotEmptyOrNull(line);
    validateTrainNumber(trainNumber);
    validateStringNotEmptyOrNull(destination);
    validateTrack(track);

    TrainDeparture trainDeparture = new TrainDeparture(departureHour, departureMinute, line,
        trainNumber, destination, track);
    trainList.add(trainDeparture);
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
  public void addTrainDepartureWithoutTrackAndDelay(int departureHour, int departureMinute,
                                                    String line, int trainNumber,
                                                    String destination) {

    checkDuplicateTrainNumber(trainNumber);
    validateTime(departureHour, departureMinute);
    validateStringNotEmptyOrNull(line);
    validateTrainNumber(trainNumber);
    validateStringNotEmptyOrNull(destination);

    TrainDeparture trainDeparture = new TrainDeparture(departureHour, departureMinute, line,
        trainNumber, destination);
    trainList.add(trainDeparture);
  }

  /**
   * Searches for train departures in the list with the given line.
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
   * Searches for a train departure in the list based on train number.
   *
   * @param trainNumber a unique number representing a train departure within a 24-hour window
   * @return the train departure object with the given train number, or null if no such train exists
   */
  public TrainDeparture searchForTrainDepartureWithTrainNumber(int trainNumber) {
    validateTrainNumber(trainNumber);
    Optional<TrainDeparture> result = trainList.stream()
        .filter(trainDeparture -> trainDeparture.getTrainNumber() == trainNumber)
        .findFirst();

    return result.orElse(null);
  }

  /**
   * Searches for train departures in the list with the given destination.
   *
   * @param destination the ending station
   * @return an ArrayList of train departure objects with the given destination
   */
  public ArrayList<TrainDeparture> searchForTrainDeparturesWithDestination(String destination) {
    validateStringNotEmptyOrNull(destination);
    ArrayList<TrainDeparture> trainsWithDestination = new ArrayList<>();
    for (TrainDeparture trainDeparture : trainList) {
      if (trainDeparture.getDestination().equals(destination)) {
        trainsWithDestination.add(trainDeparture);
      }
    }
    return trainsWithDestination;
  }

  /**
   * Searches for train departures in the list with the given track.
   *
   * @param track the specific track within the station the train departs from
   * @return an ArrayList of train departure objects with the given track
   */
  public ArrayList<TrainDeparture> searchForTrainDeparturesWithTrack(int track) {
    validateTrack(track);
    ArrayList<TrainDeparture> trainsWithTrack = new ArrayList<>();
    for (TrainDeparture trainDeparture : trainList) {
      if (trainDeparture.getTrack() == track) {
        trainsWithTrack.add(trainDeparture);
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
    ArrayList<TrainDeparture> trainDeparturesToRemove = new ArrayList<>();
    for (TrainDeparture trainDeparture : trainList) {
      if (!trainDeparture.getDepartureTimePlusDelay()
          .isAfter(LocalTime.of(currentHour, currentMinute))) {
        trainDeparturesToRemove.add(trainDeparture);
      }
    }
    trainList.removeAll(trainDeparturesToRemove);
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
   * Sorts the list based on the line.
   *
   * @return the sorted list
   */
  public ArrayList<TrainDeparture> sortTrainListBasedOnLine() {
    trainList.sort(Comparator.comparing(TrainDeparture::getLine));
    return trainList;
  }

  /**
   * Sorts the list based on the train number.
   *
   * @return the sorted list
   */
  public ArrayList<TrainDeparture> sortTrainListBasedOnTrainNumber() {
    trainList.sort(Comparator.comparing(TrainDeparture::getTrainNumber));
    return trainList;
  }

  /**
   * Sorts the list based on the destination.
   *
   * @return the sorted list
   */
  public ArrayList<TrainDeparture> sortTrainListBasedOnDestination() {
    trainList.sort(Comparator.comparing(TrainDeparture::getDestination));
    return trainList;
  }

  /**
   * Sorts the list based on the track.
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
    trainList.removeIf(trainDeparture -> trainDeparture.getTrainNumber() == trainNumber);
  }

  /**
   * Validates the train number.
   * The train number must be an integer between 0 and 999.
   *
   * @param trainNumber the train number provided by the user
   * @throws IllegalArgumentException if the train number is not an integer between 0 and 999
   */
  private void validateTrainNumber(int trainNumber) {
    if (trainNumber < 0 || trainNumber > 999) {
      throw new IllegalArgumentException("Train number must be an integer between 0 and 999");
    }
  }

  /**
   * Validates the track.
   * The track must be an integer between 1 and 99.
   *
   * @param track the track provided by the user
   * @throws IllegalArgumentException if the track is not an integer between 1 and 99
   */
  private void validateTrack(int track) {
    if (track < 1 || track > 99) {
      throw new IllegalArgumentException("Track must be an integer between 1 and 99");
    }
  }

  /**
   * Validates the time.
   * The time must be an integer between 0 and 23 for hours,
   * and an integer between 0 and 59 for minutes.
   *
   * @param hour the hour provided by the user
   * @param minute the minute provided by the user
   * @throws IllegalArgumentException if the hour is not an integer between 0 and 23,
   */
  private void validateTime(int hour, int minute) {
    if (hour < 0 || hour > 23 || minute < 0 || minute > 59) {
      throw new IllegalArgumentException("Hour must be an integer between 0 and 23,"
          + " and minute must be an integer between 0 and 59");
    }
  }

  /**
   * Validates the string.
   * The string must be a string object that is not null or blank.
   *
   * @param string the string provided by the user
   * @throws IllegalArgumentException if the string is null or blank
   */
  private void validateStringNotEmptyOrNull(String string) {
    if (string == null || string.isBlank()) {
      throw new IllegalArgumentException("String can't be zero or blank");
    }
  }

  /**
   * Checks if the train number already exists in the list.
   * The train number must be unique within a 24-hour window.
   *
   * @param trainNumber the train number provided by the user
   * @throws IllegalArgumentException if the train number already exists in the list
   */
  private void checkDuplicateTrainNumber(int trainNumber) {
    for (TrainDeparture trainDeparture : trainList) {
      if (trainDeparture.getTrainNumber() == trainNumber) {
        throw new IllegalArgumentException("Train number already exists");
      }
    }
  }

  /**
   * Checks if the track is already occupied at the given time.
   *
   * @param track the track provided by the user
   * @param departureHour the hour of the day the train leaves the station
   * @param departureMinute the minute of the hour the train leaves the station
   * @throws IllegalArgumentException if the track is already occupied at the given time
   */
  private void checkTrackDepartureTimeConflict(int track, int departureHour, int departureMinute) {
    for (TrainDeparture trainDeparture : trainList) {
      if (trainDeparture.getTrack() == track) {
        if (trainDeparture.getDepartureTime()
            .equals(LocalTime.of(departureHour, departureMinute))) {
          throw new IllegalArgumentException("Track already occupied at this time");
        }
      }
    }
  }
}