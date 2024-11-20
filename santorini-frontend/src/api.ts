import axios from "axios";
import { GameState } from "./types/GameTypes";

const API_URL = "http://localhost:8080";

export const fetchGameState = async (): Promise<GameState> => {
  const response = await axios.get(`${API_URL}/game-state`);
  return response.data as GameState; // 明确告诉 TypeScript 返回类型是 GameState
};

export const placeWorker = async (workerId: string, position: { x: number; y: number }) => {
  const response = await axios.post(`${API_URL}/place-worker`, { workerId, position });
  return response.data;
};

export const makeMove = async (workerId: string, position: { x: number; y: number }) => {
  const response = await axios.post(`${API_URL}/move`, { workerId, position });
  return response.data;
};

export const buildTower = async (workerId: string, position: { x: number; y: number }) => {
  const response = await axios.post(`${API_URL}/build`, { workerId, position });
  return response.data;
};

export const resetGame = async () => {
  const response = await axios.post(`${API_URL}/reset`);
  return response.data;
};
