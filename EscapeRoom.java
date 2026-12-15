/*
* Problem 1: Escape Room
* 
* V1.0
* 10/10/2019
* Copyright(c) 2019 PLTW to present. All rights reserved
*/
import java.util.Scanner;

/**
 * Create an escape room game where the player must navigate
 * to the other side of the screen in the fewest steps, while
 * avoiding obstacles and collecting prizes.
 */
public class EscapeRoom
{

      // describe the game with brief welcome message
      // determine the size (length and width) a player must move to stay within the grid markings
      // Allow game commands:
      //    right, left, up, down: if you try to go off grid or bump into wall, score decreases
      //    jump over 1 space: you cannot jump over walls
      //    if you land on a trap, spring a trap to increase score: you must first check if there is a trap, if none exists, penalty
      //    pick up prize: score increases, if there is no prize, penalty
      //    help: display all possible commands
      //    end: reach the far right wall, score increase, game ends, if game ended without reaching far right wall, penalty
      //    replay: shows number of player steps and resets the board, you or another player can play the same board
      // Note that you must adjust the score with any method that returns a score
      // Optional: create a custom image for your player use the file player.png on disk
    
      /**** provided code:
      // set up the game
      boolean play = true;
      while (play)
      {
        // get user input and call game methods to play 
        play = false;
      }
      */

  public static void main(String[] args) 
  {      
    // welcome message
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");
    
    GameGUI game = new GameGUI();
    game.createBoard();

    // size of move
    int m = 60; 
    // individual player moves
    int px = 0;
    int py = 0; 
    
    int score = 0;

    Scanner in = new Scanner(System.in);
    String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
    "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
    "pickup", "p", "quit", "q", "replay", "help", "?"};
  
    // set up game
    boolean play = true;
  
    while (play)
    {
      /* TODO: get all the commands working */
	  /* Your code here */
     String validInput = UserInput.getValidInput(validCommands);
     game.setTraps(5);
      
     if (validInput.equals("quit") || validInput.equals("q"))
      {
        play = false;
      }
      else if (validInput.equals("replay"))
      {
        game.replay();
      }
      else if (validInput.equals("help") || validInput.equals("?"))
      {
        System.out.println("Valid Commands: " + validCommands);
      }
	// Used the conditional statements to return the replay, quit, or help command in case the player wants to quit or restart the game or they need a list of the valid inputs
    

     if (validInput.equals("right") || validInput.equals("r"))
      {
        game.movePlayer(60, 0);
        game.isTrap(py, score);
        game.springTrap(py, score);
      }
      else if (validInput.equals("left") || validInput.equals("l"))
      {
        game.movePlayer(-60, 0);
        game.isTrap(py, score);
        game.springTrap(py, score);
      }
      else if (validInput.equals("up") || validInput.equals("u"))
      {
        game.movePlayer(0, -60);
        game.isTrap(py, score);
        game.springTrap(py, score);
      }
      else if (validInput.equals("down") || validInput.equals("d"))
      {
        game.movePlayer(0, 60);
        game.isTrap(py, score);
        game.springTrap(py, score);
      }


      if (validInput.equals("pickup") || validInput.equals("p"))
      {
        score += game.pickupPrize();
      }
	// if the player types p in the output it returns that the player picked up a prize

      if (validInput.equals("jump") || validInput.equals("jr"))
      {
        game.movePlayer(120, 0);
        game.isTrap(py, score);
        game.springTrap(py, score);
      }
      else if (validInput.equals("jumpleft") || validInput.equals("jl"))
      {
        game.movePlayer(-120, 0);
        game.isTrap(py, score);
        game.springTrap(py, score);
      }
      else if (validInput.equals("jumpup") || validInput.equals("ju"))
      {
        game.movePlayer(0, -120);
        game.isTrap(py, score);
        game.springTrap(py, score);
      }
      else if (validInput.equals("jumpdown") || validInput.equals("jd"))
      {
        game.movePlayer(0, 120);
        game.isTrap(py, score);
        game.springTrap(py, score);
		// Doubled the game.movePlayer coordinates in order for the user to jump left, right, down, or up in the game GUI
      }            
    }

	// Arnesh created the conditional if-else if-else statements in order to get the command movements working
	// Aarav created the .equals() method in order to compare the movements and return the coordinates of where the character is suppose to move

  

    score += game.endGame();

    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
  }
}
