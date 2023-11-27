package edu.ntnu.stud;

import java.util.ArrayList;
import org.junit.jupiter.api.Test;

public class TrainListPositiveTest {


  //AddTrainDeparture methods

  @Test
  public void addTrainDepartureTest() {
    TrainList trainList = new TrainList();
    trainList.addTrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 0, 5);
    trainList.addTrainDeparture(13, 5, "L2", 101, "Bergen", 2, 0, 10);
    trainList.addTrainDeparture(14, 0, "L2", 102, "Ål", 3, 0, 15);
    for (TrainDeparture trainDeparture : trainList.getTrainList()) {
      System.out.println(trainDeparture);
    }
  }

  @Test
  public void addTrainDepartureWithoutTrackTest() {
    TrainList trainList = new TrainList();
    trainList.addTrainDepartureWithoutTrack(12, 0, "F4", 100, "Trondheim", 0, 10);
    trainList.addTrainDepartureWithoutTrack(13, 5, "L2", 101, "Bergen", 0, 11);
    trainList.addTrainDepartureWithoutTrack(14, 0, "L2", 102, "Ål", 0, 12);
    for (TrainDeparture trainDeparture : trainList.getTrainList()) {
      System.out.println(trainDeparture);
    }
  }

  @Test
  public void addTrainDepartureWithoutDelayTest() {
    TrainList trainList = new TrainList();
    trainList.addTrainDepartureWithoutDelay(12, 0, "F4", 100, "Trondheim", 1);
    trainList.addTrainDepartureWithoutDelay(13, 5, "L2", 101, "Bergen", 2);
    trainList.addTrainDepartureWithoutDelay(14, 0, "L2", 102, "Ål", 3);
    for (TrainDeparture trainDeparture : trainList.getTrainList()) {
      System.out.println(trainDeparture);
    }
  }

  @Test
  public void addTrainDepartureWithoutTrackAndDelayTest() {
    TrainList trainList = new TrainList();
    trainList.addTrainDepartureWithoutDelayAndTrack(12, 0, "F4", 100, "Trondheim");
    trainList.addTrainDepartureWithoutDelayAndTrack(13, 5, "L2", 101, "Bergen");
    trainList.addTrainDepartureWithoutDelayAndTrack(14, 0, "L2", 102, "Ål");
    for (TrainDeparture trainDeparture : trainList.getTrainList()) {
      System.out.println(trainDeparture);
    }
  }


  //FindTrain methods

  @Test
  public void searchForTrainDeparturesWithLineTest() {
    TrainList trainList = new TrainList();
    trainList.addTrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 0, 5);
    trainList.addTrainDeparture(13, 5, "L2", 101, "Bergen", 2, 0, 10);
    trainList.addTrainDeparture(14, 0, "L2", 102, "Ål", 3, 0, 15);
    ArrayList<TrainDeparture> trainsWithLine = trainList.searchForTrainDeparturesWithLine("L2");
    for (TrainDeparture trainDeparture : trainsWithLine) {
      System.out.println(trainDeparture);
    }
  }

  @Test
  public void searchForTrainDepartureWithTrainNumberTest() {
    TrainList trainList = new TrainList();
    trainList.addTrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 0, 5);
    trainList.addTrainDeparture(13, 5, "L2", 101, "Bergen", 2, 0, 10);
    trainList.addTrainDeparture(14, 0, "L2", 102, "Ål", 3, 0, 15);
    System.out.println(trainList.searchForTrainDepartureWithTrainNumber(101));
  }

  @Test
  public void searchForTrainDeparturesWithDestinationTest() {
    TrainList trainList = new TrainList();
    trainList.addTrainDeparture(12, 0, "F4", 100, "Bergen", 1, 0, 5);
    trainList.addTrainDeparture(13, 5, "L2", 101, "Bergen", 2, 0, 10);
    trainList.addTrainDeparture(14, 0, "L2", 102, "Ål", 3, 0, 15);
    ArrayList<TrainDeparture> trainsWithDestination =
        trainList.searchForTrainDeparturesWithDestination("Bergen");
    for (TrainDeparture trainDeparture : trainsWithDestination) {
      System.out.println(trainDeparture);
    }
  }

  @Test
  public void searchForTrainDeparturesWithTrackTest() {
    TrainList trainList = new TrainList();
    trainList.addTrainDeparture(12, 0, "F4", 100, "Bergen", 1, 0, 5);
    trainList.addTrainDeparture(13, 5, "L2", 101, "Bergen", 2, 0, 10);
    trainList.addTrainDeparture(14, 0, "L2", 102, "Ål", 3, 0, 15);
    ArrayList<TrainDeparture> trainsWithTrack = trainList.searchForTrainDeparturesWithTrack(2);
    for (TrainDeparture trainDeparture : trainsWithTrack) {
      System.out.println(trainDeparture);
    }
  }


  //RemoveTrain method

  @Test
  public void removeTrainsAlreadyDepartedTest() {
    TrainList trainList = new TrainList();
    trainList.addTrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 0, 5);
    trainList.addTrainDeparture(13, 5, "L2", 101, "Bergen", 2, 0, 10);
    trainList.addTrainDeparture(14, 0, "L2", 102, "Ål", 3, 0, 15);
    trainList.removeTrainDeparturesAlreadyDeparted(13, 0);
    for (TrainDeparture trainDeparture : trainList.getTrainList()) {
      System.out.println(trainDeparture);
    }
  }


  //SortTrainList method

  @Test
  public void sortTrainListBasedOnDepartureTimeTest() {
    TrainList trainList = new TrainList();
    trainList.addTrainDeparture(13, 5, "L2", 101, "Bergen", 2, 0, 10);
    trainList.addTrainDeparture(14, 0, "L2", 102, "Ål", 3, 0, 15);
    trainList.addTrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 0, 5);
    ArrayList<TrainDeparture> sortedTrainList = trainList.sortTrainListBasedOnDepartureTime();
    for (TrainDeparture trainDeparture : sortedTrainList) {
      System.out.println(trainDeparture);
    }
  }

  @Test
  public void sortTrainListBasedOnLineTest() {
    TrainList trainList = new TrainList();
    trainList.addTrainDeparture(13, 5, "L2", 101, "Bergen", 2, 0, 10);
    trainList.addTrainDeparture(14, 0, "L2", 102, "Ål", 3, 0, 15);
    trainList.addTrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 0, 5);
    ArrayList<TrainDeparture> sortedTrainList = trainList.sortTrainListBasedOnLine();
    for (TrainDeparture trainDeparture : sortedTrainList) {
      System.out.println(trainDeparture);
    }
  }

  @Test
  public void sortTrainListBasedOnTrainNumberTest() {
    TrainList trainList = new TrainList();
    trainList.addTrainDeparture(13, 5, "L2", 101, "Bergen", 2, 0, 10);
    trainList.addTrainDeparture(14, 0, "L2", 102, "Ål", 3, 0, 15);
    trainList.addTrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 0, 5);
    ArrayList<TrainDeparture> sortedTrainList = trainList.sortTrainListBasedOnTrainNumber();
    for (TrainDeparture trainDeparture : sortedTrainList) {
      System.out.println(trainDeparture);
    }
  }

  @Test
  public void sortTrainListBasedOnDestinationTest() {
    TrainList trainList = new TrainList();
    trainList.addTrainDeparture(13, 5, "L2", 101, "Bergen", 2, 0, 10);
    trainList.addTrainDeparture(14, 0, "L2", 102, "Ål", 3, 0, 15);
    trainList.addTrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 0, 5);
    trainList.addTrainDeparture(15, 0, "L2", 103, "Ål", 4, 0, 20);
    ArrayList<TrainDeparture> sortedTrainList = trainList.sortTrainListBasedOnDestination();
    for (TrainDeparture trainDeparture : sortedTrainList) {
      System.out.println(trainDeparture);
    }
  }

  @Test
  public void sortTrainListBasedOnTrackTest() {
    TrainList trainList = new TrainList();
    trainList.addTrainDeparture(13, 5, "L2", 101, "Bergen", 2, 0, 10);
    trainList.addTrainDeparture(14, 0, "L2", 102, "Ål", 3, 0, 15);
    trainList.addTrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 0, 5);
    trainList.addTrainDeparture(15, 0, "L2", 103, "Ål", 4, 0, 20);
    ArrayList<TrainDeparture> sortedTrainList = trainList.sortTrainListBasedOnTrack();
    for (TrainDeparture trainDeparture : sortedTrainList) {
      System.out.println(trainDeparture);
    }
  }

  @Test
  public void deleteTrainDepartureTest() {
    TrainList trainList = new TrainList();
    trainList.addTrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 0, 5);
    trainList.addTrainDeparture(13, 5, "L2", 101, "Bergen", 2, 0, 10);
    trainList.addTrainDeparture(14, 0, "L2", 102, "Ål", 3, 0, 15);
    trainList.deleteTrainDeparture(101);
    for (TrainDeparture trainDeparture : trainList.getTrainList()) {
      System.out.println(trainDeparture);
    }
  }
}