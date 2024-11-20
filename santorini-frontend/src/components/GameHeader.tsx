import React from "react";
import { GameState } from "../types/GameTypes";

interface Props {
  gameState: GameState | null;
}

const GameHeader: React.FC<Props> = ({ gameState }) => {
  if (!gameState) {
    return (
      <div className="loading">
        <p>Loading game state... Please wait!</p>
      </div>
    );
  }

  return (
    <header className="game-header">
      <h1 className="game-title">Santorini Game</h1>
      <p>Current Player: {gameState.currentPlayer}</p>
      {gameState.winner && <p>Winner: {gameState.winner}</p>}
    </header>
  );
};

export default GameHeader;
