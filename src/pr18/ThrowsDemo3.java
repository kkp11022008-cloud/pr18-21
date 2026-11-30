package pr18;

import java.util.Scanner;

public class ThrowsDemo3 {
    public void getKey() {
        Scanner myScanner = new Scanner(System.in);
        boolean success = false;
        while (!success) {
            System.out.print("Enter key: ");
            String key = myScanner.nextLine();
            try {
                printDetails(key);
                success = true;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                System.out.println("Try again.");
            }
        }
    }
    public void printDetails(String key) throws Exception {
        String message = getDetails(key);
        System.out.println(message);
    }
    private String getDetails(String key) throws Exception {
        if (key.isEmpty()) {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }
    public static void main(String[] args) {
        ThrowsDemo3 example = new ThrowsDemo3();
        example.getKey();

    }
}