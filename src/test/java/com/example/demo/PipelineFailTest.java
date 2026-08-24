package com.example.demo;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class PipelineFailTest {

    @Test
    public void testPipelineMustFail() {
        int expected = 100;
        int actual = 200;

        assertEquals(expected, actual);
    }
}