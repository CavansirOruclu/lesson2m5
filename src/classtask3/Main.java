package classtask3;

import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        String inputFile = "students.txt";
        String outputFile = "results.txt";

        double sum = 0;
        int count = 0;

        try {
            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                int grade = Integer.parseInt(parts[1].trim());

                sum += grade;
                count++;
            }
            reader.close();

            double average = sum / count;

            BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile));
            writer.write("Orta: " + average);
            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
