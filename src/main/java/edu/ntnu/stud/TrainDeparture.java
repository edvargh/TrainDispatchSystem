package edu.ntnu.stud;

import java.time.LocalTime;

/**
 * This class represents a Train Departure from a station.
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
 * @version 0.1
 * @since 0.1
 */
public class TrainDeparture {
  private final LocalTime departureTime;
  private final String line;
  private final int trainNumber;
  private final String destination;
  private int track;
  private LocalTime delay;

  /**Constructor for TrainDeparture containing departure time, line,
   * train number, destination, track and delay.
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
  public TrainDeparture(int departureHour, int departureMinute, String line, int trainNumber,
                        String destination, int track, int delayHour, int delayMinute) {
    if (departureHour < 0 || departureHour > 23 || departureMinute < 0 || departureMinute > 59) {
      throw new IllegalArgumentException("Departure hour must be an integer between 0 and 23,"
          + " and departure minute must be an integer between 0 and 59");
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
      throw new IllegalArgumentException("Delay hour must be an integer between 0 and 23,"
          + " and delay minute must be an integer between 0 and 59");
    }
    departureTime = LocalTime.of(departureHour, departureMinute);
    this.line = line;
    this.trainNumber = trainNumber;
    this.destination = destination;
    this.track = track;
    delay = LocalTime.of(delayHour, delayMinute);
  }

  /**Constructor for TrainDeparture containing departure time, line,
   * train number, destination and track.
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
  public TrainDeparture(int departureHour, int departureMinute, String line, int trainNumber,
                        String destination, int track) {
    if (departureHour < 0 || departureHour > 23 || departureMinute < 0 || departureMinute > 59) {
      throw new IllegalArgumentException("Departure hour must be an integer between 0 and 23,"
          + " and departure minute must be an integer between 0 and 59");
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
    departureTime = LocalTime.of(departureHour, departureMinute);
    this.line = line;
    this.trainNumber = trainNumber;
    this.destination = destination;
    this.track = track;
    delay = LocalTime.of(0, 0);
  }

  /**Constructor for TrainDeparture containing departure time, line,
   * train number, destination, and delay.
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
  public TrainDeparture(int departureHour, int departureMinute, String line, int trainNumber,
                        String destination, int delayHour, int delayMinute) {
    if (departureHour < 0 || departureHour > 23 || departureMinute < 0 || departureMinute > 59) {
      throw new IllegalArgumentException("Departure hour must be an integer between 0 and 23,"
          + " and departure minute must be an integer between 0 and 59");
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
      throw new IllegalArgumentException("Delay hour must be an integer between 0 and 23, "
          + "and delay minute must be between 0 and 59");
    }
    departureTime = LocalTime.of(departureHour, departureMinute);
    this.line = line;
    this.trainNumber = trainNumber;
    this.destination = destination;
    this.track = -1;
    delay = LocalTime.of(delayHour, delayMinute);
  }

  /**Constructor for TrainDeparture containing departure time, line,
   * train number, destination, track and delay.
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
  public TrainDeparture(int departureHour, int departureMinute, String line,
                        int trainNumber, String destination) {
    if (departureHour < 0 || departureHour > 23 || departureMinute < 0 || departureMinute > 59) {
      throw new IllegalArgumentException("Departure hour must be an integer between 0 and 23, "
          + "and departure minute must be an integer between 0 and 59");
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
    departureTime = LocalTime.of(departureHour, departureMinute);
    this.line = line;
    this.trainNumber = trainNumber;
    this.destination = destination;
    this.track = -1;
    delay = LocalTime.of(0, 0);
  }

  public LocalTime getDepartureTime() {
    return departureTime;
  }

  public String getLine() {
    return line;
  }

  public int getTrainNumber() {
    return trainNumber;
  }

  public String getDestination() {
    return destination;
  }

  public int getTrack() {
    return track;
  }

  public LocalTime getDelay() {
    return delay;
  }

  public LocalTime getDepartureTimePlusDelay() {
    return departureTime.plusHours(delay.getHour()).plusMinutes(delay.getMinute());
  }


  /**
   * This method sets the track of the train departure.
   * If the track is not between 1 and 99, the method throws IllegalArgumentException.
   *
   * @param track the specific track within the station the train departs from
   */
  public void setTrack(int track) {
    if (track < 1 || track > 99) {
      throw new IllegalArgumentException("Track must be an integer between 1 and 99");
    }
    this.track = track;
  }

  /**
   * This method sets the delay of the train departure.
   * If the delay hour is not between 0 and 23, or the delay minute is not between 0 and 59,
   * the method throws IllegalArgumentException.
   *
   * @param delayHour the number of hours the train is delayed
   * @param delayMinute the number of minutes the train is delayed
   */
  public void setDelay(int delayHour, int delayMinute) {
    if (delayHour < 0 || delayHour > 23 || delayMinute < 0 || delayMinute > 59) {
      throw new IllegalArgumentException("Delay hour must be an integer between 0 and 23, "
          + "and delay minute must an integer between 0 and 59");
    }
    delay = LocalTime.of(delayHour, delayMinute);
  }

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
}