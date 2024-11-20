import React from "react";
import { GameState } from "../types/GameTypes";

interface Props {
  gameState: GameState | null;
  onAction: (newState: GameState) => void;
}

const GameGrid: React.FC<Props> = ({ gameState, onAction }) => {
  if (!gameState) return <p>Loading...</p>;

  const handleCellClick = (x: number, y: number) => {
    console.log(`Clicked on cell (${x}, ${y})`);
    // 在这里触发动作
  };

  return (
    <div style={{ display: "grid", gridTemplateColumns: "repeat(5, 60px)" }}>
      {gameState.grid.map((row, rowIndex) =>
        row.map((cell, colIndex) => (
          <button
            key={`${rowIndex}-${colIndex}`}
            onClick={() => handleCellClick(rowIndex, colIndex)}
          >
            {cell.state}
          </button>
        ))
      )}
    </div>
  );
};

export default GameGrid;
