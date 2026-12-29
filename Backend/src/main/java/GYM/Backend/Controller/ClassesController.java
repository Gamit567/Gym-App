package GYM.Backend.Controller;

import GYM.Backend.Entites.Classes;
import GYM.Backend.Service.ClassesService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/classes")
public class ClassesController {

    private final ClassesService classesService;

    public ClassesController(ClassesService classesService) {
        this.classesService = classesService;
    }

    public record CreateClassRequest(String name, Date start, int capacity) {}

    @GetMapping("/all")
    public ResponseEntity<List<Classes>> findAll() {
        List<Classes> classes = classesService.findAll().stream()
                .toList();
        return ResponseEntity.ok(classes);
    }

    @PostMapping
    public ResponseEntity<Classes> create(@RequestBody CreateClassRequest request) {
        var created = classesService.createClass(request.name(), request.start(), request.capacity());
        return ResponseEntity.status(HttpStatus.CREATED).body((created));
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<Classes> cancel(@PathVariable long id) {
        return ResponseEntity.ok(classesService.cancel_class(id));
    }
}