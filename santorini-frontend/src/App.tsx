import React, { useEffect, useState } from "react";
import GameHeader from "./components/GameHeader";
import GameGrid from "./components/GameGrid";
import ActionPanel from "./components/ActionPanel";
import { fetchGameState } from "./api";
import { GameState } from "./types/GameTypes";

const App: React.FC = () => {
  const [gameState, setGameState] = useState<GameState | null>(null);
  const [loading, setLoading] = useState<boolean>(true);

  useEffect(() => {
    const loadGameState = async () => {
      try {
        const state = await fetchGameState();
        setGameState(state);
      } catch (error) {
        console.error("Failed to fetch game state", error);
      } finally {
        setLoading(false);
      }
    };
    loadGameState();
  }, []);

  const handleGameStateUpdate = (newState: GameState) => {
    setGameState(newState);
  };

  if (loading) {
    return <div>Loading...</div>;
  }

  if (!gameState) {
    return <div>Error loading game state</div>;
  }

  return (
    <div>
      <GameHeader gameState={gameState} />
      <GameGrid gameState={gameState} onAction={handleGameStateUpdate} />
      <ActionPanel gameState={gameState} onAction={handleGameStateUpdate} />
    </div>
  );
};

export default App;
