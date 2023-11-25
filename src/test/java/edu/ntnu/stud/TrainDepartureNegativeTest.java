package edu.ntnu.stud;

import org.junit.jupiter.api.Test;

public class TrainDepartureNegativeTest {


  /**
   * Main Constructor
   */

  @Test
  public void invalidDepartureHourTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(25, 0, "F4", 100, "Trondheim", 1, 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDepartureHour2Test() {
    try {
      TrainDeparture train1 = new TrainDeparture(-1, 0, "F4", 100, "Trondheim", 1, 0, 5);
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
  public void invalidDepartureMinute2Test() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, -1, "F4", 100, "Trondheim", 1, 0, 5);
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
  public void invalidLine2Test() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "", 100, "Trondheim", 1, 0, 5);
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
  public void invalidTrainNumber2Test() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", -1, "Trondheim", 1, 0, 5);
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
  public void invalidDestination2Test() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "", 1, 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrackTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", 100, 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrack2Test() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", -1, 0, 5);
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
  public void invalidDelayHour2Test() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", 1, -1, 5);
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
  public void invalidDelayMinute2Test() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 0, -1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }


  /**
   * Constructor without track
   */

  @Test
  public void invalidDepartureHourConstructorWithoutTrackTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(25, 0, "F4", 100, "Trondheim", 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDepartureHour2ConstructorWithoutTrackTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(-1, 0, "F4", 100, "Trondheim", 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDepartureMinuteConstructorWithoutTrackTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 61, "F4", 100, "Trondheim", 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDepartureMinute2ConstructorWithoutTrackTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, -1, "F4", 100, "Trondheim", 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidLineConstructorWithoutTrackTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, null, 100, "Trondheim", 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidLine2ConstructorWithoutTrackTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "", 100, "Trondheim", 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrainNumberConstructorWithoutTrackTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 1000, "Trondheim", 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrainNumber2ConstructorWithoutTrackTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", -1, "Trondheim", 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDestinationConstructorWithoutTrackTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, null, 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDestination2ConstructorWithoutTrackTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "", 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDelayHourConstructorWithoutTrackTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", 25, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDelayHour2ConstructorWithoutTrackTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", -1, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDelayMinuteConstructorWithoutTrackTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", 0, 61);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDelayMinute2ConstructorWithoutTrackTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", 0, -1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }


  /**
   * Constructor without delay
   */

  @Test
  public void invalidDepartureHourConstructorWithoutDelayTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(25, 0, "F4", 100, "Trondheim", 1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDepartureHour2ConstructorWithoutDelayTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(-1, 0, "F4", 100, "Trondheim", 1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDepartureMinuteConstructorWithoutDelayTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 61, "F4", 100, "Trondheim", 1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDepartureMinute2ConstructorWithoutDelayTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, -1, "F4", 100, "Trondheim", 1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidLineConstructorWithoutDelayTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, null, 100, "Trondheim", 1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidLine2ConstructorWithoutDelayTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "", 100, "Trondheim", 1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrainNumberConstructorWithoutDelayTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 1000, "Trondheim", 1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrainNumber2ConstructorWithoutDelayTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", -1, "Trondheim", 1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDestinationConstructorWithoutDelayTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, null, 1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDestination2ConstructorWithoutDelayTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "", 1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrackConstructorWithoutDelayTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", 100);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrack2ConstructorWithoutDelayTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", 0);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }


  /**
   * Constructor without track and delay
   */

  @Test
  public void invalidDepartureHourConstructorWithoutTrackAndDelayTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(25, 0, "F4", 100, "Trondheim");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDepartureHour2ConstructorWithoutTrackAndDelayTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(-1, 0, "F4", 100, "Trondheim");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDepartureMinuteConstructorWithoutTrackAndDelayTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 61, "F4", 100, "Trondheim");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDepartureMinute2ConstructorWithoutTrackAndDelayTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, -1, "F4", 100, "Trondheim");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidLineConstructorWithoutTrackAndDelayTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, null, 100, "Trondheim");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidLine2ConstructorWithoutTrackAndDelayTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "", 100, "Trondheim");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrainNumberConstructorWithoutTrackAndDelayTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 1000, "Trondheim");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrainNumber2ConstructorWithoutTrackAndDelayTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", -1, "Trondheim");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDestinationConstructorWithoutTrackAndDelayTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, null);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDestination2ConstructorWithoutTrackAndDelayTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }


  /**
   * Setters
   */

  @Test
  public void invalidSetTrackTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 0, 5);
      train1.setTrack(0);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidSetTrack2Test() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 0, 5);
      train1.setTrack(100);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidSetDelayTest() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 0, 5);
      train1.setDelay(25, 0);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidSetDelay2Test() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 0, 5);
      train1.setDelay(-1, 0);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidSetDelay3Test() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 25, 0);
      train1.setDelay(0, 61);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidSetDelay4Test() {
    try {
      TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", 1, -1, 0);
      train1.setDelay(0, -1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }
}
