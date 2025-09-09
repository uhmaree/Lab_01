import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PersonTest {

    @Test
    public void testGetFirstName() {
        Person p = new Person("John", "Doe", "123456", "Mr.", 1980);
        assertEquals("John", p.getFirstName());
    }

    @Test
    public void testFormalName() {
        Person p = new Person("John", "Doe", "123456", "Dr.", 1980);
        assertEquals("Dr. John Doe", p.formalName());
    }

    @Test
    public void testGetYOB() {
        Person p = new Person("John", "Doe", "123456", "Mr.", 1980);
        assertEquals(1980, p.getYOB());
    }

    @Test
    public void testToCSV() {
        Person p = new Person("John", "Doe", "123456", "Mr.", 1980);
        assertEquals("John,Doe,123456,Mr.,1980", p.toCSV());
    }
}