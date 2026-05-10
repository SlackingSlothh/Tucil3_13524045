package com.iceslidingpuzzle.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BlockTest {
    @Test
    void numberedBlockPropertiesAreCorrect() {
        Block block = new Block(3, 5);
        assertTrue(block.isPassable());
        assertTrue(block.isSteppable());
        assertTrue(block.isNumbered());
        assertEquals(3, block.getOrder());
        assertEquals(5, block.getCost());
    }

    @Test
    void rockBlockPropertiesAreCorrect() {
        Block block = new Block(BlockType.ROCK);
        assertFalse(block.isPassable());
        assertFalse(block.isSteppable());
        assertFalse(block.isNumbered());
        assertThrows(IllegalStateException.class, () -> new Block(BlockType.ROCK).getCost());
        assertThrows(IllegalStateException.class, () -> new Block(BlockType.ROCK).getOrder());
    }

    @Test
    void lavaBlockPropertiesAreCorrect() {
        Block block = new Block(BlockType.LAVA);
        assertTrue(block.isPassable());
        assertFalse(block.isSteppable());
        assertFalse(block.isNumbered());
        assertEquals(0, block.getCost());
        assertThrows(IllegalStateException.class, () -> new Block(BlockType.LAVA).getOrder());
    }

    @Test
    void goalAndStartBlockPropertiesAreCorrect() {
        Block goal = new Block(Specialization.GOAL, 2);
        Block start = new Block(Specialization.START, 1);
        assertTrue(goal.isPassable());
        assertTrue(goal.isSteppable());
        assertTrue(goal.isGoal());
        assertTrue(start.isPassable());
        assertTrue(start.isSteppable());
        assertTrue(start.isStart());
    }

    @Test
    void invalidBlockOrderThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Block(10, 1));
    }
}
