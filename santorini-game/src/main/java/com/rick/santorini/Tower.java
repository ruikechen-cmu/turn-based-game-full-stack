/**
 * The Tower class represents a tower in the Santorini game.
 * A tower can have up to 3 blocks, and an optional dome can be added on top of a fully built tower.
 */
package com.rick.santorini;

import java.util.ArrayList;
import java.util.List;

public class Tower {
    private List<Block> blocks; // A list to store up to 3 blocks
    private Dome dome; // The optional dome

    /**
     * Constructs a new Tower with an empty list of blocks and no dome.
     */
    public Tower() {
        blocks = new ArrayList<>();
        dome = null;
    }

    /**
     * Adds a block to the tower if the tower height is less than 3.
     *
     * @return true if the block is successfully added; false if the tower already has 3 blocks.
     */
    public boolean addBlock() {
        if (blocks.size() < 3) {
            blocks.add(new Block());
            System.out.println("Block added. Current height: " + getHeight());
            return true;
        }
        return false;
    }

    /**
     * Checks if a dome can be added to the tower.
     * A dome can only be added when the tower has 3 blocks and no dome.
     *
     * @return true if a dome can be added; false otherwise.
     */
    public boolean canAddDome() {
        return blocks.size() == 3 && dome == null;
    }

    /**
     * Adds a dome to the tower if it has 3 blocks and no existing dome.
     *
     * @return true if the dome is successfully added; false otherwise.
     */
    public boolean addDome() {
        if (canAddDome()) {
            dome = new Dome();
            return true;
        }
        return false;
    }

    /**
     * Gets the current height of the tower, represented by the number of blocks.
     *
     * @return The number of blocks in the tower.
     */
    public int getHeight() {
        return blocks.size();
    }

    /**
     * Checks if the tower has a dome.
     *
     * @return true if the tower has a dome; false otherwise.
     */
    public boolean hasDome() {
        return dome != null;
    }

    /**
     * Returns a string representation of the tower, including the number of blocks and whether it has a dome.
     *
     * @return A string indicating the current state of the tower.
     * Example: "Tower with 2 block(s) and a dome"
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Tower with ").append(blocks.size()).append(" block(s)");
        if (dome != null) {
            sb.append(" and a dome");
        }
        return sb.toString();
    }
}
