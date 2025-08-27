import java.util.*;

public class StringsPractice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String A = sc.nextLine().trim();
        String B = sc.nextLine().trim();

        // 1. Sum lengths
        System.out.println(A.length() + B.length());

        // 2. Lexicographically greater?
        System.out.println(A.compareTo(B) > 0 ? "Yes" : "No");

        // 3. Capitalize first letter and print
        String capA = A.substring(0,1).toUpperCase() + A.substring(1);
        String capB = B.substring(0,1).toUpperCase() + B.substring(1);
        System.out.println(capA + " " + capB);

        sc.close();
    }
}
