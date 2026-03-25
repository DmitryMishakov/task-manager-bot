package com.dmitrymishakov.task_engine.service;

import com.dmitrymishakov.task_engine.domain.Task;

import java.util.List;
import java.util.Optional;

/**
 * Сервис для работы с задачами
 */
public interface TaskService {

    /**
     * Создание новой задачи
     *
     * @param text текст задачи
     * @return созданная задача
     */
    Task createTask(String text);

    /**
     * Получение списка задач на сегодня
     *
     * @return список задач
     */
    List<Task> getTodayTasks();

    /**
     * Изменение задачи на выполненную
     *
     * @param id идентификатор задачи
     * @return измененная задача, если она существует и не была завершена
     */
    Optional<Task> completeTask(Long id);
}
