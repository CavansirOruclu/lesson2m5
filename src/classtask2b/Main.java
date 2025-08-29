package classtask2b;
import java.io.*;
public class Main {
    public static void main(String[] args) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("lines.txt"))) {
            writer.write("OpenAi");
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("lines.txt",true))) {
            writer.write(" is powerful");
        }
        try (BufferedReader writer = new BufferedReader(new FileReader("lines.txt"))) {
            String line;
            while ((line = writer.readLine()) != null) {
                System.out.println(line.length());
            }
            }

        }
        
        }


