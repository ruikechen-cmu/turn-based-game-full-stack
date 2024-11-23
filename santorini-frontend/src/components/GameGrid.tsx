import React, { useCallback } from "react";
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
  currentAction: "place-worker" | "move" | "build"; // 当前操作
  onMove: (params: MoveWorkerParams) => void; // 移动操作的回调函数
  onBuild: (params: BuildParams) => void; // 建造操作的回调函数
  onPlaceWorker: (params: PlaceWorkerParams) => void; // 放置工人操作的回调函数
}

const GameGrid: React.FC<GameGridProps> = ({
  grid,
  validMoves,
  validBuilds,
  currentAction,
  onMove,
  onBuild,
  onPlaceWorker,
}) => {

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

  const handleClick = (rowIndex: number, colIndex: number) => {
    if (currentAction === "place-worker") {
      onPlaceWorker({ workerIndex: 0, row: rowIndex, col: colIndex });
    } else {
      if (isValidMove(rowIndex, colIndex)) {
        onMove({ workerIndex: 0, newRow: rowIndex, newCol: colIndex });
      } else if (isValidBuild(rowIndex, colIndex)) {
        onBuild({ workerIndex: 0, buildRow: rowIndex, buildCol: colIndex });
      }
    }
  };

  // 动态生成网格样式
  const gridStyle = {
    display: "grid",
    gridTemplateColumns: `repeat(${grid[0]?.length || 5}, 60px)`,
    gap: "5px",
  };

  return (
    <div style={gridStyle} className="game-grid">
      {grid.flatMap((row, rowIndex) =>
        row.map((cell, colIndex) => {
          const validMove = isValidMove(rowIndex, colIndex);
          const validBuild = isValidBuild(rowIndex, colIndex);

          const cellStyle: React.CSSProperties = {
            backgroundColor: validMove
              ? "lightgreen"
              : validBuild
              ? "lightblue"
              : "white",
            border: "1px solid black",
            cursor: validMove || validBuild ? "pointer" : "default",
            width: "60px",
            height: "60px",
            display: "flex",
            justifyContent: "center",
            alignItems: "center",
            position: "relative",
          };

          return (
            <div
              key={`${rowIndex}-${colIndex}`}
              className="grid-cell"
              style={cellStyle}
              onClick={() => handleClick(rowIndex, colIndex)}
            >
              {/* Worker */}
              {cell.state.startsWith("WORKER") && (
                <div
                  className="worker"
                  style={{
                    backgroundColor: cell.state.includes("A") ? "red" : "blue",
                    color: "white",
                    width: "40px",
                    height: "40px",
                    borderRadius: "50%",
                    display: "flex",
                    justifyContent: "center",
                    alignItems: "center",
                    cursor: "pointer",
                    zIndex: 2,
                  }}
                >
                  {cell.state.split("_")[1] + cell.state.split("_")[2]}
                </div>
              )}

              {/* Tower */}
              {cell.height > 0 && (
                <div
                  className="tower"
                  style={{
                    position: "absolute",
                    width: "80%",
                    height: "80%",
                    backgroundColor:
                      cell.height === 1
                        ? "#d3d3d3"
                        : cell.height === 2
                        ? "#a9a9a9"
                        : "#696969",
                    borderRadius: "4px",
                    zIndex: 1,
                  }}
                />
              )}

              {/* Dome */}
              {cell.state === "DOME" && (
                <div
                  className="dome"
                  style={{
                    position: "absolute",
                    width: "40px",
                    height: "40px",
                    backgroundColor: "black",
                    borderRadius: "50%",
                    zIndex: 2,
                  }}
                />
              )}
            </div>
          );
        })
      )}
    </div>
  );
};

export default GameGrid;
