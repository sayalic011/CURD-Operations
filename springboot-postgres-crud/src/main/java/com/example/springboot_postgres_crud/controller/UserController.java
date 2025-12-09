package com.example.springboot_postgres_crud.controller;

import com.example.springboot_postgres_crud.dto.UserDTO;
import com.example.springboot_postgres_crud.service.UserService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin("*")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<UserDTO> save(@RequestBody UserDTO dto) {
        return ResponseEntity.ok(service.saveEmployee(dto));
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<UserDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // FIND BY USERNAME (fname)
    @GetMapping("/username/{fname}")
    public ResponseEntity<UserDTO> getByUsername(@PathVariable String fname) {
        return ResponseEntity.ok(service.findByUsername(fname));
    }

    // UPDATE (id not editable)
    @PutMapping("/{id}")
    public ResponseEntity<UserDTO> update(@PathVariable Long id,
                                              @RequestBody UserDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Employee deleted: " + id);
    }
}
