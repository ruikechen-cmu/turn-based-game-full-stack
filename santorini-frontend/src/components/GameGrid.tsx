import React from "react";
import { GameState, CellState } from "../types/GameTypes";

interface Props {
  gameState: GameState | null;
  onAction: (newState: GameState) => void;
}

const GameGrid: React.FC<Props> = ({ gameState, onAction }) => {
  if (!gameState) return <p>Loading...</p>;

  if (!gameState.grid || gameState.grid.length === 0) {
    return <p>Grid is loading or empty...</p>;
  }
  
  const handleCellClick = (x: number, y: number) => {
    console.log(`Clicked on cell (${x}, ${y})`);

    // 检查是否为有效移动
    const isValidMove = gameState.validMoves.some(
      (move) => move.x === x && move.y === y
    );

    if (isValidMove) {
      console.log(`Valid move at (${x}, ${y})`);
      // 示例：传递新状态或触发后端更新逻辑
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
        gap: "5px", // 增加按钮间距
      }}
    >
      {gameState.grid.map((row, rowIndex) =>
        row.map((cell, colIndex) => (
          <button
            key={`${rowIndex}-${colIndex}`}
            onClick={() => handleCellClick(rowIndex, colIndex)}
            style={{
              backgroundColor: getCellBackgroundColor(cell.state),
              color: "black",
              border: "1px solid black",
              width: "60px",
              height: "60px",
              cursor: cell.state === "DOME" ? "not-allowed" : "pointer",
            }}
            disabled={cell.state === "DOME"} // Dome 状态不可点击
          >
            {renderCellText(cell.state)}
          </button>
        ))
      )}
    </div>
  );
};

// 动态获取单元格背景颜色
const getCellBackgroundColor = (state: CellState): string => {
  switch (state) {
    case "EMPTY":
      return "white";
    case "WORKER_A":
      return "blue";
    case "WORKER_B":
      return "red";
    case "TOWER":
      return "gray";
    case "DOME":
      return "darkgray";
    default:
      return "white";
  }
};

// 渲染单元格文字内容
const renderCellText = (state: CellState): string => {
  switch (state) {
    case "EMPTY":
      return "";
    case "WORKER_A":
      return "A";
    case "WORKER_B":
      return "B";
    case "TOWER":
      return "T";
    case "DOME":
      return "D";
    default:
      return "";
  }
};

export default GameGrid;
