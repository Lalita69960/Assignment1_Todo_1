package se.Lexicon.model;

public class TodoItemTask {


    private int id;
    private boolean assigned;
    private TodoItem todoItem;
    private Person assignee;

    public TodoItemTask(int id, TodoItem todoItem, Person assignee) {
        if (todoItem == null || assignee == null) {
            throw new IllegalArgumentException("TodoItem and Assignee cannot be null.");
        }
        this.id = id;
        this.todoItem = todoItem;
        this.assignee = assignee;
        this.assigned = true;
    }

    public int getId() { return id; }

    public boolean isAssigned() { return assigned; }

    public void setAssigned(boolean assigned) { this.assigned = assigned; }

    public TodoItem getTodoItem() { return todoItem; }

    public void setTodoItem(TodoItem todoItem) {
        if (todoItem == null) throw new IllegalArgumentException("TodoItem is required.");
        this.todoItem = todoItem;
    }

    public Person getAssignee() { return assignee; }

    public void setAssignee(Person assignee) {
        if (assignee == null) throw new IllegalArgumentException("Assignee is required.");
        this.assignee = assignee;
    }

    public String getSummary() {
        return "id: " + id + ", assigned: " + assigned + ", todoItem: [" + todoItem.getSummary() +
                "], assignee: [" + assignee.getSummary() + "]";
    }






}
