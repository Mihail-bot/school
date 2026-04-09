package ru.hogwards.school.service;

import org.springframework.stereotype.Service;
import ru.hogwards.school.model.Faculty;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class FacultyService {
    private Map<Long, Faculty> faculties = new HashMap<>();
    private Long idCounter = 0L;

    // Создать факультет (автоматически присваивает id)
    public Faculty create(String name, String color) {
        Faculty faculty = new Faculty(++idCounter, name, color);
        faculties.put(idCounter, faculty);
        return faculty;
    }

    // Прочитать факультет по id
    public Faculty getById(Long id) {
        return faculties.get(id);
    }

    // Получить все факультеты
    public Map<Long, Faculty> getAll() {
        return faculties;
    }

    // Обновить факультет по id
    public boolean update(Long id, String name, String color) {
        if (faculties.containsKey(id)) {
            Faculty faculty = faculties.get(id);
            faculty.setName(name);
            faculty.setColor(color);
            return true;
        }
        return false;
    }

    // Удалить факультет по id
    public boolean delete(Long id) {
        return faculties.remove(id) != null;
    }

    public List<Faculty> findByColor(String color) {
        return faculties.values().stream()
                .filter(faculty -> faculty.getColor().equalsIgnoreCase(color))
                .toList();
    }
}
