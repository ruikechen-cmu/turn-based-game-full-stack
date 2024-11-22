package com.rick.santorini;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GameTest {
    private Game game;

    @BeforeEach
    void setUp() {
        // 初始化游戏，两个玩家 Player A 和 Player B
        Player playerA = new Player("Player 1");
        Player playerB = new Player("Player 2");
        game = new Game(playerA, playerB);
    }

    @Test
    void testPlaceWorkerValid() {
        // 玩家 A 放置第一个工人
        assertTrue(game.placeWorker(0, 0, 0), "Player A's first worker should be placed successfully.");
        assertEquals("place-worker", game.getCurrentAction(), "Game should still be in place-worker phase.");

        // 玩家 A 放置第二个工人
        assertTrue(game.placeWorker(1, 1, 1), "Player A's second worker should be placed successfully.");
        assertEquals("place-worker", game.getCurrentAction(), "Game should still be in place-worker phase.");

        // 玩家 B 放置第一个工人
        assertTrue(game.placeWorker(0, 0, 1), "Player B's first worker should be placed successfully.");
        assertEquals("place-worker", game.getCurrentAction(), "Game should still be in place-worker phase.");

        // 玩家 B 放置第二个工人
        assertTrue(game.placeWorker(1, 1, 2), "Player B's second worker should be placed successfully.");

        // 所有工人放置完成后，游戏应进入 move 阶段
        assertEquals("move", game.getCurrentAction(), "Game should now be in move phase.");
    }

    @Test
    void testPlaceWorkerInvalid() {
        // 玩家 A 放置第一个工人
        assertTrue(game.placeWorker(0, 0, 0), "Player A's first worker should be placed successfully.");

        // 玩家 B 尝试放置工人在相同位置 (0, 0)
        assertFalse(game.placeWorker(1, 0, 0), "Player B should not be able to place a worker on an occupied cell.");
        assertEquals("place-worker", game.getCurrentAction(), "Game should still be in place-worker phase.");

        // 确保游戏状态未被篡改
        assertNull(game.getWinner(), "There should be no winner yet.");
    }

    @Test
    void testTransitionToMovePhase() {
        // 玩家 A 放置两个工人
        game.placeWorker(0, 0, 0);
        game.placeWorker(1, 1, 1);

        // 玩家 B 放置两个工人
        game.placeWorker(0, 2, 2);
        game.placeWorker(1, 3, 3);

        // 确认游戏进入 move 阶段
        assertEquals("move", game.getCurrentAction(), "Game should transition to move phase after all workers are placed.");
    }

    @Test
    void testMoveWorker() {
        // 放置工人
        game.placeWorker(0, 0, 0); // 玩家 A
        game.placeWorker(1, 0, 1); // 玩家 A
        game.placeWorker(0, 4, 0); // 玩家 B
        game.placeWorker(1, 4, 1); // 玩家 B

        // 检查是否进入 "move" 阶段
        assertEquals("move", game.getCurrentAction());

        // 玩家 A 移动工人
        assertTrue(game.moveWorker(0, 1, 1), "Player A should be able to move worker.");
        assertEquals(1, game.getCurrentPlayer().getWorkers()[0].getRow());
        assertEquals(1, game.getCurrentPlayer().getWorkers()[0].getCol());
    }

}
