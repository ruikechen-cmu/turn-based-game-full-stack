import axios from "axios";
import { GameState, PlaceWorkerParams, MoveWorkerParams, BuildParams } from "./types/GameTypes";

// 后端 API 的基础 URL
const BASE_URL = "http://localhost:8080";

// 获取当前游戏状态
export const fetchGameState = async (): Promise<GameState> => {
  try {
    const response = await axios.get<GameState>(`${BASE_URL}/game-state`);
    return response.data;
  } catch (error) {
    console.error("Error fetching game state:", error);
    throw new Error("Failed to fetch game state");
  }
};

// 放置工人
export const placeWorker = async (params: PlaceWorkerParams): Promise<GameState> => {
  try {
    const response = await axios.get<GameState>(`${BASE_URL}/place-worker`, {
      params: {
        workerIndex: params.workerIndex,
        row: params.row,
        col: params.col,
      },
    });
    return response.data;
  } catch (error) {
    console.error("Error placing worker:", error);
    throw new Error("Failed to place worker");
  }
};

// 移动工人
export const moveWorker = async (params: MoveWorkerParams): Promise<GameState> => {
  try {
    const response = await axios.get<GameState>(`${BASE_URL}/move`, {
      params: {
        workerIndex: params.workerIndex,
        newRow: params.newRow,
        newCol: params.newCol,
      },
    });
    return response.data;
  } catch (error) {
    console.error("Error moving worker:", error);
    throw new Error("Failed to move worker");
  }
};

// 建造塔
export const buildTower = async (params: BuildParams): Promise<GameState> => {
  try {
    const response = await axios.get<GameState>(`${BASE_URL}/build`, {
      params: {
        workerIndex: params.workerIndex,
        buildRow: params.buildRow,
        buildCol: params.buildCol,
      },
    });
    return response.data;
  } catch (error) {
    console.error("Error building tower:", error);
    throw new Error("Failed to build tower");
  }
};

// 重置游戏
export const resetGame = async (): Promise<GameState> => {
  try {
    const response = await axios.get<GameState>(`${BASE_URL}/reset`);
    return response.data;
  } catch (error) {
    console.error("Error resetting game:", error);
    throw new Error("Failed to reset game");
  }
};
