package se.Lexicon;

import org.junit.jupiter.api.Test;
import se.Lexicon.model.Person;
import se.Lexicon.model.TodoItem;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TodoItemTest{

    @Test
    void testGetSummary() {
        Person creator = new Person(1, "Nisse", "Olsson", "nisse@gmail.com");
        TodoItem item = new TodoItem(101, "Buy milk", "2 liters of milk", LocalDate.now().plusDays(2), creator);

        String expected = "id: 101, title: Buy milk, description: 2 liters of milk, deadline: " +
                item.getDeadLine() + ", done: false, creator: [" + creator.getSummary() + "]";
        assertEquals(expected, item.getSummary());
    }

    @Test
    void testIsOverdueReturnsFalseIfNotPastDeadline() {
        Person creator = new Person(1, "Anna", "Smith", "anna@example.com");
        TodoItem item = new TodoItem(102, "Do homework", "Math exercises", LocalDate.now().plusDays(1), creator);

        assertFalse(item.isOverdue());
    }

    @Test
    void testIsOverdueReturnsTrueIfPastDeadlineAndNotDone() {
        Person creator = new Person(1, "Anna", "Smith", "anna@example.com");
        TodoItem item = new TodoItem(103, "Pay bills", "Electricity bill", LocalDate.now().minusDays(1), creator);

        assertTrue(item.isOverdue());
    }

    @Test
    void testConstructorThrowsExceptionIfTitleIsNull() {
        Person creator = new Person(1, "John", "Doe", "john@example.com");
        assertThrows(IllegalArgumentException.class, () ->
                new TodoItem(104, null, "Desc", LocalDate.now().plusDays(1), creator));
    }

    @Test
    void testConstructorThrowsExceptionIfDeadlineIsNull() {
        Person creator = new Person(1, "John", "Doe", "john@example.com");
        assertThrows(IllegalArgumentException.class, () ->
                new TodoItem(105, "Title", "Desc", null, creator));
    }

    @Test
    void testConstructorThrowsExceptionIfCreatorIsNull() {
        assertThrows(IllegalArgumentException.class, () ->
                new TodoItem(106, "Title", "Desc", LocalDate.now(), null));
    }




}
