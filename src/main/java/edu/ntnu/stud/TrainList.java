package edu.ntnu.stud;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class TrainList {
  private ArrayList<TrainDeparture> trainList;

  public TrainList() {
    trainList = new ArrayList<TrainDeparture>();
  }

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

  public TrainDeparture findTrainWithTrainNumber(int trainNumber) {
    for (TrainDeparture train : trainList) {
      if (train.getTrainNumber() == trainNumber) {
        return train;
      }
    }
    return null;
  }

  public ArrayList<TrainDeparture> findTrainsWithDestination(String destination) {
    ArrayList<TrainDeparture> trainsWithDestination = new ArrayList<TrainDeparture>();
    for (TrainDeparture train : trainList) {
      if (train.getDestination().equals(destination)) {
        trainsWithDestination.add(train);
      }
    }
    return trainsWithDestination;
  }

  public void removeTrainsAlreadyDeparted(int currentHour, int currentMinute) {
    ArrayList<TrainDeparture> trainsToRemove = new ArrayList<TrainDeparture>();
    for (TrainDeparture train : trainList) {
      if (train.getDepartureTimePlusDelay().isBefore(LocalTime.of(currentHour, currentMinute))) {
        trainsToRemove.add(train);
      }
    }
    trainList.removeAll(trainsToRemove);
  }

  public ArrayList<TrainDeparture> sortTrainListBasedOnDepartureTime() {
    Collections.sort(trainList, new Comparator<TrainDeparture>() {
      @Override
      public int compare(TrainDeparture o1, TrainDeparture o2) {
        return o1.getDepartureTime().compareTo(o2.getDepartureTime());
      }
    });
    return trainList;
  }


  public void printTrainList() {
    for (TrainDeparture train : trainList) {
      System.out.println(train);
    }
  }

  public static void printArrayListOfTrainDepartureObjects(ArrayList<TrainDeparture> listOfTrains) {
    for (TrainDeparture train : listOfTrains) {
      System.out.println(train);
    }
  }
}