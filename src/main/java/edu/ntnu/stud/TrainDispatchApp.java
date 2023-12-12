package edu.ntnu.stud;

/**
 * This is the main class for the train dispatch application.
 * It is responsible for starting the application.
 *
 * @author Edvard Harbo
 *
 * @version 1.0
 * @since 0.1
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
