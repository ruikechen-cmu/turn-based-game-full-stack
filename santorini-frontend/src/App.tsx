import React, { useEffect, useState } from "react";
import GameHeader from "./components/GameHeader";
import GameGrid from "./components/GameGrid";
import ActionPanel from "./components/ActionPanel";
import { fetchGameState } from "./api";
import { GameState } from "./types/GameTypes"; // 引入类型

const App: React.FC = () => {
  // 为 gameState 添加类型注解
  const [gameState, setGameState] = useState<GameState | null>(null);

  useEffect(() => {
    const loadGameState = async () => {
      const state = await fetchGameState(); // 假设 fetchGameState 返回 GameState 类型
      setGameState(state);
    };
    loadGameState();
  }, []);

  return (
    <div>
      <GameHeader gameState={gameState} />
      <GameGrid gameState={gameState} onAction={setGameState} />
      <ActionPanel gameState={gameState} onAction={setGameState} />
    </div>
  );
};

export default App;
