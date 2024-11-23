# Santorini Game

Welcome to the Santorini Game! Follow the instructions below to start and enjoy the game.

---

## **Getting Started**

1. **Start the Backend:**
   - Open a terminal and navigate to the `santorini-game` directory:
     ```bash
     cd santorini-game
     ```
   - Build and run the backend:
     ```bash
     mvn install
     mvn exec:java
     ```

2. **Start the Frontend:**
   - Open another terminal and navigate to the `santorini-frontend` directory:
     ```bash
     cd santorini-frontend
     ```
   - Install dependencies and start the frontend:
     ```bash
     npm install
     npm start
     ```

3. Open your browser and navigate to `http://localhost:3000` to begin the game.

---

## **How to Play**

### **Worker Selection**
- Use the `Worker 0` and `Worker 1` buttons below the grid to select a Worker for actions.

### **Place Worker Phase**
- During the `Place Worker` phase:
  1. Click `Worker 0` or `Worker 1` to select a Worker.
  2. Click on an empty cell on the grid to place the Worker.

### **Move Phase**
- During the `Move` phase:
  - Valid move locations are highlighted in **green**.
  - Select the correct Worker to perform the move. 
  - Example: If `Worker 0` is at `(1,1)` and `Worker 1` is at `(3,3)`, `Worker 1` cannot move to `(0,0)` even if the cell is green.

### **Build Phase**
- During the `Build` phase:
  - Valid build locations are highlighted in **blue**.
  - Select the correct Worker to build at a blue-highlighted cell.

---

## **Tower and Dome Visuals**

- Towers are displayed with increasing shades of gray for different levels:
  - **Level 1 Tower**: Light gray.
  - **Level 2 Tower**: Medium gray.
  - **Level 3 Tower**: Dark gray.
- **Domes** are displayed as a black circular cap on top of towers.

A legend at the bottom of the screen explains these visuals.

---

## **Winning Condition**

- The game ends when a Worker moves to the top of a **Level 3 Tower**. The player controlling that Worker wins.

---

## **Game Features**

- Clear, easy-to-use interface controlled by mouse clicks.
- Dynamic highlights for valid moves and builds.
- Fully functional restart with the "Reset Game" button.

---

Enjoy playing the Santorini Game!
