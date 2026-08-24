package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class PipelineFailTest {

    @Test
    public void testPipelineFail() {

        int expected = 50;
        int actual = 50;

        assertEquals(expected, actual);
    }
}