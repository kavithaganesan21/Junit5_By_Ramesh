package net.javaguides;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Calculator Operations Test ")
class CalculatorTest {
    @DisplayName("The addition of two numbers")
    @Test
     void addTest(){
        Calculator calculator = new Calculator();
        int actualResult = calculator.add(10, 20);
        assertEquals(30, actualResult);
    }
}