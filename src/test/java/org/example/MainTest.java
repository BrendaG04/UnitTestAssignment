package org.example;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    void testIsPrime_withPrimeNumber() {
        //5 is prime
        assertTrue(Main.isPrime(5));
    }

    @Test
    void testIsPrime_withNonPrimeNumber() {
        //9 = 3×3, not prime
        assertFalse(Main.isPrime(9));
    }

    @Test
    void testIsPrime_withOne() {
        //1 is NOT prime
        assertFalse(Main.isPrime(1));
    }

    @Test
    void testIsPrime_withZero() {
        //0 is NOT prime
        assertFalse(Main.isPrime(0));
    }

    @Test
    void testIsPrime_withNegativeNumber() {
        //Negative numbers are NOT prime
        assertFalse(Main.isPrime(-7));
    }



    @Test
    void testSumPrimeWithFive_n100() {
        assertEquals(117, Main.sumPrimeWithFive(100));
    }

    @Test
    void testSumPrimeWithFive_n10() {
        assertEquals(5, Main.sumPrimeWithFive(10));
    }

    @Test
    void testSumPrimeWithFive_n4() {
        assertEquals(0, Main.sumPrimeWithFive(4));
    }

    @Test
    void testSumPrimeWithFive_n0() {
        assertEquals(0, Main.sumPrimeWithFive(0));
    }

    @Test
    void testSumPrimeWithFive_n5() {
        assertEquals(5, Main.sumPrimeWithFive(5));
    }

    @Test
    void testSumPrimeWithFive_n200() {
        assertEquals(425, Main.sumPrimeWithFive(200));
    }
}