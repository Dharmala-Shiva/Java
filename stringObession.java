import java.util.*;
class stringObession {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Input number of substrings
            if (!scanner.hasNextInt()) {
                System.out.println(0); // Handle invalid input
                return;
            }
            int n = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character

            // Input the substrings
            String substringsInput = scanner.nextLine();
            if (substringsInput.isEmpty()) {
                System.out.println(0);
                return;
            }
            String[] substrings = substringsInput.split(" ");

            // Input the main string
            if (!scanner.hasNextLine()) {
                System.out.println(0);
                return;
            }
            String mainString = scanner.nextLine().trim();

            // Validate input constraints
            if (mainString.length() < 1 || mainString.length() > 55 || substrings.length > n) {
                System.out.println(0);
                return;
            }

            System.out.println(maxSubstringsRemoved(mainString, substrings));
        } catch (Exception e) {
            System.out.println(0); // Return 0 for any unexpected issues
        } finally {
            scanner.close(); // Close the scanner resource
        }
    }

    public static int maxSubstringsRemoved(String mainString, String[] substrings) {
        int count = 0;
        boolean canRemove;

        // Use StringBuilder for efficient string manipulation
        StringBuilder mainStringBuilder = new StringBuilder(mainString);

        do {
            canRemove = false;
            for (String sub : substrings) {
                // Check if the substring exists in the main string
                int index = mainStringBuilder.indexOf(sub);
                if (index != -1) {
                    // Remove the first occurrence of the substring
                    mainStringBuilder.delete(index, index + sub.length());
                    count++;
                    canRemove = true; // Continue checking
                    break; // Exit the for loop after one removal
                }
            }
        } while (canRemove);

        return count;
    }
}