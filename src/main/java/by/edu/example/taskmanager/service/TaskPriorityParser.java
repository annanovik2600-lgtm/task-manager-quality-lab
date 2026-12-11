package by.edu.example.taskmanager.service;

import by.edu.example.taskmanager.exception.InvalidTaskPriorityException;
import by.edu.example.taskmanager.model.TaskPriority;
import org.springframework.stereotype.Component;

import java.util.Locale;

/** Преобразует текстовое значение приоритета в {@link TaskPriority}. */
@Component
public class TaskPriorityParser {

    /**
     * Разбирает приоритет без учёта регистра и пробелов по краям.
     *
     * @param rawValue строка из запроса, может быть null
     * @return приоритет или null, если параметр не передан
     * @throws InvalidTaskPriorityException если значение не соответствует ни одному приоритету
     */
    public TaskPriority parse(String rawValue) {
        if (rawValue == null) {
            return null;
        }
        try {
            return TaskPriority.valueOf(rawValue.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException ex) {
            throw new InvalidTaskPriorityException(rawValue, ex);
        }
    }
}
