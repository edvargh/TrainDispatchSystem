package edu.ntnu.stud;

import java.time.LocalTime;

/**
 * This class represents a Train Departure from one station.
 * It is responsible for storing information about a train departure.
 * The class contains departure time, line, train number,
 * destination, track and delay.
 *
 * <p>
 *   Line and destination are string objects, because they both will contain letters.
 *   Departure time and delay are LocalTime objects,
 *   because it is convenient for app functionality. Track is an integer,
 *   because it will be a whole number.
 * </p>
 *
 * <p>
 *   The class provides set methods for track and delay. Track should be editable
 *   because unforeseen things can happen and force the train station
 *   to make adjustments. Delay should also be editable because
 *   it can vary.
 * </p>
 * <p>
 *   Departure time does not need a set method, because delay is editable.
 *   Line, train number and destination do not need a set method either,
 *   because they will not change.
 * </p>
 * <p>
 *   The class responds to invalid data by throwing IllegalArgumentException.
 * </p>
 *
 * @author Edvard Harbo
 *
 * @version 1.0
 * @since 0.1
 */
public class TrainDeparture {
  private final LocalTime departureTime;
  private final String line;
  private final int trainNumber;
  private final String destination;
  private int track;
  private LocalTime delay;

  /**
   * Constructor for TrainDeparture containing departure time, line,
   * train number, destination, track and delay.
   *
   * @param departureHour   the hour of the day the train leaves the station
   * @param departureMinute the minute of the hour the train leaves the station
   * @param line            the line is the route the train follows
   * @param trainNumber     a unique number representing a train departure within a 24-hour window
   * @param destination     the ending station
   * @param track           the specific track within the station the train departs from
   * @param delayHour       the number of hours the train is delayed
   * @param delayMinute     the number of minutes the train is delayed
   */
  public TrainDeparture(int departureHour, int departureMinute, String line, int trainNumber,
                        String destination, int track, int delayHour, int delayMinute) {

    validateTime(departureHour, departureMinute);
    validateStringNotEmptyOrNull(line);
    validateTrainNumber(trainNumber);
    validateStringNotEmptyOrNull(destination);
    validateTrack(track);
    validateTime(delayHour, delayMinute);

    departureTime = LocalTime.of(departureHour, departureMinute);
    this.line = line;
    this.trainNumber = trainNumber;
    this.destination = destination;
    this.track = track;
    delay = LocalTime.of(delayHour, delayMinute);
  }

  /**
   * Constructor for TrainDeparture containing departure time, line,
   * train number, destination and track.
   *
   * @param departureHour   the hour of the day the train leaves the station
   * @param departureMinute the minute of the hour the train leaves the station
   * @param line            the line is the route the train follows
   * @param trainNumber     a unique number representing a train departure within a 24-hour window
   * @param destination     the ending station
   * @param track           the specific track within the station the train departs from
   */
  public TrainDeparture(int departureHour, int departureMinute, String line, int trainNumber,
                        String destination, int track) {

    validateTime(departureHour, departureMinute);
    validateStringNotEmptyOrNull(line);
    validateTrainNumber(trainNumber);
    validateStringNotEmptyOrNull(destination);
    validateTrack(track);

    departureTime = LocalTime.of(departureHour, departureMinute);
    this.line = line;
    this.trainNumber = trainNumber;
    this.destination = destination;
    this.track = track;
    delay = LocalTime.of(0, 0);
  }

  /**
   * Constructor for TrainDeparture containing departure time, line,
   * train number, destination, and delay.
   *
   * @param departureHour   the hour of the day the train leaves the station
   * @param departureMinute the minute of the hour the train leaves the station
   * @param line            the line is the route the train follows
   * @param trainNumber     a unique number representing a train departure within a 24-hour window
   * @param destination     the ending station
   * @param delayHour       the number of hours the train is delayed
   * @param delayMinute     the number of minutes the train is delayed
   */
  public TrainDeparture(int departureHour, int departureMinute, String line, int trainNumber,
                        String destination, int delayHour, int delayMinute) {

    validateTime(departureHour, departureMinute);
    validateStringNotEmptyOrNull(line);
    validateTrainNumber(trainNumber);
    validateStringNotEmptyOrNull(destination);
    validateTime(delayHour, delayMinute);

    departureTime = LocalTime.of(departureHour, departureMinute);
    this.line = line;
    this.trainNumber = trainNumber;
    this.destination = destination;
    this.track = -1;
    delay = LocalTime.of(delayHour, delayMinute);
  }

