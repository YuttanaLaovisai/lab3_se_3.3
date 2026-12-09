package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FizzBuzzTest {

    private final FizzBuzz fizzBuzz = new FizzBuzz();

    @Test
    void shouldReturnBuzzForMultipleOfFive() {
        assertEquals("Buzz", fizzBuzz.convert(5));
        assertEquals("Buzz", fizzBuzz.convert(10));
        assertEquals("Buzz", fizzBuzz.convert(20));
        assertEquals("Buzz", fizzBuzz.convert(25));
    }

    @Test
    void shouldReturnFizzForMultipleOfThree(){
        assertEquals("Fizz", fizzBuzz.convert(3));
        assertEquals("Fizz", fizzBuzz.convert(6));
        assertEquals("Fizz", fizzBuzz.convert(9));
        assertEquals("Fizz", fizzBuzz.convert(12));
        assertEquals("Fizz", fizzBuzz.convert(18));
        assertEquals("Fizz", fizzBuzz.convert(21));
        assertEquals("Fizz", fizzBuzz.convert(24));
        assertEquals("Fizz", fizzBuzz.convert(27));
        assertEquals("Fizz", fizzBuzz.convert(33));
    }

    @Test
    void shouldReturnFizzBuzzForMultipleOfThreeAndFive(){
        assertEquals("FizzBuzz", fizzBuzz.convert(15));
        assertEquals("FizzBuzz", fizzBuzz.convert(30));
    }
        @Test
    void shouldReturnFizzForMultipleOfThree_34To66() {
        assertEquals("Fizz", fizzBuzz.convert(36));
        assertEquals("Fizz", fizzBuzz.convert(39));
        assertEquals("Fizz", fizzBuzz.convert(42));
        assertEquals("Fizz", fizzBuzz.convert(48));
        assertEquals("Fizz", fizzBuzz.convert(51));
        assertEquals("Fizz", fizzBuzz.convert(54));
        assertEquals("Fizz", fizzBuzz.convert(57));
        assertEquals("Fizz", fizzBuzz.convert(63));
        assertEquals("Fizz", fizzBuzz.convert(66));
    }

    @Test
    void shouldReturnBuzzForMultipleOfFive_34To66() {
        assertEquals("Buzz", fizzBuzz.convert(35));
        assertEquals("Buzz", fizzBuzz.convert(40));
        assertEquals("Buzz", fizzBuzz.convert(50));
        assertEquals("Buzz", fizzBuzz.convert(55));
        assertEquals("Buzz", fizzBuzz.convert(65));
    }

    @Test
    void shouldReturnFizzBuzzForMultipleOfThreeAndFive_34To66() {
        assertEquals("FizzBuzz", fizzBuzz.convert(45));
        assertEquals("FizzBuzz", fizzBuzz.convert(60));
    }

    @Test
    void shouldReturnNumberForOtherNumbers_34To66() {
        assertEquals("34", fizzBuzz.convert(34));
        assertEquals("37", fizzBuzz.convert(37));
        assertEquals("38", fizzBuzz.convert(38));
        assertEquals("41", fizzBuzz.convert(41));
        assertEquals("43", fizzBuzz.convert(43));
        assertEquals("44", fizzBuzz.convert(44));
        assertEquals("46", fizzBuzz.convert(46));
        assertEquals("47", fizzBuzz.convert(47));
        assertEquals("49", fizzBuzz.convert(49));
        assertEquals("52", fizzBuzz.convert(52));
        assertEquals("53", fizzBuzz.convert(53));
        assertEquals("56", fizzBuzz.convert(56));
        assertEquals("58", fizzBuzz.convert(58));
        assertEquals("59", fizzBuzz.convert(59));
        assertEquals("61", fizzBuzz.convert(61));
        assertEquals("62", fizzBuzz.convert(62));
        assertEquals("64", fizzBuzz.convert(64));
    }
}
