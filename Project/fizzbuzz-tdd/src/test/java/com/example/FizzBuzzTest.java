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
}
