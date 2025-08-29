package HomeTask2;
import java.io.*;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        String fileName = "contacts.csv";
        Scanner sc = new Scanner(System.in);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            System.out.print("Enter your name: ");
            String name = sc.nextLine();

            System.out.print("Enter your phone number: ");
            String phone = sc.nextLine();

            writer.write(name + "," + phone);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("error: " + e.getMessage());
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    String name = parts[0].trim();
                    String phone = parts[1].trim();
                    System.out.println("Name: " + name + ", Phone: " + phone);
                }
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
