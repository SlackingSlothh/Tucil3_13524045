package com.iceslidingpuzzle.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SpecializationTest {
    @Test
    void specializationValuesArePresent() {
        assertArrayEquals(new Specialization[] { Specialization.NONE, Specialization.START, Specialization.GOAL,
                Specialization.NUMBERED }, Specialization.values());
    }
}
