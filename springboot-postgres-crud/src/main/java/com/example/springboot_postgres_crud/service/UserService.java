package com.example.springboot_postgres_crud.service;

import com.example.springboot_postgres_crud.dto.UserDTO;
import com.example.springboot_postgres_crud.exception.ResourceNotFoundException;
import com.example.springboot_postgres_crud.model.User;
import com.example.springboot_postgres_crud.repository.UserRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository repo;
    private final Logger log = LoggerFactory.getLogger(UserService.class);

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    // Convert Entity → DTO
    private UserDTO toDTO(User e) {
        return new UserDTO(e.getId(), e.getFname(), e.getLname(),
                e.getCity(), e.getPhoneNo());
    }

    // Convert DTO → Entity
    private User toEntity(UserDTO d) {
        return new User(d.getFname(), d.getLname(), d.getCity(), d.getPhoneNo());
    }

    // Create
    public UserDTO saveEmployee(UserDTO dto) {
        long start = System.currentTimeMillis();
        try {
            User saved = repo.save(toEntity(dto));
            log.info("saveEmployee took {} ms", System.currentTimeMillis() - start);
            return toDTO(saved);
        } catch (Exception e) {
            log.error("saveEmployee error: " + e.getMessage());
            throw e;
        }
    }

    // Get All
    public List<UserDTO> getAll() {
        long start = System.currentTimeMillis();
        try {
            List<UserDTO> list = repo.findAll().stream()
                    .map(this::toDTO)
                    .collect(Collectors.toList());
            log.info("getAll took {} ms", System.currentTimeMillis() - start);
            return list;
        } catch (Exception e) {
            log.error("getAll error: " + e.getMessage());
            throw e;
        }
    }

    // Get by Id
    public UserDTO getById(Long id) {
        try {
            User emp = repo.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Employee not found: " + id));

            return toDTO(emp);

        } catch (Exception e) {
            log.error("getById error: " + e.getMessage());
            throw e;
        }
    }

    // Get by username (fname)
    public UserDTO findByUsername(String fname) {
        try {
            User emp = repo.findByFname(fname)
                    .orElseThrow(() -> new ResourceNotFoundException("User not found: " + fname));
            return toDTO(emp);
        } catch (Exception e) {
            log.error("findByUsername error: " + e.getMessage());
            throw e;
        }
    }

    // UPDATE (id not editable)
    public UserDTO update(Long id, UserDTO dto) {
        try {
            User emp = repo.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Employee not found: " + id));

            // Update only editable fields
            emp.setFname(dto.getFname());
            emp.setLname(dto.getLname());
            emp.setCity(dto.getCity());
            emp.setPhoneNo(dto.getPhoneNo());

            return toDTO(repo.save(emp));

        } catch (Exception e) {
            log.error("update error: " + e.getMessage());
            throw e;
        }
    }

    // Delete
    public void delete(Long id) {
        try {
            repo.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Employee not found: " + id));
            repo.deleteById(id);
        } catch (Exception e) {
            log.error("delete error: " + e.getMessage());
            throw e;
        }
    }
}
