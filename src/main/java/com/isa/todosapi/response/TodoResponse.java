package com.isa.todosapi.response;

public class TodoResponse {

    // id olması response da frontend için önemli
    // // Frontend'de todo listesi
    //const todos = [
    //    { id: 1, title: "Alışveriş yap" },
    //    { id: 2, title: "Spor yap" }
    //];
    //
    //// ID olmadan silme işlemi zor:
    //const handleDelete = async (id) => {
    //    await axios.delete(`/api/todos/${id}`);
    //    setTodos(todos.filter(todo => todo.id !== id));
    //}
    private long id;
    private String title;
    private String description;
    private int priority;
    private boolean complete;

    public TodoResponse(long id, String title, String description, int priority, boolean complete) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.complete = complete;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public boolean isComplete() {
        return complete;
    }

    public void setComplete(boolean complete) {
        this.complete = complete;
    }
}
