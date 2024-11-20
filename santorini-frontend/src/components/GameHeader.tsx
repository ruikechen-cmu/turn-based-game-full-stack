import React from "react";
import { GameState } from "../types/GameTypes";

interface Props {
  gameState: GameState | null;
}

const GameHeader: React.FC<Props> = ({ gameState }) => {
  if (!gameState) return <p>Loading...</p>;

  return (
    <div>
      <h1>Santorini Game</h1>
      <p>Current Player: {gameState.currentPlayer}</p>
      {gameState.winner && <p>Winner: {gameState.winner}</p>}
    </div>
  );
};

export default GameHeader;
