import javax.swing.*;
import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;

public class PersonReader {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        ArrayList<Person> people = new ArrayList<>();

        try {
            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                Path file = chooser.getSelectedFile().toPath();
                try (BufferedReader reader = Files.newBufferedReader(file)) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        String[] parts = line.split(",\\s*");
                        if (parts.length == 5) {
                            people.add(new Person(parts[0], parts[1], parts[2], parts[3], Integer.parseInt(parts[4])));
                        }
                    }
                }
                System.out.printf("%-12s %-12s %-8s %-6s %-4s%n", "FirstName", "LastName", "ID#", "Title", "YOB");
                for (Person p : people) {
                    System.out.printf("%-12s %-12s %-8s %-6s %-4d%n",
                            p.getFirstName(), p.getLastName(), p.getID(), p.getTitle(), p.getYOB());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}