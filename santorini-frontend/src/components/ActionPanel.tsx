import React from "react";
import { makeMove, buildTower, resetGame } from "../api";

interface Props {
  gameState: any;
  onAction: (newState: any) => void;
}

const ActionPanel: React.FC<Props> = ({ gameState, onAction }) => {
  const handleMove = async () => {
    const newState = await makeMove("worker1", { x: 1, y: 2 });
    onAction(newState);
  };

  const handleBuild = async () => {
    const newState = await buildTower("worker1", { x: 1, y: 3 });
    onAction(newState);
  };

  const handleReset = async () => {
    const newState = await resetGame();
    onAction(newState);
  };

  return (
    <div className="action-panel">
      <button onClick={handleMove}>Move</button>
      <button onClick={handleBuild}>Build</button>
      <button onClick={handleReset}>Reset</button>
    </div>
  );
};

export default ActionPanel;
