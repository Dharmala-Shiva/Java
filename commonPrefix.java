import java.util.*;

public class LongestCommonPrefix {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt(); // number of test cases
        for (int testCase = 0; testCase < t; testCase++) {
            int n = scanner.nextInt(); // number of strings
            scanner.nextLine(); // consume the remaining newline
            String[] strings = new String[n];
            
            for (int i = 0; i < n; i++) {
                strings[i] = scanner.next();
            }

            // Sorting the array
            Arrays.sort(strings);
            
            // Finding the common prefix between the first and last string
            String first = strings[0];
            String last = strings[n - 1];
            int minLength = Math.min(first.length(), last.length());

            StringBuilder commonPrefix = new StringBuilder();
            for (int i = 0; i < minLength; i++) {
                if (first.charAt(i) == last.charAt(i)) {
                    commonPrefix.append(first.charAt(i));
                } else {
                    break;
                }
            }
            
            System.out.println(commonPrefix.toString());
        }

        scanner.close();
    }
}
