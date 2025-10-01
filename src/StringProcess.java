
public class StringProcess {
    public static boolean containsInvariant(String roman) {
        String[] invariants = {"IV", "IX", "XL", "XC", "CD", "CM"};
        for (String invariant : invariants) {
            if (roman.toUpperCase().contains(invariant)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        String num = "";
        for(String temp : args) {
            // for temp in args: PYTHON
            num = temp;
            System.out.println(num);
            System.out.println(containsInvariant(num));
            //System.out.println(num.contains("IX"));
        }
        // System.out.println(num.indexOf("l"));
    }
}
