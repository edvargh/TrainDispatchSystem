package edu.ntnu.stud;

/**
 * This class contains the menu options for the user interface.
 * It is responsible for displaying the menu options to the user.
 * It is used by the UserInterface class.
 *
 * @author Edvard Harbo
 *
 * @version 0.3
 * @since 0.3
 */
public final class MenuPrinter {

  /**
   * Private constructor to prevent instantiation.
   */
  private MenuPrinter() {}

  /**
   * Prints the main menu.
   */
  public static void printMainMenu() {
    System.out.println("""
        
        Please choose an option from the menu below:
        1. Print the train list sorted by departure time
        2. Add a train departure to the list
        3. Assign a track to a train departure
        4. Add delay to a train departure
        5. Search for train departures
        6. Sort the list of train departures
        7. Update the current time
        8. Delete a train departure from the list
        9. Exit the program
        """);
  }

  /**
   * Prints the search menu.
   */
  public static void printSearchMenu() {
    System.out.println("""
          
        Please choose an option from the menu below:
        1. Search for train departures with line
        2. Search for train departure with train number
        3. Search for train departures with destination
        4. Search for train departures with track
        0. Back to main menu
        """);
  }

  /**
   * Prints the sort menu.
   */
  public static void printSortMenu() {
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