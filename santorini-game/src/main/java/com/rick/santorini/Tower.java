package com.rick.santorini;

import java.util.ArrayList;
import java.util.List;

public class Tower {
    private List<Block> blocks; // A list to store up to 3 blocks
    private Dome dome; // The optional dome

    public Tower() {
        blocks = new ArrayList<>();
        dome = null; // No dome initially
    }

    // Add a block to the tower, up to 3 blocks
    public boolean addBlock() {
        if (blocks.size() < 3) {
            blocks.add(new Block());
            return true;
        }
        return false; // Cannot add more than 3 blocks
    }

    // Check if a dome can be added (only after 3 blocks)
    public boolean canAddDome() {
        return blocks.size() == 3 && dome == null;
    }

    // Add a dome to the tower if it has 3 blocks
    public boolean addDome() {
        if (canAddDome()) {
            dome = new Dome();
            return true;
        }
        return false;
    }

    // Get the current height of the tower (number of blocks)
    public int getHeight() {
        return blocks.size();
    }

    // Check if the tower has a dome
    public boolean hasDome() {
        return dome != null;
    }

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
