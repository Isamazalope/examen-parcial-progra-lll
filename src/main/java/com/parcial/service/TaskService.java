package com.parcial.service;

import com.parcial.model.Task;
import com.parcial.repository.TaskRepository;
import org.springframework.stereotype.Service;

/**
 * Servicio que orquesta la lógica de negocio para las tareas.
 */
@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    /**
     * Agrega una tarea a la cola.
     */
    public void enqueueTask(Task task) {
        taskRepository.addTask(task);
    }

    /**
     * Obtiene la tarea del frente sin eliminarla.
     *
     * @return la tarea del frente, o null si la cola está vacía
     */
    public Task getFrontTask() {
        return taskRepository.getNextTask();
    }

    /**
     * Elimina y devuelve la tarea del frente.
     *
     * @return la tarea eliminada, o null si la cola está vacía
     */
    public Task dequeueTask() {
        return taskRepository.removeTask();
    }
}
