import React from "react";

interface GameHeaderProps {
  currentPlayer: "A" | "B";
  winner: "A" | "B" | null;
  nextAction?: "move" | "build" | "place"; // 可选，表示游戏的下一步
}

const GameHeader: React.FC<GameHeaderProps> = ({ currentPlayer, winner, nextAction }) => {
  return (
    <div className="game-header">
      {winner ? (
        <h1>Winner: Player {winner}</h1>
      ) : (
        <>
          <h1>Current Player: Player {currentPlayer}</h1>
          {nextAction && <h2>Next Action: {nextAction.toUpperCase()}</h2>}
        </>
      )}
    </div>
  );
};

export default GameHeader;
