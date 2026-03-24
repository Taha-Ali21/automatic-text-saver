import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Create Scanner
        Scanner scanner = new Scanner(System.in);

        // Ask for text
        System.out.print("Enter the text: ");
        String text = scanner.nextLine();

        // Ask for file path
        System.out.print("Enter file path (example: /Users/yourname/Desktop/test.txt): ");
        String path = scanner.nextLine();

        try {
            // Mac/Linux subprocess command
            ProcessBuilder pb = new ProcessBuilder(
                    "sh", "-c", "echo \"" + text + "\" > \"" + path + "\""
            );

            // Start process
            Process process = pb.start();

            // Wait until it finishes
            process.waitFor();

            // Success message
            System.out.println("File created successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }

        scanner.close();
    }
}