  /**
   * Constructor for TrainDeparture containing departure time, line,
   * train number and destination.
   *
   * @param departureHour   the hour of the day the train leaves the station
   * @param departureMinute the minute of the hour the train leaves the station
   * @param line            the line is the route the train follows
   * @param trainNumber     a unique number representing a train departure within a 24-hour window
   * @param destination     the ending station
   */
  public TrainDeparture(int departureHour, int departureMinute, String line,
                        int trainNumber, String destination) {

    validateTime(departureHour, departureMinute);
    validateStringNotEmptyOrNull(line);
    validateTrainNumber(trainNumber);
    validateStringNotEmptyOrNull(destination);

    departureTime = LocalTime.of(departureHour, departureMinute);
    this.line = line;
    this.trainNumber = trainNumber;
    this.destination = destination;
    this.track = -1;
    delay = LocalTime.of(0, 0);
  }

  /**
   * Returns the LocalTime object representing the departure time of the train departure.
   *
   * @return a LocalTime object representing the departure time of the train departure.
   */
  public LocalTime getDepartureTime() {
    return departureTime;
  }

  /**
   * Returns the String representing the line of the train departure.
   *
   * @return a String representing the line of the train departure.
   */
  public String getLine() {
    return line;
  }

  /**
   * Returns the integer representing the train number of the train departure.
   *
   * @return an integer representing the train number of the train departure.
   */
  public int getTrainNumber() {
    return trainNumber;
  }

  /**
   * Returns the String representing the destination of the train departure.
   *
   * @return a String representing the destination of the train departure.
   */
  public String getDestination() {
    return destination;
  }

  /**
   * Returns the integer representing the track of the train departure.
   *
   * @return an integer representing the track of the train departure.
   */
  public int getTrack() {
    return track;
  }

  /**
   * Returns the LocalTime object representing the delay of the train departure.
   *
   * @return a LocalTime object representing the delay of the train departure.
   */
  public LocalTime getDelay() {
    return delay;
  }

  /**
   * Returns the LocalTime object representing the departure time of the train departure
   * plus the delay of the train departure.
   *
   * @return a LocalTime object representing the departure time of the train departure
   *      plus the delay of the train departure.
   */
  public LocalTime getDepartureTimePlusDelay() {
    return departureTime.plusHours(delay.getHour()).plusMinutes(delay.getMinute());
  }


  /**
   * Sets the track of the train departure.
   *
   * @param track the specific track within the station the train departs from
   */
  public void setTrack(int track) {
    validateTrack(track);
    this.track = track;
  }

  /**
   * Sets the delay of the train departure.
   *
   * @param delayHour   the number of hours the train is delayed
   * @param delayMinute the number of minutes the train is delayed
   */
  public void setDelay(int delayHour, int delayMinute) {
    validateTime(delayHour, delayMinute);
    delay = LocalTime.of(delayHour, delayMinute);
  }

  /**
   * Returns a string representation of the train departure, including track and delay information
   * if available.
   *
   * <p>If the track is -1, the string does not include track information. If the delay is 0, the
   * string does not include delay information.
   *
   * @return a formatted string representing the train departure
   */
  @Override
  public String toString() {
    if (track == -1 && delay.getHour() == 0 && delay.getMinute() == 0) {
      return "Departure Time: " + departureTime
          + "\nLine: " + line
          + "\nTrain Number: " + trainNumber
          + "\nDestination: " + destination + "\n";
    } else if (track == -1) {
      return "Departure Time: " + departureTime
          + "\nLine: " + line
          + "\nTrain Number: " + trainNumber
          + "\nDestination: " + destination
          + "\nDelay: " + delay + "\n";
    } else if (delay.getHour() == 0 && delay.getMinute() == 0) {
      return "Departure Time: " + departureTime
          + "\nLine: " + line
          + "\nTrain Number: " + trainNumber
          + "\nDestination: " + destination
          + "\nTrack: " + track + "\n";
    } else {
      return "Departure Time: " + departureTime
          + "\nLine: " + line
          + "\nTrain Number: " + trainNumber
          + "\nDestination: " + destination
          + "\nDelay: " + delay
          + "\nTrack: " + track + "\n";
    }
  }

  /**
   * Validates the train number.
   * The train number must be an integer between 0 and 999.
   *
   * @param trainNumber a unique number representing a train departure within a 24-hour window
   * @throws IllegalArgumentException if the train number is invalid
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
   * @param track the specific track within the station the train departs from
   * @throws IllegalArgumentException if the track is invalid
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
   * @throws IllegalArgumentException if the time is invalid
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
   * @throws IllegalArgumentException if the string is invalid
   */
  private void validateStringNotEmptyOrNull(String string) {
    if (string == null || string.isBlank()) {
      throw new IllegalArgumentException("String can't be zero or blank");
    }
  }

}





