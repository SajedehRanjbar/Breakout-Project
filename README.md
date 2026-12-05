# Breakout Game
## About the Project
This project is a simple implementation of the classic Breakout game, developed in Java as a university assignment.
The goal of the game is to control a paddle, bounce the ball, and destroy all the bricks without letting the ball fall below the paddle. The player starts with three lives and earns points by destroying bricks.
## Technologies Used
- Java 11
- Java Swing and ACM Graphics Library
- IntelliJ IDEA
## How to Run
1. Make sure Java 11 or a compatible JDK is installed.
2. Make sure the ACM library (`acm.jar`) is added to the project classpath.
3. Open the project in IntelliJ IDEA.
4. Run the `Main` class to start the game.
## Controls
- Left Arrow: Move the paddle to the left.
- Right Arrow: Move the paddle to the right.
- Space: Start the game.
- P: Pause or resume the game.
- R: Restart the game.
## Project Structure
The project follows a simple separation of responsibilities:
- `Main`: Initializes the game and handles keyboard events.
- `GameEngine`: Controls the game loop, updates the game, and handles collisions and game states.
- `BreakoutCanvas`: Displays the game objects and the user interface.
- `Paddle`: Represents the player's paddle.
- `Ball`: Represents the ball and handles its movement and bouncing behavior.
- `Brick`: Represents an individual brick.
- `BrickManager`: Creates and manages the brick grid.
- `GameState`: Defines the possible states of the game.
- `HighScoreStorage`: Defines the interface for storing the highest score.
- `InMemoryScoreStorage`: Stores the highest score in memory during the game session.
- `GameConstants`: Stores game configuration constants.
## Game Features
- Paddle movement with keyboard controls.
- Ball movement and wall bouncing.
- Angled ball bouncing based on the paddle hit position.
- Brick collision detection and destruction.
- Score tracking and high-score management.
- Three lives for the player.
- Pause, resume, restart, victory, and game-over states.
## High Score
The current implementation uses in-memory storage for the high score. The high score is preserved when the game is restarted, but it is reset when the application is closed.
## Author
Sajedeh Ranjbar