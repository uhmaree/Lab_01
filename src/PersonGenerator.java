import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.CREATE;

public class PersonGenerator {
    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();
        Scanner in = new Scanner(System.in);

        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDirectory.getPath() + "\\src\\persondata.txt");

        boolean done = false;
        do {
            String ID = SafeInput.getNonZeroLenString(in, "Enter the ID [digits only]");
            String firstName = SafeInput.getNonZeroLenString(in, "Enter the first name");
            String lastName = SafeInput.getNonZeroLenString(in, "Enter the last name");
            String title = SafeInput.getNonZeroLenString(in, "Enter the title");
            int YOB = SafeInput.getRangedInt(in, "Enter the year of birth", 1940, 2010);

            people.add(new Person(firstName, lastName, ID, title, YOB));
            done = SafeInput.getYNConfirm(in, "Are you done?");
        } while (!done);

        try (BufferedWriter writer = Files.newBufferedWriter(file, CREATE)) {
            for (Person p : people) {
                writer.write(p.toCSV());
                writer.newLine();
            }
            System.out.println("Data file written!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}