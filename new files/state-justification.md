# Justification for Handling State

Below, describe where you stored each of the following states and justify your answers with design principles/goals/heuristics/patterns. Discuss the alternatives and trade-offs you considered during your design process.

## Players
### Store in: Game
### Justification:
Storing players in the `Game` class ensures that all players involved in the game are centrally managed, and their state is easily accessible. This adheres to the design principle of high cohesion, where the `Game` class is responsible for managing all global aspects of the game, including the players.

### Alternatives:
Storing players in `Grid`: This would break the separation of concerns since the grid is focused on worker movements and board states, not player management.

### Trade-offs:
Storing players in `Game` keeps the design simple and ensures direct management of players without introducing unnecessary complexity. A separate manager would add redundancy without significant benefits.

## Current Player
### Store in: Game
### Justification:
The current player represents whose turn it is, and managing this state in `Game` allows for easier control over turn-based logic. This adheres to the low coupling principle, as the `Game` class is responsible for controlling the flow of turns.

### Alternatives:
Storing in `Player`: This would require each player to manage whether they are the current player, which complicates logic unnecessarily.

### Trade-offs:
Storing the current player in `Game` simplifies the turn logic and avoids scattering responsibilities across multiple objects. A separate class for managing turns would add unnecessary layers of abstraction.

## Worker Locations
### Store in: Worker and Grid
### Justification:
- **Worker**: Each `Worker` object stores its own location as part of its state, as the worker needs to know where it is on the grid. This follows the encapsulation principle, as the `Worker` should be responsible for its own data.
- **Grid**: The `Grid` (specifically, `Cell` objects within the grid) tracks which locations on the board are occupied by workers. This is necessary for validating moves and ensuring workers adhere to movement rules. This separation ensures that worker state and grid state are properly decoupled.

### Alternatives:
Storing worker locations only in `Worker`: This would complicate board-related operations, such as checking whether a cell is occupied, since the `Grid` would no longer directly manage which cells are occupied.

### Trade-offs:
Storing worker locations in both `Worker` and `Grid` keeps a balance of responsibility. Workers track their own positions, while the `Grid` manages the overall board state and ensures movements are valid.

## Towers
### Store in: Cells (inside Grid)
### Justification:
Towers are built on specific cells, so it makes sense for each `Cell` to store the height of the tower on that cell. Following the cohesion principle, each `Cell` encapsulates all the information relevant to its state.

### Alternatives:
Storing towers in `Grid`: This centralizes tower management but makes it harder to handle operations like building and checking height, as towers aren't directly tied to their specific cells.

### Trade-offs:
Storing towers in `Cell` adheres to encapsulation by keeping each cell’s information together, ensuring that tower-building logic is localized.

## Winner
### Store in: Game
### Justification:
The winner is part of the global game state, and it makes sense for the `Game` class to store this information, ensuring that the outcome of the game is stored in a single, authoritative place.

### Alternatives:
Storing in `Player`: This would make determining the winner more complex, as multiple players would need to track their own win state. It also breaks the single responsibility principle, as the `Player` class should only be concerned with player-specific actions.

### Trade-offs:
By storing the winner in the `Game` class, the design remains simple and straightforward. A separate victory manager would introduce more complexity without significant benefits.

## Design Goals/Principles/Heuristics Considered
- **High Cohesion and Low Coupling**: Each class should be focused on a single, well-defined purpose. This ensures that the system is modular and maintainable.
- **Encapsulation**: Objects should manage their own state, exposing only what is necessary to interact with other objects. This helps in keeping state management localized and easy to understand.

## Alternatives Considered and Analysis of Trade-offs
- **Centralized Management**: Centralizing state in a few core objects was considered. While this simplifies object relationships, it risks creating over-complicated classes with too many responsibilities, violating cohesion.
- **Decentralized Management**: Distributing state across more classes was also considered. While this would reduce the size of each class, it adds more complexity to the system and introduces additional interdependencies between classes.
