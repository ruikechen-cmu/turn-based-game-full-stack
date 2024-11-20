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

    // 示例逻辑：检查是否是有效移动
    if (gameState.validMoves.some(move => move.x === x && move.y === y)) {
      console.log(`Valid move at (${x}, ${y})`);
      // 更新游戏状态
      onAction({
        ...gameState,
        currentPlayer: gameState.currentPlayer === "A" ? "B" : "A",
      });
    } else {
      console.log("Invalid move");
    }
  };

  return (
    <div
      style={{
        display: "grid",
        gridTemplateColumns: `repeat(${gameState.grid[0]?.length || 5}, 60px)`,
      }}
    >
      {gameState.grid.map((row, rowIndex) =>
        row.map((cell, colIndex) => (
          <button
            key={`${rowIndex}-${colIndex}`}
            onClick={() => handleCellClick(rowIndex, colIndex)}
            style={{
              backgroundColor:
                cell.state === "EMPTY"
                  ? "white"
                  : cell.state === "WORKER_A"
                  ? "blue"
                  : cell.state === "WORKER_B"
                  ? "red"
                  : "gray",
              color: "black",
              border: "1px solid black",
              width: "60px",
              height: "60px",
            }}
            disabled={cell.state === "DOME"} // Dome 状态不可点击
          >
            {cell.state}
          </button>
        ))
      )}
    </div>
  );
};

export default GameGrid;
