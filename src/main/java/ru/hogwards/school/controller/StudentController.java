package ru.hogwards.school.controller;


import org.springframework.web.bind.annotation.*;
import ru.hogwards.school.model.Student;
import ru.hogwards.school.service.StudentService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/student")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // GET /student — получить всех студентов
    @GetMapping
    public Map<Long, Student> getAllStudents() {
        return studentService.getAll();
    }

    // GET /student/{id} — получить студента по id
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getById(id);
    }

    // POST /student — создать нового студента
    @PostMapping
    public Student createStudent(@RequestParam String name, @RequestParam int age) {
        return studentService.create(name, age);
    }

    // PUT /student/{id} — обновить студента по id
    @PutMapping("/{id}")
    public boolean updateStudent(@PathVariable Long id,
                                 @RequestParam String name,
                                 @RequestParam int age) {
        return studentService.update(id, name, age);
    }

    // DELETE /student/{id} — удалить студента по id
    @DeleteMapping("/{id}")
    public boolean deleteStudent(@PathVariable Long id) {
        return studentService.delete(id);
    }

    @GetMapping("/age/{age}")
    public List<Student> getStudentsByAge(@PathVariable int age) {
        return studentService.findByAge(age);
    }
}
