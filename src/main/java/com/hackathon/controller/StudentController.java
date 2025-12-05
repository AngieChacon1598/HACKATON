package com.hackathon.controller;

import com.hackathon.entity.student;
import com.hackathon.repository.StudentRepository;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/v1/api/student")
@CrossOrigin(origins = "*")
public class StudentController {
    
    private static final Logger logger = LoggerFactory.getLogger(StudentController.class);
    
    @Autowired
    private StudentRepository studentRepository;
    
    @GetMapping
    public ResponseEntity<List<student>> getAllestudiantes() {
        logger.info("=== OPERACIÓN CRUD: GET - Listar todos los estudiantes ===");
        List<student> estudiantes = studentRepository.findAll();
        logger.info("estudiantes encontrados: {}", estudiantes.size());
        logger.debug("Lista de estudiantes: {}", estudiantes);
        return ResponseEntity.ok(estudiantes);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<student> getstudentById(@PathVariable Long id) {
        logger.info("=== OPERACIÓN CRUD: GET - Obtener estudiante por ID: {} ===", id);
        Optional<student> student = studentRepository.findById(id);
        if (student.isPresent()) {
            logger.info("Estudiante encontrado: ID={}, dni={}", id, student.get().getdni());
            return ResponseEntity.ok(student.get());
        } else {
            logger.warn("student no encontrado con ID: {}", id);
            return ResponseEntity.notFound().build();
        }
    }
    
    @PostMapping
    public ResponseEntity<student> createstudent(@Valid @RequestBody student student) {
        logger.info("=== OPERACIÓN CRUD: POST - Crear nuevo student ===");
        logger.info("Datos del estudante a crear - dni: {}, lastName: {}, firstName: {}, promotion: {}", 
                student.getdni(), student.getfirstName(), student.getlastName(), student.getpromotion());
        student nuevoStudent = studentRepository.save(student);
        logger.info("Estudiante creado exitosamente - ID: {}, dni: {}", nuevoStudent.getId(), nuevoStudent.getdni());
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoStudent);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<student> updatestudent(@PathVariable Long id, 
                                                    @Valid @RequestBody student studentDetails) {
        logger.info("=== OPERACIÓN CRUD: PUT - Actualizar studiante con ID: {} ===", id);
        logger.info("Datos a actualizar - dni: {}, firstName: {}, lastName: {}, promotion: {}", 
                studentDetails.getdni(), studentDetails.getlastName(), 
                studentDetails.getfirstName(), studentDetails.getpromotion());
        Optional<student> studentOptional = studentRepository.findById(id);
        
        if (studentOptional.isPresent()) {
            student student = studentOptional.get();
            logger.debug("student actual antes de actualizar: {}", student);
            student.setdni(studentDetails.getdni());
            student.setfirstName(studentDetails.getfirstName());
            student.setlastName(studentDetails.getlastName());
            student.setpromotion(studentDetails.getpromotion());
            
            student studentActualizado = studentRepository.save(student);
            logger.info("Estudiante actualizado exitosamente - ID: {}, firstName: {}", 
                    studentActualizado.getId(), studentActualizado.getdni());
            return ResponseEntity.ok(studentActualizado);
        }
        
        logger.warn("Estudiante no encontrado para actualizar con ID: {}", id);
        return ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletestudent(@PathVariable Long id) {
        logger.info("=== OPERACIÓN CRUD: DELETE - Eliminar student con ID: {} ===", id);
        if (studentRepository.existsById(id)) {
            Optional<student> student = studentRepository.findById(id);
            if (student.isPresent()) {
                logger.info("Eliminando student - ID: {}, dni: {}", id, student.get().getdni());
            }
            studentRepository.deleteById(id);
            logger.info("student eliminado exitosamente - ID: {}", id);
            return ResponseEntity.noContent().build();
        }
        
        logger.warn("student no encontrado para eliminar con ID: {}", id);
        return ResponseEntity.notFound().build();
    }
    
}

