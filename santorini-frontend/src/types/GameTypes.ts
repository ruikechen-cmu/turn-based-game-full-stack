export type CellState = "EMPTY" | "WORKER_A" | "WORKER_B" | "TOWER" | "DOME";

export interface Cell {
  x: number;
  y: number;
  state: CellState;
  height: number;
}

export interface GameState {
  grid: Cell[][];
  currentPlayer: "A" | "B";
  validMoves: { x: number; y: number }[];
  validBuilds: { x: number; y: number }[];
  winner: null | "A" | "B";
}
