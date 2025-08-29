package classtask2;

import java.io.*;
public class Main {
    public static void main(String[] args) throws Exception {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("lines.txt"))) {
            writer.write("Java is fun ");
            writer.newLine();
            writer.write("i love proqraming ");
        }


        try (BufferedWriter writer = new BufferedWriter(new FileWriter("lines.txt", true))) {
            writer.newLine();
            writer.write("File handling is useful");
        }
        int count = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader("lines.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                count++;
            }
        }
        System.out.println("number of lines: " + count);
    }
}