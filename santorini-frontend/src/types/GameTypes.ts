// 单元格状态类型
export type CellState = "EMPTY" | "WORKER_A" | "WORKER_B" | "TOWER" | "DOME";

// 单个网格单元格的类型
export interface Cell {
  x: number;           // 单元格的行索引
  y: number;           // 单元格的列索引
  state: CellState;    // 单元格的状态
  height: number;      // 塔的高度
}

// 网格类型
export type Grid = Cell[][];

// 表示有效的移动或建造位置
export interface Position {
  x: number; // 行索引
  y: number; // 列索引
}

// 游戏状态类型
export interface GameState {
  grid: Grid;                 // 当前网格状态
  currentPlayer: "A" | "B";   // 当前玩家 ("A" 或 "B")
  validMoves: Position[];     // 有效的移动位置
  validBuilds: Position[];    // 有效的建造位置
  winner: "A" | "B" | null;   // 胜利者 (null 表示游戏尚未结束)
  currentAction: "move" | "build" | "place-worker";
}

// 放置工人请求参数
export interface PlaceWorkerParams {
  workerIndex: number; // 工人的索引
  row: number;         // 行索引
  col: number;         // 列索引
}

// 移动工人请求参数
export interface MoveWorkerParams {
  workerIndex: number; // 工人的索引
  newRow: number;      // 移动目标的行
  newCol: number;      // 移动目标的列
}

// 建造请求参数
export interface BuildParams {
  workerIndex: number; // 工人的索引
  buildRow: number;    // 建造目标的行
  buildCol: number;    // 建造目标的列
}
