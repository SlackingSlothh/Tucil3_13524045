package com.iceslidingpuzzle.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BlockTypeTest {
    @Test
    void blockTypeValuesArePresent() {
        assertArrayEquals(new BlockType[] { BlockType.ICE, BlockType.LAVA, BlockType.ROCK }, BlockType.values());
    }
}
