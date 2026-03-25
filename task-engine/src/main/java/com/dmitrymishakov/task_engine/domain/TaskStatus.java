package com.dmitrymishakov.task_engine.domain;

/**
 * Перечисление статусов задачи
 */
public enum TaskStatus {

    /**
     * Активная задача
     */
    ACTIVE,

    /**
     * Завершенная задача
     */
    COMPLETED,

    /**
     * Просроченая задача
     */
    OVERDUE
}
