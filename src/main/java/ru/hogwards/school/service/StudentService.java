package ru.hogwards.school.service;

import org.springframework.stereotype.Service;
import ru.hogwards.school.model.Student;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class StudentService {
    private Map<Long, Student> students = new HashMap<>();
    private Long idCounter = 0L;

    // Создать студента (автоматически присваивает id)
    public Student create(String name, int age) {
        Student student = new Student(++idCounter, name, age);
        students.put(idCounter, student);
        return student;
    }

    // Прочитать студента по id
    public Student getById(Long id) {
        return students.get(id);
    }

    // Получить всех студентов
    public Map<Long, Student> getAll() {
        return students;
    }

    // Обновить студента по id
    public boolean update(Long id, String name, int age) {
        if (students.containsKey(id)) {
            Student student = students.get(id);
            student.setName(name);
            student.setAge(age);
            return true;
        }
        return false;
    }

    // Удалить студента по id
    public boolean delete(Long id) {
        return students.remove(id) != null;
    }

    public List<Student> findByAge(int age) {
        return students.values().stream()
                .filter(student -> student.getAge() == age)
                .toList();
    }
}
