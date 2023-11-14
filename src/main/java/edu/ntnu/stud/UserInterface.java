package edu.ntnu.stud;

import java.util.Scanner;

public class UserInterface {
  private TrainList trainList;
  public void init() {
    TrainList trainList = new TrainList();
    trainList.addTrainDeparture(12, 0, "F4", 100, "Trondheim", 1, 0, 5);
    trainList.addTrainDeparture(13, 5, "L2", 101, "Bergen", 2, 0, 10);
    trainList.addTrainDeparture(14, 0, "L2", 102, "Ål", 3, 0, 15);
  }
  public void start() {
    System.out.println("Welcome to the Train Dispatch App!" + "\n");

    while (true) {
      showMenu();
    }
  }

  public void showMenu() {
    System.out.println("Please choose an option from the menu below:" + "\n"
        + "1. Print list of trains" + "\n"
        + "2. Add train departure" + "\n"
        + "3. Assign track to a train departure" + "\n"
        + "4. Add delay to a train departure" + "\n"
        + "5. Find train with train number" + "\n"
        + "6. Find trains with destination" + "\n"
        + "7. Update current time" + "\n"
        + "8. Exit the program" + "\n");
    Scanner sc = new Scanner(System.in);
    int choice = sc.nextInt();

    switch (choice) {
      case 1:

    }
  }
}
