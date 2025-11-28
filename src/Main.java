import java.io.*;

public class Main {
    public static void main(String[] args) {

        String inputFile = "studentsGroup4.txt";
        String outputFile = "students_with_5.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
             BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile))) {

            String line;

            while ((line = br.readLine()) != null) {
                if (line.contains(" 5") || line.endsWith("5")) {
                    bw.write(line);
                    bw.newLine();
                }
            }

            System.out.println("SUCCESS: students_with_5.txt is created!");

        } catch (FileNotFoundException e) {
            System.out.println("ERROR: File not found!");
            System.out.println("Place studentsGroup4.txt in the same folder as your .class files.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
