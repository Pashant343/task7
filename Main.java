
import java.io.*;
import java.nio.file.*;
import java.util.*;
import com.google.gson.Gson;

// Student Class
class Student implements Serializable {

    private static final long serialVersionUID = 1L;

    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return id + " " + name + " " + marks;
    }
}

public class Main {

    public static void main(String[] args) {

        try {

            // Create Directory
            Files.createDirectories(Paths.get("StudentData"));

            Student s = new Student(101, "Rahul", 85);

            // 1. Serialization
            try (ObjectOutputStream out =
                    new ObjectOutputStream(
                    new FileOutputStream("StudentData/student.dat"))) {

                out.writeObject(s);
                System.out.println("Object Serialized");
            }

            // 2. Deserialization
            try (ObjectInputStream in =
                    new ObjectInputStream(
                    new FileInputStream("StudentData/student.dat"))) {

                Student obj = (Student) in.readObject();
                System.out.println("Student: " + obj);
            }

            // 3. CSV Writing
            try (BufferedWriter bw =
                    new BufferedWriter(
                    new FileWriter("StudentData/student.csv"))) {

                bw.write("ID,Name,Marks");
                bw.newLine();
                bw.write("101,Rahul,85");
                bw.newLine();
                bw.write("102,Amit,90");
            }

            // CSV Reading
            System.out.println("\nCSV Data:");

            try (BufferedReader br =
                    new BufferedReader(
                    new FileReader("StudentData/student.csv"))) {

                String line;

                while ((line = br.readLine()) != null) {
                    System.out.println(line);
                }
            }

            // 4. JSON Handling
            Gson gson = new Gson();

            String json = gson.toJson(s);

            try (FileWriter fw =
                    new FileWriter("StudentData/student.json")) {

                fw.write(json);
            }

            System.out.println("\nJSON: " + json);

            Student jsonStudent =
                    gson.fromJson(json, Student.class);

            System.out.println("JSON Student: " + jsonStudent);

            // 5. File Management
            File file = new File("StudentData/student.txt");

            try (FileWriter fw = new FileWriter(file)) {
                fw.write("Welcome to Java File Handling");
            }

            System.out.println("\nFile Exists: " + file.exists());
            System.out.println("File Name: " + file.getName());
            System.out.println("File Size: " + file.length());

            // Configuration File
            Properties p = new Properties();

            p.setProperty("username", "admin");
            p.setProperty("language", "Java");

            try (FileOutputStream fos =
                    new FileOutputStream("StudentData/config.properties")) {

                p.store(fos, "Configuration");
            }

            // Read Configuration
            Properties config = new Properties();

            try (FileInputStream fis =
                    new FileInputStream("StudentData/config.properties")) {

                config.load(fis);
            }

            System.out.println("\nUsername: " +
                    config.getProperty("username"));

            System.out.println("Language: " +
                    config.getProperty("language"));

            System.out.println("\nAll Operations Completed!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
