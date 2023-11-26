package edu.ntnu.stud;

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
  public void invalidDepartureHour2Test() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDeparture(-1, 0, "F4", 100, "Trondheim", 1, 0, 5);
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
  public void invalidDepartureMinute2Test() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDeparture(12, -1, "F4", 100, "Trondheim", 1, 0, 5);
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
  public void invalidLine2Test() {
    try {
    TrainList trainList = new TrainList();
    trainList.addTrainDeparture(12, 0, "", 100, "Trondheim", 1, 0, 5);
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
  public void invalidTrainNumber2Test() {
    try {
    TrainList trainList = new TrainList();
    trainList.addTrainDeparture(12, 0, "F4", -1, "Trondheim", 1, 0, 5);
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
  public void invalidDestination2Test() {
    try {
    TrainList trainList = new TrainList();
    trainList.addTrainDeparture(12, 0, "F4", 100, "", 1, 0, 5);
    } catch (IllegalArgumentException e) {
    System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrackTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDeparture(12, 0, "F4", 100, "Trondheim", 100, 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrack2Test() {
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
  public void invalidDelayHour2Test() {
    try {
    TrainList trainList = new TrainList();
    trainList.addTrainDeparture(12, 0, "F4", 100, "Trondheim", 1, -1, 5);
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

  @Test
  public void invalidDelayMinute2Test() {
    try {
    TrainList trainList = new TrainList();
    trainList.addTrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 0, -1);
    } catch (IllegalArgumentException e) {
    System.out.println(e.getMessage());
    }
  }


  //Add Train Departure method without track

  @Test
  public void invalidDepartureHourAddTrainDepartureWithoutTrackTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutTrack(25, 0, "F4", 100, "Trondheim", 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDepartureHour2AddTrainDepartureWithoutTrackTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutTrack(-1, 0, "F4", 100, "Trondheim", 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDepartureMinuteAddTrainDepartureWithoutTrackTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutTrack(12, 61, "F4", 100, "Trondheim", 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDepartureMinute2AddTrainDepartureWithoutTrackTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutTrack(12, -1, "F4", 100, "Trondheim", 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidLineAddTrainDepartureWithoutTrackTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutTrack(12, 0, null, 100, "Trondheim", 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidLine2AddTrainDepartureWithoutTrackTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutTrack(12, 0, "", 100, "Trondheim", 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrainNumberAddTrainDepartureWithoutTrackTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutTrack(12, 0, "F4", 1000, "Trondheim", 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrainNumber2AddTrainDepartureWithoutTrackTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutTrack(12, 0, "F4", -1, "Trondheim", 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDestinationAddTrainDepartureWithoutTrackTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutTrack(12, 0, "F4", 100, null, 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDestination2AddTrainDepartureWithoutTrackTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutTrack(12, 0, "F4", 100, "", 0, 5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDelayHourAddTrainDepartureWithoutTrackTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutTrack(12, 0, "F4", 100, "Trondheim", -1, 25);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDelayHour2AddTrainDepartureWithoutTrackTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutTrack(12, 0, "F4", 100, "Trondheim", 25, 25);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDelayMinuteAddTrainDepartureWithoutTrackTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutTrack(12, 0, "F4", 100, "Trondheim", 0, 61);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDelayMinute2AddTrainDepartureWithoutTrackTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutTrack(12, 0, "F4", 100, "Trondheim", 0, -1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }


  //Add Train Departure method without delay

  @Test
  public void invalidDepartureHourAddTrainDepartureWithoutDelayTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelay(25, 0, "F4", 100, "Trondheim", 1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDepartureHour2AddTrainDepartureWithoutDelayTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelay(-1, 0, "F4", 100, "Trondheim", 1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDepartureMinuteTestAddTrainDepartureWithoutDelayTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelay(12, 61, "F4", 100, "Trondheim", 1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDepartureMinute2TestAddTrainDepartureWithoutDelayTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelay(12, -1, "F4", 100, "Trondheim", 1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidLineAddTrainDepartureWithoutDelayTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelay(12, 0, null, 100, "Trondheim", 1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidLine2AddTrainDepartureWithoutDelayTest() {
    try {
    TrainList trainList = new TrainList();
    trainList.addTrainDepartureWithoutDelay(12, 0, "", 100, "Trondheim", 1);
    } catch (IllegalArgumentException e) {
    System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrainNumberAddTrainDepartureWithoutDelayTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelay(12, 0, "F4", 1000, "Trondheim", 1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrainNumber2AddTrainDepartureWithoutDelayTest() {
    try {
    TrainList trainList = new TrainList();
    trainList.addTrainDepartureWithoutDelay(12, 0, "F4", -1, "Trondheim", 1);
    } catch (IllegalArgumentException e) {
    System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDestinationAddTrainDepartureWithoutDelayTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelay(12, 0, "F4", 100, null, 1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDestination2AddTrainDepartureWithoutDelayTest() {
    try {
    TrainList trainList = new TrainList();
    trainList.addTrainDepartureWithoutDelay(12, 0, "F4", 100, "", 1);
    } catch (IllegalArgumentException e) {
    System.out.println(e.getMessage());
    }
  }


  @Test
  public void invalidTrackAddTrainDepartureWithoutDelayTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelay(12, 0, "F4", 100, "Trondheim", 100);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrack2AddTrainDepartureWithoutDelayTest() {
    try {
    TrainList trainList = new TrainList();
    trainList.addTrainDepartureWithoutDelay(12, 0, "F4", 100, "Trondheim", 0);
    } catch (IllegalArgumentException e) {
    System.out.println(e.getMessage());
    }
  }


  //Add Train Departure method without track and delay

  @Test
  public void invalidDepartureHourAddTrainDepartureWithoutTrackAndDelayTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelayAndTrack(25, 0, "F4", 100, "Trondheim");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDepartureHour2AddTrainDepartureWithoutTrackAndDelayTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelayAndTrack(-1, 0, "F4", 100, "Trondheim");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDepartureMinuteAddTrainDepartureWithoutTrackAndDelayTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelayAndTrack(12, 61, "F4", 100, "Trondheim");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDepartureMinute2AddTrainDepartureWithoutTrackAndDelayTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelayAndTrack(12, -1, "F4", 100, "Trondheim");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidLineAddTrainDepartureWithoutTrackAndDelayTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelayAndTrack(12, 0, null, 100, "Trondheim");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidLine2AddTrainDepartureWithoutTrackAndDelayTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelayAndTrack(12, 0, "", 100, "Trondheim");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrainNumberAddTrainDepartureWithoutTrackAndDelayTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelayAndTrack(12, 0, "F4", 1000, "Trondheim");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidTrainNumber2AddTrainDepartureWithoutTrackAndDelayTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelayAndTrack(12, 0, "F4", -1, "Trondheim");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDestinationAddTrainDepartureWithoutTrackAndDelayTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelayAndTrack(12, 0, "F4", 100, null);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void invalidDestination2AddTrainDepartureWithoutTrackAndDelayTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.addTrainDepartureWithoutDelayAndTrack(12, 0, "F4", 100, "");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }


  @Test
  public void SearchForTrainDepartureWithLineInvalidLineTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.searchForTrainDeparturesWithLine("");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void searchForTrainDepartureWithLineInvalidLine2Test() {
    try {
      TrainList trainList = new TrainList();
      trainList.searchForTrainDeparturesWithLine(null);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }



  //Find Train With Train Number method

  @Test
  public void searchForTrainDepartureWithTrainNumberInvalidTrainNumberTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.searchForTrainDepartureWithTrainNumber(1000);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void searchForTrainDepartureWithTrainNumberInvalidTrainNumber2Test() {
    try {
      TrainList trainList = new TrainList();
      trainList.searchForTrainDepartureWithTrainNumber(-1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }


  //Find Trains With Destination method

  @Test
  public void searchForTrainDeparturesWithDestinationInvalidDestinationTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.searchForTrainDeparturesWithDestination("");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void searchForTrainDeparturesWithDestinationInvalidDestination2Test() {
    try {
      TrainList trainList = new TrainList();
      trainList.searchForTrainDeparturesWithDestination(null);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }


  @Test
  public void searchForTrainDeparturesWithTrackInvalidTrackTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.searchForTrainDeparturesWithTrack(100);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void searchForTrainDeparturesWithTrackInvalidTrack2Test() {
    try {
      TrainList trainList = new TrainList();
      trainList.searchForTrainDeparturesWithTrack(0);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }


  //Remove Trains Already Departed method

  @Test
  public void removeTrainDeparturesAlreadyDepartedInvalidDepartureHourTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.removeTrainDeparturesAlreadyDeparted(25, 0);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void removeTrainDeparturesAlreadyDepartedInvalidDepartureHour2Test() {
    try {
      TrainList trainList = new TrainList();
      trainList.removeTrainDeparturesAlreadyDeparted(-1, 0);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void removeTrainDeparturesAlreadyDepartedInvalidDepartureMinuteTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.removeTrainDeparturesAlreadyDeparted(12, 61);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void removeTrainDeparturesAlreadyDepartedInvalidDepartureMinute2Test() {
    try {
      TrainList trainList = new TrainList();
      trainList.removeTrainDeparturesAlreadyDeparted(12, -1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void deleteTrainDepartureInvalidTrainNumberTest() {
    try {
      TrainList trainList = new TrainList();
      trainList.deleteTrainDeparture(1000);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  @Test
  public void deleteTrainDepartureInvalidTrainNumber2Test() {
    try {
      TrainList trainList = new TrainList();
      trainList.deleteTrainDeparture(-1);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }
}