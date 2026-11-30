package pr18;

import java.util.Scanner;

public class ThrowsDemo2 {
    public void getKey() throws Exception {
        try (Scanner myScanner = new Scanner(System.in)) {
            String key = myScanner.nextLine();
            printDetails(key);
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
        ThrowsDemo2 example = new ThrowsDemo2();
        try {
            example.getKey();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}