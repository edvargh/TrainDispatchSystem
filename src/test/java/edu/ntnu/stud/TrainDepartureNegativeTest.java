package edu.ntnu.stud;

import org.junit.jupiter.api.Test;

public class TrainDepartureNegativeTest {

  @Test
  public void invalidDepartureHourTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(25, 0, "F4", 100, "Trondheim", 1, 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDepartureMinuteTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 61, "F4", 100, "Trondheim", 1, 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidLineTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, null, 100, "Trondheim", 1, 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrainNumberTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 1000, "Trondheim", 1, 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDestinationTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, null, 1, 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrackTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", 0, 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDelayHourTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 25, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDelayMinuteTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 0, 61);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidSetTrackTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 0, 5);
      train1.setTrack(0);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test public void invalidSetDelayTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 0, 5);
      train1.setDelay(25, 0);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }
}
