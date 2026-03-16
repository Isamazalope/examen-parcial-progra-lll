package com.parcial.structure;

import com.parcial.model.Task;

/**
 * Nodo de una lista enlazada que almacena una Task y referencia al siguiente nodo.
 */
public class Node {

    private Task task;
    private Node next;

    public Node(Task task) {
        this.task = task;
        this.next = null;
    }

    public Task getTask() {
        return task;
    }

    public void setTask(Task task) {
        this.task = task;
    }

    public Node getNext() {
        return next;
    }

    public void setNext(Node next) {
        this.next = next;
    }
}
