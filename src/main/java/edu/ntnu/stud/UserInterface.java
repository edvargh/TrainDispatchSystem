package edu.ntnu.stud;

public class UserInterface {
    public void start() {
        TrainDeparture train1 = new TrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 0, 5);
        TrainDeparture train2 = new TrainDeparture(13, 5, "L2", 101, "Bergen", 2, 0, 10);
        TrainDeparture train3 = new TrainDeparture(14, 0, "L2", 102, "Ål", 3, 0, 15);
        System.out.println(train1);
        System.out.println(train2);
        System.out.println(train3);
    }

    public void init() {

    }
}
