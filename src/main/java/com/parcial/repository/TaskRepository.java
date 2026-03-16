package com.parcial.repository;

import com.parcial.model.Task;
import com.parcial.structure.QueueStructure;
import org.springframework.stereotype.Repository;

/**
 * Repositorio que almacena las tareas en memoria usando QueueStructure.
 */
@Repository
public class TaskRepository {

    private final QueueStructure queue;

    public TaskRepository() {
        this.queue = new QueueStructure();
    }

    /**
     * Agrega una tarea a la cola.
     */
    public void addTask(Task task) {
        queue.enqueue(task);
    }

    /**
     * Obtiene la siguiente tarea (la del frente) sin eliminarla.
     *
     * @return la tarea del frente, o null si la cola está vacía
     */
    public Task getNextTask() {
        return queue.front();
    }

    /**
     * Elimina y devuelve la primera tarea de la cola.
     *
     * @return la tarea eliminada, o null si la cola está vacía
     */
    public Task removeTask() {
        return queue.dequeue();
    }
}
