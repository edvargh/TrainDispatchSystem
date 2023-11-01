package edu.ntnu.stud;

import org.junit.jupiter.api.Test;

public class TrainDeparturePositiveTest {
  @Test
  public void trainDepartureConstructorTest() {
    TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 0, 5);
    TrainDeparture train2 = new TrainDeparture(13, 5, "L2", 101, "Bergen", 2, 0, 10);
    TrainDeparture train3 = new TrainDeparture(14, 0, "L2", 102, "Ål", 3, 0, 15);
    System.out.println(train1);
    System.out.println(train2);
    System.out.println(train3);
  }

  @Test
  public void trainDepartureConstructorWithoutDelayTest() {
    TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", 1);
    TrainDeparture train2 = new TrainDeparture(13, 5, "L2", 101, "Bergen", 2);
    TrainDeparture train3 = new TrainDeparture(14, 0, "L2", 102, "Ål", 3);
    System.out.println(train1);
    System.out.println(train2);
    System.out.println(train3);
  }

  @Test
  public void trainDepartureConstructorWithoutTrackTest() {
    TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", 0, 5);
    TrainDeparture train2 = new TrainDeparture(13, 5, "L2", 101, "Bergen", 0, 6);
    TrainDeparture train3 = new TrainDeparture(14, 0, "L2", 102, "Ål", 0, 7);
    System.out.println(train1);
    System.out.println(train2);
    System.out.println(train3);
  }

  @Test
  public void trainDepartureConstructorWithoutTrackAndDelayTest() {
    TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim");
    TrainDeparture train2 = new TrainDeparture(13, 5, "L2", 101, "Bergen");
    TrainDeparture train3 = new TrainDeparture(14, 0, "L2", 102, "Ål");
    System.out.println(train1);
    System.out.println(train2);
    System.out.println(train3);
  }

  @Test
  public void trainDepartureSetTrackTest() {
    TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 0, 5);
    train1.setTrack(2);
    System.out.println(train1);
  }

    @Test
  public void trainDepartureSetDelayTest() {
    TrainDeparture train2 = new TrainDeparture(13, 5, "L2", 101, "Bergen", 2, 0, 10);
    train2.setDelay(0, 15);
    System.out.println(train2);
  }
}