import axios from "axios";
import { GameState, Position, WorkerId } from "./types/GameTypes";

const API_URL = process.env.REACT_APP_API_URL || "http://localhost:8080";

const handleApiError = (error: any) => {
  console.error("API call failed:", error);
  throw error;
};

export const fetchGameState = async (): Promise<GameState> => {
  try {
    const response = await axios.get(`${API_URL}/game-state`);
    return response.data as GameState;
  } catch (error) {
    handleApiError(error);
    throw error;
  }
};

export const placeWorker = async (workerId: WorkerId, position: Position) => {
  try {
    const response = await axios.post(`${API_URL}/place-worker`, { workerId, position });
    return response.data;
  } catch (error) {
    handleApiError(error);
  }
};

export const makeMove = async (workerId: WorkerId, position: Position) => {
  try {
    const response = await axios.post(`${API_URL}/move`, { workerId, position });
    return response.data;
  } catch (error) {
    handleApiError(error);
  }
};

export const buildTower = async (workerId: WorkerId, position: Position) => {
  try {
    const response = await axios.post(`${API_URL}/build`, { workerId, position });
    return response.data;
  } catch (error) {
    handleApiError(error);
  }
};

export const resetGame = async () => {
  try {
    const response = await axios.post(`${API_URL}/reset`);
    return response.data;
  } catch (error) {
    handleApiError(error);
  }
};
