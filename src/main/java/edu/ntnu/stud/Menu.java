package edu.ntnu.stud;

public class Menu {

  private Menu() {}

  protected static void printMainMenu() {
    System.out.println("""
        
        Please choose an option from the menu below:
        1. Print list of trains
        2. Add train departure
        3. Assign track to a train departure
        4. Add delay to a train departure
        5. Search for train departures
        6. Sort list of train departures
        7. Update current time
        8. Delete train
        0. Exit the program
        """);
  }

  protected static void printSearchMenu() {
    System.out.println("""
          
        Please choose an option from the menu below:
        1. Search for train departures with line
        2. Search for train departure with train number
        3. Search for train departures with destination
        4. Search for train departures with track
        0. Back to main menu
        """);
  }

  protected static void printSortMenu() {
    System.out.println("""
          
        Please choose an option from the menu below:
        1. Sort by departure time
        2. Sort by line
        3. Sort by train number
        4. Sort by destination
        5. Sort by track
        0. Back to main menu
        """);
  }
}