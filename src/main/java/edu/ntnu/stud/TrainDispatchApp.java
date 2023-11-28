package edu.ntnu.stud;

/**
 * This is the main class for the train dispatch application.
 * It is responsible for starting the application.
 */
public class TrainDispatchApp {
  // TODO: Fill in the main method and any other methods you need.

  /**
   * The main method for the train dispatch application.
   */
  public static void main(String[] args) {
    UserInterface ui = new UserInterface();
    ui.init();
    ui.start();
  }
}
