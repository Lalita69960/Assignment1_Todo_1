package se.Lexicon;

import org.junit.jupiter.api.Test;
import se.Lexicon.model.Person;
import se.Lexicon.model.TodoItem;
import se.Lexicon.model.TodoItemTask;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class TodoItemTaskTest {

    @Test
    void testGetSummary() {
        Person creator = new Person(1, "Nisse", "Olsson", "nisse@gmail.com");
        TodoItem item = new TodoItem(101, "Buy milk", "2 liters of milk", LocalDate.now().plusDays(2), creator);
        Person assignee = new Person(2, "Anna", "Smith", "anna@example.com");

        TodoItemTask task = new TodoItemTask(201, item, assignee);

        String expected = "id: 201, assigned: true, todoItem: [" + item.getSummary() +
                "], assignee: [" + assignee.getSummary() + "]";
        assertEquals(expected, task.getSummary());
    }

    @Test
    void testConstructorThrowsExceptionIfTodoItemIsNull() {
        Person assignee = new Person(2, "Anna", "Smith", "anna@example.com");
        assertThrows(IllegalArgumentException.class, () -> new TodoItemTask(202, null, assignee));
    }

    @Test
    void testConstructorThrowsExceptionIfAssigneeIsNull() {
        Person creator = new Person(1, "Nisse", "Olsson", "nisse@gmail.com");
        TodoItem item = new TodoItem(103, "Pay bills", "Electricity bill", LocalDate.now(), creator);
        assertThrows(IllegalArgumentException.class, () -> new TodoItemTask(203, item, null));
    }

    @Test
    void testSetAssigned() {
        Person creator = new Person(1, "Nisse", "Olsson", "nisse@gmail.com");
        TodoItem item = new TodoItem(104, "Call doctor", "Annual checkup", LocalDate.now(), creator);
        Person assignee = new Person(2, "Anna", "Smith", "anna@example.com");

        TodoItemTask task = new TodoItemTask(204, item, assignee);
        task.setAssigned(false);

        assertFalse(task.isAssigned());
    }






}
