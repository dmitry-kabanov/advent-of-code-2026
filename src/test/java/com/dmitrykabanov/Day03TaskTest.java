package com.dmitrykabanov;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class Day03TaskTest {
    @BeforeEach
    void setUp() {
        sut = new Day03Task();
    }

    @Test
    public void test1() {
        String[] map = new String[]{
                "#...#",
                ".....",
                ".....",
                ".....",
                "#...#",
        };

        Assertions.assertEquals(1, sut.getCountOfSquares(map));
    }

    @Test
    public void test2() {
        String[] map = new String[]{
                ".#..#",
                ".....",
                ".....",
                ".#..#",
                ".....",
        };

        Assertions.assertEquals(1, sut.getCountOfSquares(map));
    }

    @Test
    public void test3() {
        String[] map = new String[]{
                ".....",
                ".....",
                ".##..",
                ".##..",
                ".....",
        };

        Assertions.assertEquals(1, sut.getCountOfSquares(map));
    }

    @Test
    public void test4() {
        String[] map = new String[]{
                "#.###",
                ".##.#",
                "##.##",
                ".#.#.",
                ".##.#",
        };

        Assertions.assertEquals(1, sut.getCountOfSquares(map));
    }

    @Test
    public void test5() {
        String[] map = new String[]{
                "#..#",
                ".##.",
                ".##.",
                "#..#",
        };

        Assertions.assertEquals(2, sut.getCountOfSquares(map));
    }

    @Test
    public void test6() {
        String[] map = new String[]{
                "#...#",
                ".....",
                "..#.#",
                ".....",
                "#.#.#",
        };

        Assertions.assertEquals(2, sut.getCountOfSquares(map));
    }

    @Test
    public void test7() {
        String[] map = new String[]{
                "#...#..",
                ".......",
                "..#...#",
                ".......",
                "#...#..",
                ".......",
                "..#...#",
        };

        Assertions.assertEquals(2, sut.getCountOfSquares(map));
    }

    @Test
    public void test8() {
        String[] map = new String[]{
                ".##..",
                ".##.#",
                ".....",
                "#.##.",
                "..##.",
        };

        Assertions.assertEquals(2, sut.getCountOfSquares(map));
    }

    @Test
    public void test9() {
        String[] map = new String[]{
                "#.#.#",
                ".....",
                "#.#.#",
                ".....",
                "#.#.#",
        };

        Assertions.assertEquals(5, sut.getCountOfSquares(map));
    }

    @Test
    public void test10() {
        String[] map = new String[]{
                "#####",
                "#####",
                "#####",
                "#####",
                "#####",
        };

        Assertions.assertEquals(30, sut.getCountOfSquares(map));
    }

    @Test
    public void test__part2__01() {
        String[] map = new String[]{
                "#...#",
                ".....",
                ".....",
                ".....",
                "#...#",
        };

        Assertions.assertEquals(1, sut.getCountOfRotatedSquares(map));
    }

    @Test
    public void test__part2__02() {
        String[] map = new String[]{
                ".#...",
                "....#",
                ".....",
                "#....",
                "...#.",
        };

        Assertions.assertEquals(1, sut.getCountOfRotatedSquares(map));
    }

    @Test
    public void test__part2__03() {
        String[] map = new String[]{
                "..#..",
                ".....",
                "#...#",
                ".....",
                "..#..",
        };

        Assertions.assertEquals(1, sut.getCountOfRotatedSquares(map));
    }

    @Test
    public void test__part2__04() {
        String[] map = new String[]{
                "....#..",
                ".......",
                "#......",
                ".......",
                "......#",
                ".......",
                "..#....",
        };

        Assertions.assertEquals(1, sut.getCountOfRotatedSquares(map));
    }

    @Test
    public void test__part2__05() {
        String[] map = new String[]{
                "#..#..#",
                ".......",
                ".......",
                "#..#..#",
                ".......",
                ".......",
                "#..#..#",
        };

        Assertions.assertEquals(6, sut.getCountOfRotatedSquares(map));
    }

    @Test
    public void test__part2__06() {
        String[] map = new String[]{
                "..#....",
                "....#..",
                ".#....#",
                "...#...",
                "#....#.",
                "..#....",
                "....#..",
        };

        Assertions.assertEquals(6, sut.getCountOfRotatedSquares(map));
    }

    @Test
    public void test__part2__07() {
        String[] map = new String[]{
                "#.###",
                ".##.#",
                "##.##",
                ".#.#.",
                ".##.#",
        };

        Assertions.assertEquals(5, sut.getCountOfRotatedSquares(map));
    }

    @Test
    public void test__part2__08() {
        String[] map = new String[]{
                "#######",
                "#######",
                "#######",
                "#######",
                "#######",
                "#######",
                "#######",
        };

        Assertions.assertEquals(196, sut.getCountOfRotatedSquares(map));
    }

    private Day03Task sut;
}
