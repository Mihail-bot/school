package ru.hogwards.school.controller;

import org.springframework.web.bind.annotation.*;
import ru.hogwards.school.model.Faculty;
import ru.hogwards.school.service.FacultyService;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/faculty")
public class FacultyController {
    private final FacultyService facultyService;

    public FacultyController(FacultyService facultyService) {
        this.facultyService = facultyService;
    }

    // GET /faculty — получить все факультеты
    @GetMapping
    public Map<Long, Faculty> getAllFaculties() {
        return facultyService.getAll();
    }

    // GET /faculty/{id} — получить факультет по id
    @GetMapping("/{id}")
    public Faculty getFacultyById(@PathVariable Long id) {
        return facultyService.getById(id);
    }

    // POST /faculty — создать новый факультет
    @PostMapping
    public Faculty createFaculty(@RequestParam String name, @RequestParam String color) {
        return facultyService.create(name, color);
    }

    // PUT /faculty/{id} — обновить факультет по id
    @PutMapping("/{id}")
    public boolean updateFaculty(@PathVariable Long id,
                                 @RequestParam String name,
                                 @RequestParam String color) {
        return facultyService.update(id, name, color);
    }

    // DELETE /faculty/{id} — удалить факультет по id
    @DeleteMapping("/{id}")
    public boolean deleteFaculty(@PathVariable Long id) {
        return facultyService.delete(id);
    }

    @GetMapping("/color/{color}")
    public List<Faculty> getFacultiesByColor(@PathVariable String color) {
        return facultyService.findByColor(color);
    }
}
