package lab1;
/**
* Lab1Test.java 
* Test file for code implementations using ONLY pure mathematical expressions
* NO loops, NO recursion, NO conditional statements allowed
* @author Sukhwant Sagar
* @since Fall 2025
*/
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.Order;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)

public class Lab1Test {

    // Test cases for Digital Root Calculator
    
    @Test
    @Order(1)
    public void testDigitalRootSingleDigit() {
        int result = Lab1.calculateDigitalRoot(7);
        assertEquals(7, result, "Single digit should return itself");
    }
          
    @Test
    @Order(3)
    public void testDigitalRootThreeDigits() {
        int result = Lab1.calculateDigitalRoot(789);
        assertEquals(6, result, "789 -> digital root should be 6");
    }
    
    @Test
    @Order(4)
    public void testDigitalRootZero() {
        int result = Lab1.calculateDigitalRoot(0);
        assertEquals(0, result, "Zero should return zero");
    }     
    

    // Test cases for Day of Week Calculator
    
    @Test
    @Order(8)
    public void testDayOfWeek_NewYear2025() {
        int result = Lab1.calculateDayOfWeek(1, 1, 2025);
        assertEquals(4, result, "January 1, 2025 should be Wednesday (4)");
    }
    
    @Test
    @Order(9)
    public void testDayOfWeek_LeapYear() {
        int result = Lab1.calculateDayOfWeek(29, 2, 2024);
        assertEquals(5, result, "February 29, 2024 should be Thursday (5)");
    }    
      
    @Test
    @Order(11)
    public void testDayOfWeek_Independence() {
        int result = Lab1.calculateDayOfWeek(4, 7, 2025);
        assertEquals(6, result, "July 4, 2025 should be Friday (6)");
    }
       
    // Test cases for Square Root Distance Calculator
    
    @Test
    @Order(15)
    public void testSquareRootDistance_Perfect() {
        double result = Lab1.calculateSquareRootDistance(25.0, 5.0);
        assertEquals(0.0, result, 0.001, "sqrt(25) should be exactly 5.0");
    }       
    
    @Test
    @Order(18)
    public void testSquareRootDistance_Large() {
        double result = Lab1.calculateSquareRootDistance(100.0, 8.0);
        assertEquals(2.0, result, 0.001, "sqrt(100) = 10, distance from 8 is 2");
    }
    
        @Test
    @Order(21)
    public void testSquareRootDistance_One() {
        double result = Lab1.calculateSquareRootDistance(1.0, 1.0);
        assertEquals(0.0, result, 0.001, "sqrt(1) = 1, distance from 1 is 0");
    }

    // Test cases for Compound Interest Calculator
    
    @Test
    @Order(23)
    public void testCompoundInterest_Annual() {
        double result = Lab1.calculateCompoundInterest(1000.0, 0.05, 2.0, 1);
        assertEquals(102.5, result, 0.01, "Annual compounding should give 102.5");
    }
        
    @Test
    @Order(27)
    public void testCompoundInterest_Simple() {
        double result = Lab1.calculateCompoundInterest(2000.0, 0.10, 1.0, 1);
        assertEquals(200.0, result, 0.01, "Simple annual case should give 200.0");
    }
    
    @Test
    @Order(28)
    public void testCompoundInterest_LongTerm() {
        double result = Lab1.calculateCompoundInterest(1000.0, 0.07, 10.0, 2);
        assertEquals(989.787, result, 0.01, "Long-term investment should give 989.787");
    
   }
}
