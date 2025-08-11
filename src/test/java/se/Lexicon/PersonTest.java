package se.Lexicon;

import org.junit.Test;
import se.Lexicon.model.Person;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PersonTest {
    @Test
    public void testGetSummary() {
        Person p = new Person(1, "Nisse", "Olsson", "nisse@gmail.com");
        String expected = "id: 1, name: Nisse Olsson, email: nisse@gmail.com";
        assertEquals(expected, p.getSummary());
    }

    @Test
    public void testNullFirstNameThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Person(1, null, "Last", "email@example.com"));
    }










}
