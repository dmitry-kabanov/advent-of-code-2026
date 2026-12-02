package com.dmitrykabanov;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class Day01PartOneTaskTest {

    public static final int[] IDS_EXAMPLE = new int[]{57,
            57,
            55,
            57,
            76,
            78,
            57,
            45,
            43,
            78,
            43,
            76,
            43,
            78,
            57,
            45,
            57,
            76,
            43,
            43,
            76};

    @BeforeEach
    public void setUp() {
        sut = new Day01PartOneTask();
    }

    @Test
    public void test1() {
        int[] ids = new int[] {1, 2, 2, 4, 2, 6, 2, 4, 4, 6, 10};
        var results = sut.getThreeMostFrequentItems(ids);
        Assertions.assertEquals(3, results.size());
        Assertions.assertTrue(results.contains(2));
        Assertions.assertTrue(results.contains(4));
        Assertions.assertTrue(results.contains(6));
    }

    @Test
    public void test2() {
        int[] ids = new int[] {1, 2, 2, 4, 2, 6, 2, 4, 4, 6, 10};
        long prod = sut.getProductOfThreeMostFrequentIds(ids);
        Assertions.assertEquals(48, prod);
    }

    @Test
    public void test3() {
        var results = sut.getThreeMostFrequentItems(IDS_EXAMPLE);
       Assertions.assertEquals(3, results.size());
       Assertions.assertEquals(57, results.getFirst());
       Assertions.assertEquals(43, results.get(1));
       Assertions.assertEquals(76, results.get(2));
    }

    @Test
    public void test4() {
        long prod = sut.getProductOfThreeMostFrequentIds(IDS_EXAMPLE);
        Assertions.assertEquals(186276, prod);
    }

    @Test
    public void test5() {
        var results = sut.getThreeLeastFrequentItems(IDS_EXAMPLE);
        Assertions.assertEquals(3, results.size());
        Assertions.assertTrue(results.contains(45));
        Assertions.assertTrue(results.contains(78));
        Assertions.assertTrue(results.contains(55));
    }

    @Test
    public void test6() {
        long prod = sut.getProductOfThreeLeastFrequentIds(IDS_EXAMPLE);
        Assertions.assertEquals(193050, prod);
    }

    private Day01PartOneTask sut;
}
