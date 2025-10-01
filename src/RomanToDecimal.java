import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * RomanToDecimal converts Roman numerals to decimal numbers.
 * @author 26mensahb
 * @version 09.30.2025
 */

public class RomanToDecimal {
    public static int romanToDecimal(String roman) {
        if (roman == null) {
            return -1;
        }
        roman = roman.toUpperCase();

        if (roman.indexOf("IL") != -1) return -1;
        if (roman.indexOf("IC") != -1) return -1;
        if (roman.indexOf("ID") != -1) return -1;
        if (roman.indexOf("IM") != -1) return -1;
        if (roman.indexOf("VX") != -1) return -1;
        if (roman.indexOf("VL") != -1) return -1;
        if (roman.indexOf("VC") != -1) return -1;
        if (roman.indexOf("VD") != -1) return -1;
        if (roman.indexOf("VM") != -1) return -1;
        if (roman.indexOf("XD") != -1) return -1;
        if (roman.indexOf("XM") != -1) return -1;
        if (roman.indexOf("LC") != -1) return -1;
        if (roman.indexOf("LD") != -1) return -1;
        if (roman.indexOf("LM") != -1) return -1;

        if (roman.indexOf("DM") != -1) return -1;

        ArrayList<Map<String, Integer>> romanList = new ArrayList<>();

        Map<String, Integer> romanMap = new HashMap<>();
        romanMap.put("I", 1);
        romanMap.put("V", 5);
        romanMap.put("X", 10);
        romanMap.put("L", 50);
        romanMap.put("C", 100);
        romanMap.put("D", 500);
        romanMap.put("M", 1000);
        romanList.add(romanMap);

        int sum = 0;
        int prevValue = 0;
        for (int i = roman.length() - 1; i >= 0; i--) {
            String symbol = roman.substring(i, i + 1);

            if ("IVXLCDM".indexOf(symbol) == -1) {
                return -1;
            }

            Integer valueObj = romanList.get(0).get(symbol);
            if (valueObj == null) {
                return -1;
            }
            int value = valueObj;

            if (value < prevValue) {
                sum -= value;
            } else {
                sum += value;
            }

            prevValue = value;
        }

        return sum;
    }

    /**
     * Main method that runs the Roman numeral to decimal conversions.
     * Does command line args, and does the inputed extra.
     * @param args Roman numeral strings to convert
     */
    public static void main(String[] args) {
        int decimal = 0;
        for (String s : args) {
            decimal = romanToDecimal(s);
            System.out.println("Input: " + s + "=> output: " + (decimal != -1 ? decimal : "invalid"));
        }

        //Extra
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Test Out More Roman Numerals:");
            System.out.println("Type STOP to quit");

            while (true) {
                System.out.println("Enter One Roman Numeral");
                String romaninput = input.nextLine();

                if (romaninput.equals("STOP")) {
                    break;
                }
                decimal = romanToDecimal(romaninput);
                System.out.println("Input: " + romaninput + "=> output: " + (decimal != -1 ? decimal : "invalid"));
            }



        }
    }
}
