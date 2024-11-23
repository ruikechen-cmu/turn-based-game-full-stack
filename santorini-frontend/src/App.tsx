import React, { useState, useEffect } from "react";
import { fetchGameState, placeWorker, moveWorker, buildTower, resetGame } from "./api";
import { GameState, PlaceWorkerParams, MoveWorkerParams, BuildParams } from "./types/GameTypes";
import GameGrid from "./components/GameGrid";
import ActionPanel from "./components/ActionPanel";
import GameHeader from "./components/GameHeader";
import Legend from "./Legend";
import './App.css'; // 导入全局样式

const App: React.FC = () => {
  // 全局状态：游戏状态、加载状态、错误消息
  const [gameState, setGameState] = useState<GameState | null>(null);
  const [loading, setLoading] = useState<boolean>(true);
  const [error, setError] = useState<string | null>(null);
  const [workerIndex, setWorkerIndex] = useState<number>(0);

  // 获取初始游戏状态
  useEffect(() => {
    loadGameState();
  }, []);

  const loadGameState = async () => {
    setLoading(true);
    try {
      const state = await fetchGameState();
      console.log("Game State Grid:", state.grid);
      setGameState(state);
    } catch (err) {
      setError("Failed to load game state. Please try again.");
      console.error(err);
    } finally {
      setLoading(false);
    }
  }

  // 更新 Worker Index
  const handleWorkerIndexChange = (index: number) => {
    if (index >= 0 && index <= 1) {
      setWorkerIndex(index);
    } else {
      setError("Worker Index must be 0 or 1.");
    }
  };

  // 放置工人
  const handlePlaceWorker = async (params: PlaceWorkerParams) => {
    try {
      const state = await placeWorker(params);
      setGameState(state);
    } catch (err) {
      setError("Failed to place worker. Please try again.");
      console.error(err);
    }
  };

  // 移动工人
  const handleMoveWorker = async (params: MoveWorkerParams) => {
    try {
      const state = await moveWorker(params);
      setGameState(state);
    } catch (err) {
      setError("Failed to move worker. Please try again.");
      console.error(err);
    }
  };

  // 建造塔
  const handleBuildTower = async (params: BuildParams) => {
    try {
      const state = await buildTower(params);
      setGameState(state);
    } catch (err) {
      setError("Failed to build tower. Please try again.");
      console.error(err);
    }
  };

  // 重置游戏
  const handleResetGame = async () => {
    try {
      const state = await resetGame();
      setGameState(state);
    } catch (err) {
      setError("Failed to reset game. Please try again.");
      console.error(err);
    }
  };

  // 如果加载中，显示加载状态
  if (loading) return <div>Loading...</div>;

  // 如果有错误，显示错误信息
  if (error) return <div>Error: {error}</div>;

  // 如果没有游戏状态，显示提示
  if (!gameState) return <div>No game state available.</div>;

  return (
    <div className="app">
      <GameHeader currentPlayer={gameState.currentPlayer} winner={gameState.winner} />
      <GameGrid
        grid={gameState.grid}
        validMoves={gameState.validMoves}
        validBuilds={gameState.validBuilds}
        currentAction={gameState.currentAction}
        onMove={(params) => handleMoveWorker({ ...params, workerIndex })}
        onBuild={(params) => handleBuildTower({ ...params, workerIndex })}
        onPlaceWorker={(params) => handlePlaceWorker({ ...params, workerIndex })}
      />
      <div className="legend-container">
        <Legend />
      </div>
      <ActionPanel 
        onReset={handleResetGame}
        nextAction={gameState.currentAction}
        onWorkerIndexChange={handleWorkerIndexChange}
        currentWorkerIndex={workerIndex}
      />
    </div>
  );
};

export default App;
