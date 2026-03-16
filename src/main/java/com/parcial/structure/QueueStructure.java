package com.parcial.structure;

import com.parcial.model.Task;

/**
 * Estructura de datos Cola (Queue) implementada con nodos enlazados.
 * Sigue el principio FIFO (First In First Out).
 */
public class QueueStructure {

    private Node front;  // Primer elemento (cabeza)
    private Node rear;   // Último elemento (cola)

    public QueueStructure() {
        this.front = null;
        this.rear = null;
    }

    /**
     * Agrega una tarea al final de la cola.
     */
    public void enqueue(Task task) {
        Node newNode = new Node(task);

        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.setNext(newNode);
            rear = newNode;
        }
    }

    /**
     * Elimina y devuelve el primer elemento de la cola.
     *
     * @return la tarea del frente, o null si la cola está vacía
     */
    public Task dequeue() {
        if (front == null) {
            return null;
        }

        Task task = front.getTask();
        front = front.getNext();

        if (front == null) {
            rear = null;
        }

        return task;
    }

    /**
     * Devuelve el primer elemento sin eliminarlo.
     *
     * @return la tarea del frente, o null si la cola está vacía
     */
    public Task front() {
        if (front == null) {
            return null;
        }
        return front.getTask();
    }

    /**
     * Indica si la cola está vacía.
     */
    public boolean isEmpty() {
        return front == null;
    }
}
