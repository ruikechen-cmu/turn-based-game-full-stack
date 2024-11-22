import React, { useState } from "react";

interface ActionPanelProps {
  onReset: () => void;                 // 重置游戏
  onSkipAction?: () => void;           // 跳过当前动作（可选）
  nextAction?: "move" | "build" | "place-worker"; // 下一步动作（可选）
  onWorkerIndexChange: (index: number) => void;
}

const ActionPanel: React.FC<ActionPanelProps> = ({ 
  onReset, 
  onSkipAction, 
  nextAction,
  onWorkerIndexChange,
}) => {
  const [workerIndex, setWorkerIndex] = useState(0);

  // 当用户更改 Worker Index 时调用
  const handleWorkerIndexChange = (event: React.ChangeEvent<HTMLInputElement>) => {
    const index = parseInt(event.target.value, 10);
    if (index >= 0 && index <= 1) { // 限制输入范围在 0 和 1
      setWorkerIndex(index);
      onWorkerIndexChange(index); // 通知父组件更新
    }
  };

  return (
    <div className="action-panel">
      <h2>Actions</h2>
      {nextAction && <p>Next Action: {nextAction.toUpperCase()}</p>}

      <div className="worker-index-input">
        <label htmlFor="worker-index">Select Worker Index:</label>
        <input
          type="number"
          id="worker-index"
          min="0"
          max="1"
          value={workerIndex}
          onChange={handleWorkerIndexChange}
        />
      </div>
      
      <button onClick={onReset} className="reset-button">
        Reset Game
      </button>

      {onSkipAction && (
        <button onClick={onSkipAction} className="skip-button">
          Skip Action
        </button>
      )}
    </div>
  );
};

export default ActionPanel;
