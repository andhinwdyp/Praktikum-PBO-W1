import java.util.*;
import java.math.BigInteger;

public class DataTypesCheck {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (!sc.hasNextInt()) return;
            int T = sc.nextInt();
            while (T-- > 0) {
                String s = sc.next();
                try {
                    BigInteger n = new BigInteger(s);
                    boolean fit = false;
                    StringBuilder sb = new StringBuilder();
                    if (n.compareTo(BigInteger.valueOf(Byte.MIN_VALUE)) >= 0 &&
                        n.compareTo(BigInteger.valueOf(Byte.MAX_VALUE)) <= 0) {
                        sb.append("* byte\n"); fit = true;
                    }
                    if (n.compareTo(BigInteger.valueOf(Short.MIN_VALUE)) >= 0 &&
                        n.compareTo(BigInteger.valueOf(Short.MAX_VALUE)) <= 0) {
                        sb.append("* short\n"); fit = true;
                    }
                    if (n.compareTo(BigInteger.valueOf(Integer.MIN_VALUE)) >= 0 &&
                        n.compareTo(BigInteger.valueOf(Integer.MAX_VALUE)) <= 0) {
                        sb.append("* int\n"); fit = true;
                    }
                    if (n.compareTo(BigInteger.valueOf(Long.MIN_VALUE)) >= 0 &&
                        n.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) <= 0) {
                        sb.append("* long\n"); fit = true;
                    }
                    if (fit) {
                        System.out.println(s + " can be fitted in:");
                        System.out.print(sb.toString());
                    } else {
                        System.out.println(s + " can't be fitted anywhere.");
                    }
                } catch (Exception e) {
                    System.out.println(s + " can't be fitted anywhere.");
                }
            }
        }
    }
}
