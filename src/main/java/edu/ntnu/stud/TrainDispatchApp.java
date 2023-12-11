package edu.ntnu.stud;

/**
 * This is the main class for the train dispatch application.
 * It is responsible for starting the application.
 */
public class TrainDispatchApp {

  /**
   * The main method for the train dispatch application.
   */
  public static void main(String[] args) {
    UserInterface ui = new UserInterface();
    ui.init();
    ui.start();
  }
}
