# Snake Game

A classic Snake game written in Java with Swing. Steer the snake around the board, eat the food to grow, and avoid the walls of blue obstacles.

<!-- Add a screenshot here once you have one:
![Gameplay screenshot](docs/screenshot.png)
-->

## Features

- Grid-based board (50 x 30 cells, 20 px each)
- The snake grows by one cell every time it eats food
- Food appears at a random free position (never on the snake or an obstacle)
- Two horizontal walls of obstacles in the middle of the board
- Screen wrap-around: leaving one edge brings the snake back on the opposite side
- Game over when the snake hits an obstacle

## Controls

| Key | Action |
| --- | --- |
| Up arrow | Move up |
| Down arrow | Move down |
| Left arrow | Move left |
| Right arrow | Move right |

The snake cannot reverse directly (for example, it cannot go left while moving right).

## Colors

| Element | Color |
| --- | --- |
| Head | Red |
| Body | Green |
| Obstacles | Blue |
| Food | Yellow |
| Board | Black |

## Requirements

- Java Development Kit (JDK) 8 or newer

## Getting Started

### Run in Eclipse

1. Clone the repository:
   ```bash
   git clone https://github.com/mouad-rgb/SnakeGame.git
   ```
2. In Eclipse, choose **File > Import > General > Existing Projects into Workspace** and select the cloned folder.
3. If the project contains a `module-info.java` file, delete it (the game only needs the standard Java libraries).
4. Right-click `Snake.java` and choose **Run As > Java Application**.

### Run from the terminal

From the project root:

```bash
javac -d bin src/snakeGame/*.java
java -cp bin snakeGame.Snake
```

## Project Structure

```
SnakeGame/
└── src/
    └── snakeGame/
        ├── Snake.java      # Game window, game loop, drawing, input and rules
        ├── Cellule.java    # A single grid cell (x, y position and color)
        └── Direction.java  # Enum of the four directions: haut, bas, gauche, droit
```

## How It Works

- The board is a grid of cells. Every element (snake segment, obstacle, food) is a `Cellule` with grid coordinates and a color.
- A Swing `Timer` calls `move()` every 300 ms, then repaints the panel.
- To move, the snake reuses its last cell as the new body segment behind the head, then moves the head one step in the current direction.
- When the head reaches the food, a new segment is added and new food is generated.
- When the head touches an obstacle, the timer stops and "Game Over" is printed to the console.

## Possible Improvements

- Game over when the snake bites itself
- On-screen score and "Game Over" message
- Restart without relaunching the program
- Speed that increases as the snake grows
- Pause key

## Author

[mouad-rgb](https://github.com/mouad-rgb)
