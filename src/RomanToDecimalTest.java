import static org.junit.Assert.*;

/**
 * JUnit4 test class for RomanToDecimal
 * @author 26mensahb
 * @version 09.30.2025
 */
public class RomanToDecimalTest {

    /**
     * JUnit test method for romanToDecimal method
     */

    @org.junit.Test
    public void romanToDecimalTest() {
        assertEquals(1, RomanToDecimal.romanToDecimal("I"));
        assertEquals(4, RomanToDecimal.romanToDecimal("IV"));
        assertEquals(9, RomanToDecimal.romanToDecimal("IX"));
        assertEquals(40, RomanToDecimal.romanToDecimal("XL"));
        assertEquals(90, RomanToDecimal.romanToDecimal("XC"));
        assertEquals(400, RomanToDecimal.romanToDecimal("CD"));
        assertEquals(900, RomanToDecimal.romanToDecimal("CM"));
        assertEquals(58, RomanToDecimal.romanToDecimal("LVIII"));
        assertEquals(1994, RomanToDecimal.romanToDecimal("MCMXCIV"));
        assertEquals(2025, RomanToDecimal.romanToDecimal("MMXXV"));
        assertEquals(-1, RomanToDecimal.romanToDecimal("IIII"));
        assertEquals(-1, RomanToDecimal.romanToDecimal("VV"));
        assertEquals(-1, RomanToDecimal.romanToDecimal("IC"));
        assertEquals(-1, RomanToDecimal.romanToDecimal("IL"));
        assertEquals(-1, RomanToDecimal.romanToDecimal("VX"));
        assertEquals(-1, RomanToDecimal.romanToDecimal(""));
        assertEquals(-1, RomanToDecimal.romanToDecimal(null));
        assertEquals(-1, RomanToDecimal.romanToDecimal("ABC"));

        //Not Equals
        assertNotEquals(10, RomanToDecimal.romanToDecimal("IX")); // IX = 9 not 10
        assertNotEquals(50, RomanToDecimal.romanToDecimal("XL")); // XL = 40 not 50
    }
}