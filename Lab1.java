package lab1;
/**
* Lab1.java 
* Contains implementations using ONLY pure mathematical expressions
* NO loops, NO recursion, NO conditional statements allowed
* @author Sukhwant Sagar
* @since Fall 2025
*/
public class Lab1 {
   
   /**
    * Calculates the digital root using pure mathematical formula
    * Uses the mathematical property: 1 + (n-1) % 9 for positive numbers
    * @param number the input number (can be negative)
    * @return the digital root (1-9, or 0 for input 0)
    */
   public static int calculateDigitalRoot(int number) {
       return (Math.abs(number)-1) % 9 + 1;
   }
   
   /**
    * Calculates day of week using Zeller's Congruence formula
    * Returns 0=Sat, 1=Sun, 2=Mon, 3=Tue, 4=Wed, 5=Thu, 6=Fri
    * @param day the day of month (1-31)
    * @param month the month (1-12)
    * @param year the year (e.g., 2025)
    * @return day of week (0-6)
    */
   public static int calculateDayOfWeek(int day, int month, int year) {
	   
	    if (month < 3) {
	        month += 12;
	        year--;
	    }

	    int k = year % 100;   // year within the century
	    int j = year / 100;   // century

	    return (day+ (13 * (month + 1)) / 5 + k	+ k / 4 + j / 4 + 5 * j) % 7;
	}

   
   /**
    * Calculates the absolute distance between square root of x and target
    * Uses direct mathematical function application
    * @param x the number to take square root of
    * @param target the target value to compare against
    * @return the absolute distance |sqrt(x) - target|
    */
   public static double calculateSquareRootDistance(double x, double target) {
	   return Math.abs(Math.sqrt(x) - target);
   }
   
   /**
    * Calculates compound interest using the mathematical formula
    * Formula: A = P(1 + r/n)^(nt), returns A - P
    * @param principal the initial amount
    * @param rate the annual interest rate (as decimal, e.g., 0.05 for 5%)
    * @param time the time in years
    * @param compoundsPerYear how many times per year interest compounds
    * @return the compound interest earned
    */
   public static double calculateCompoundInterest(double principal, double rate, double time, int compoundsPerYear) {
	   return principal * Math.pow(1 + rate / compoundsPerYear, compoundsPerYear * time) - principal;
}
}