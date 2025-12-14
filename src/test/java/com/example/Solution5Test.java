package com.example;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

public class Solution5Test {
    
    private Solution5 solution;
    
    @Before
    public void setUp() {
        solution = new Solution5();
    }
    
    @Test
    public void testExample1() {
        int[] nums = {3, 5, 6, 7};
        int target = 9;
        int expected = 4;
        int result = solution.numSubseq(nums, target);
        assertEquals("测试示例1", expected, result);
    }
    
    @Test
    public void testExample2() {
        int[] nums = {3, 3, 6, 8};
        int target = 10;
        int expected = 6;
        int result = solution.numSubseq(nums, target);
        assertEquals("测试示例2", expected, result);
    }
    
    @Test
    public void testExample3() {
        int[] nums = {2, 3, 3, 4, 6, 7};
        int target = 12;
        int expected = 61;
        int result = solution.numSubseq(nums, target);
        assertEquals("测试示例3", expected, result);
    }
    
    @Test
    public void testSingleElementValid() {
        int[] nums = {5};
        int target = 10;
        int expected = 1;
        int result = solution.numSubseq(nums, target);
        assertEquals("测试单个元素有效", expected, result);
    }
    
    @Test
    public void testSingleElementInvalid() {
        int[] nums = {10};
        int target = 5;
        int expected = 0;
        int result = solution.numSubseq(nums, target);
        assertEquals("测试单个元素无效", expected, result);
    }
    
    @Test
    public void testAllElementsValid() {
        int[] nums = {1, 2, 3};
        int target = 10;
        int expected = 7; // 2^3 - 1 = 7
        int result = solution.numSubseq(nums, target);
        assertEquals("测试所有元素有效", expected, result);
    }
}