package edu.ntnu.stud;

import java.util.ArrayList;
import org.junit.jupiter.api.Test;

public class TrainListNegativeTest {

  //Main Add Train Departure method
  @Test
  public void invalidDepartureHourTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDeparture(25, 0, "F4", 100, "Trondheim", 1, 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDepartureMinuteTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDeparture(12, 61, "F4", 100, "Trondheim", 1, 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidLineTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDeparture(12, 0, null, 100, "Trondheim", 1, 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrainNumberTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDeparture(12, 0, "F4", 1000, "Trondheim", 1, 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDestinationTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDeparture(12, 0, "F4", 100, null, 1, 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrackTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDeparture(12, 0, "F4", 100, "Trondheim", 0, 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDelayHourTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 25, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDelayMinuteTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 0, 61);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  //Add Train Departure method without delay
  @Test
  public void invalidDepartureHourTest2() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelay(25, 0, "F4", 100, "Trondheim", 1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDepartureMinuteTest2() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelay(12, 61, "F4", 100, "Trondheim", 1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidLineTest2() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelay(12, 0, null, 100, "Trondheim", 1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrainNumberTest2() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelay(12, 0, "F4", 1000, "Trondheim", 1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDestinationTest2() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelay(12, 0, "F4", 100, null, 1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrackTest2() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelay(12, 0, "F4", 100, "Trondheim", 0);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  //Add Train Departure method without track
  @Test
  public void invalidDepartureHourTest3() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutTrack(25, 0, "F4", 100, "Trondheim", 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDepartureMinuteTest3() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutTrack(12, 61, "F4", 100, "Trondheim", 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidLineTest3() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutTrack(12, 0, null, 100, "Trondheim", 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrainNumberTest3() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutTrack(12, 0, "F4", 1000, "Trondheim", 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDestinationTest3() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutTrack(12, 0, "F4", 100, null, 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDelayHourTest3() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutTrack(12, 0, "F4", 100, "Trondheim", -1, 25);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDelayMinuteTest3() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutTrack(12, 0, "F4", 100, "Trondheim", 0, 61);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  //Add Train Departure method without delay and track
  @Test
  public void invalidDepartureHourTest4() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelayAndTrack(25, 0, "F4", 100, "Trondheim");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDepartureMinuteTest4() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelayAndTrack(12, 61, "F4", 100, "Trondheim");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidLineTest4() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelayAndTrack(12, 0, null, 100, "Trondheim");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrainNumberTest4() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelayAndTrack(12, 0, "F4", 1000, "Trondheim");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDestinationTest4() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelayAndTrack(12, 0, "F4", 100, null);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void findTrainWithTrainNumberInvalidTrainNumberTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.findTrainWithTrainNumber(1000);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void findTrainsWithDestinationInvalidDestinationTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.findTrainsWithDestination("");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void removeTrainsAlreadyDepartedInvalidDepartureHourTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.removeTrainsAlreadyDeparted(25, 0);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void removeTrainsAlreadyDepartedInvalidDepartureMinuteTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.removeTrainsAlreadyDeparted(12, 61);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }
}