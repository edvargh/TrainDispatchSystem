package edu.ntnu.stud;

public class UserInterface {
  private TrainList trainList = new TrainList();
  public void init() {
    TrainList trainList = new TrainList();
  }
  public void start() {
    trainList.addTrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 0, 5);
    trainList.addTrainDeparture(13, 5, "L2", 101, "Bergen", 2, 0, 10);
    trainList.addTrainDeparture(14, 0, "L2", 102, "Ål", 3, 0, 15);
    trainList.printTrainList();
  }
}
