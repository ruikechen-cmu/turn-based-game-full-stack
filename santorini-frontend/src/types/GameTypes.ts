export type CellState = "EMPTY" | "WORKER_A" | "WORKER_B" | "TOWER" | "DOME";

export type WorkerId = "worker1" | "worker2"; // 新增 WorkerId 类型

export type Player = "A" | "B";

export interface Position {
  x: number;
  y: number;
}

export interface Cell {
  x: number;
  y: number;
  state: CellState;
  height: 0 | 1 | 2 | 3;
}

export interface GameState {
  grid: Cell[][];
  currentPlayer: Player;
  validMoves: Position[];
  validBuilds: Position[];
  winner: null | Player;
}
