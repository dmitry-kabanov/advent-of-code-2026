package com.dmitrykabanov;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class Day02TaskTest {
    @BeforeEach
    public void setUp() {
        sut = new Day02Task();
    }

    @Test
    public void test1() {
        Assertions.assertEquals(0, sut.getPathLength(""));
    }

    @Test
    public void test2() {
        String commands = "roygbv";
        int count = sut.getPathLength(commands);
        Assertions.assertEquals(11, count);
    }

    @Test
            public void test3() {
        String commands = "r";
        Assertions.assertEquals(6, sut.getPathLength(commands));
    }

    @Test
    public void test4() {
        String commands = "vbgyor";
        int count = sut.getPathLength(commands);
        Assertions.assertEquals(30, count);
    }

    @Test
    public void test5() {
        String commands = "vvvvvv";
        int count = sut.getPathLength(commands);
        Assertions.assertEquals(35, count);
    }

    Day02Task sut;
}
