import React from "react";

interface ActionPanelProps {
  onReset: () => void;                 // 重置游戏
  nextAction?: "move" | "build" | "place-worker"; // 下一步动作（可选）
  onWorkerIndexChange: (index: number) => void;
  currentWorkerIndex: number;
}

const ActionPanel: React.FC<ActionPanelProps> = ({ 
  onReset, 
  nextAction,
  onWorkerIndexChange,
  currentWorkerIndex,
}) => {

  return (
    <div className="action-panel">
      <h2>Actions</h2>
      {nextAction && <p>Next Action: {nextAction.toUpperCase()}</p>}

      <div className="buttons-row">
        <button
          className={`worker-button ${currentWorkerIndex === 0 ? "active" : ""}`}
          onClick={() => onWorkerIndexChange(0)}
        >
          Worker 0
        </button>
        <button
          className={`worker-button ${currentWorkerIndex === 1 ? "active" : ""}`}
          onClick={() => onWorkerIndexChange(1)}
        >
          Worker 1
        </button>
        <button onClick={onReset} className="reset-button">
          Reset Game
        </button>
      </div>
    </div>
  );
};

export default ActionPanel;
