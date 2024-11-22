import React, { useState, useCallback } from "react";
import {
  BuildParams,
  Grid,
  MoveWorkerParams,
  PlaceWorkerParams,
  Position,
} from "../types/GameTypes";

interface GameGridProps {
  grid: Grid; // 棋盘的网格状态
  validMoves: Position[]; // 有效的移动位置
  validBuilds: Position[]; // 有效的建造位置
  onMove: (params: MoveWorkerParams) => void; // 移动操作的回调函数
  onBuild: (params: BuildParams) => void; // 建造操作的回调函数
  onPlaceWorker: (params: PlaceWorkerParams) => void; // 放置工人操作的回调函数
}

const GameGrid: React.FC<GameGridProps> = ({
  grid,
  validMoves,
  validBuilds,
  onMove,
  onBuild,
  onPlaceWorker,
}) => {
  // 用于高亮选中的单元格
  const [selectedCell, setSelectedCell] = useState<Position | null>(null);

  // 判断是否为合法移动位置
  const isValidMove = useCallback(
    (row: number, col: number): boolean =>
      validMoves.some((pos) => pos.x === row && pos.y === col),
    [validMoves]
  );

  // 判断是否为合法建造位置
  const isValidBuild = useCallback(
    (row: number, col: number): boolean =>
      validBuilds.some((pos) => pos.x === row && pos.y === col),
    [validBuilds]
  );

  // 处理单元格点击事件
  const handleClick = (rowIndex: number, colIndex: number) => {
    const selectedPosition = { x: rowIndex, y: colIndex };
    setSelectedCell(selectedPosition); // 设置选中状态

    if (isValidMove(rowIndex, colIndex)) {
      onMove({ workerIndex:0, newRow: rowIndex, newCol: colIndex });
    } else if (isValidBuild(rowIndex, colIndex)) {
      onBuild({ workerIndex:0, buildRow: rowIndex, buildCol: colIndex });
    } else {
      onPlaceWorker({ workerIndex:0, row: rowIndex, col: colIndex });
    }
  };

  // 动态生成网格样式
  const gridStyle = {
    display: "grid",
    gridTemplateColumns: `repeat(${grid[0]?.length || 5}, 60px)`,
    gap: "5px", // 控制单元格之间的间隙
  };

  return (
      <div style={gridStyle} className="game-grid">
        {grid.flatMap((row, rowIndex) =>
          row.map((cell, colIndex) => {
            const isSelected =
              selectedCell?.x === rowIndex && selectedCell?.y === colIndex;
            const validMove = isValidMove(rowIndex, colIndex);
            const validBuild = isValidBuild(rowIndex, colIndex);

            // 动态设置单元格样式
            const cellStyle = {
              backgroundColor: validMove
                ? "lightgreen"
                : validBuild
                ? "lightblue"
                : "white",
              border: isSelected ? "2px solid red" : "1px solid black",
              cursor: validMove || validBuild ? "pointer" : "default",
              width: "60px",
              height: "60px",
              display: "flex",
              justifyContent: "center",
              alignItems: "center",
            };

            return (
              <div
                key={`${rowIndex}-${colIndex}`}
                className="grid-cell"
                style={cellStyle}
                onClick={() => handleClick(rowIndex, colIndex)}
              >
                <span>
                {cell.state === "EMPTY"
                  ? ""
                  : cell.state}{" "}
                {cell.height > 0 && `(${cell.height})`} 
              </span>
              </div>
            );
          })
        )}
      </div>
  );
};

export default GameGrid;
