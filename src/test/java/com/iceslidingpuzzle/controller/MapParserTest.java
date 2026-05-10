package com.iceslidingpuzzle.controller;

import com.iceslidingpuzzle.model.PuzzleMap;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class MapParserTest {
    @Test
    void readMapParsesValidFile() throws Exception {
        String content = "2 2\nZ*\n*O\n1 1\n1 1\n";
        Path temp = Files.createTempFile("mapparser-test", ".txt");
        Files.writeString(temp, content);

        MapParser parser = new MapParser();
        PuzzleMap map = parser.readMap(temp);

        assertNotNull(map);
        assertTrue(map.isMapValid());
        assertEquals(0, map.getNumberCount());
    }
}
