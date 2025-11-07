package com.example.authdemo.controller;

import com.example.authdemo.model.ERole;
import com.example.authdemo.model.Role;
import com.example.authdemo.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    @Autowired
    private RoleRepository roleRepository;

    /** Listar todos los roles */
    @GetMapping
    public List<Role> listRoles() {
        return roleRepository.findAll();
    }

    /** Crear un rol nuevo.
     *  Body: { "name": "ROLE_USER" } o { "name": "ROLE_ADMIN" }
     */
    @PostMapping
    public ResponseEntity<Role> createRole(@RequestBody Role role) {
        ERole name = role.getName();
        Optional<Role> existe = roleRepository.findByName(name);
        if (existe.isPresent()) {
            return ResponseEntity.badRequest().build();
        }
        Role saved = new Role(name);
        return ResponseEntity.ok(roleRepository.save(saved));
    }
}
