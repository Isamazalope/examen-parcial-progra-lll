package com.parcial.controller;

import com.parcial.model.Task;
import com.parcial.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Controlador REST para gestionar tareas en la cola.
 */
@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    /**
     * POST /tasks/enqueue - Agrega una tarea a la cola.
     */
    @PostMapping("/enqueue")
    public ResponseEntity<Map<String, Object>> enqueue(@RequestBody Task task) {
        taskService.enqueueTask(task);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Tarea agregada a la cola");
        response.put("task", task);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * GET /tasks/front - Obtiene el primer elemento sin eliminarlo.
     */
    @GetMapping("/front")
    public ResponseEntity<Map<String, Object>> front() {
        Task task = taskService.getFrontTask();
        Map<String, Object> response = new HashMap<>();

        if (task == null) {
            response.put("message", "La cola está vacía");
            response.put("task", null);
            return ResponseEntity.ok(response);
        }

        response.put("message", "Tarea en el frente");
        response.put("task", task);
        return ResponseEntity.ok(response);
    }

    /**
     * DELETE /tasks/dequeue - Elimina el primer elemento de la cola.
     */
    @DeleteMapping("/dequeue")
    public ResponseEntity<Map<String, Object>> dequeue() {
        Task task = taskService.dequeueTask();
        Map<String, Object> response = new HashMap<>();

        if (task == null) {
            response.put("message", "La cola está vacía, no hay elementos para eliminar");
            response.put("task", null);
            return ResponseEntity.ok(response);
        }

        response.put("message", "Tarea eliminada de la cola");
        response.put("task", task);
        return ResponseEntity.ok(response);
    }
}
