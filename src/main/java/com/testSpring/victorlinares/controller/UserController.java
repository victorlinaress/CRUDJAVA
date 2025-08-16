package com.testSpring.victorlinares.controller;


import com.testSpring.victorlinares.business.UserService;
import com.testSpring.victorlinares.infrastructure.entitys.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")

public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<Void> salvarUser(@RequestBody User user){
    userService.salvarUsuario(user);
    return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<User> buscarUsuarioPorEmail(@RequestParam String email){
        return ResponseEntity.ok(userService.buscarUsuarioPorEmail(email));
        }

        @DeleteMapping
        public ResponseEntity<Void> deletarUsuarioPorEmail(@RequestParam String email){
        userService.deletarUsuarioPorEmail(email);
        return ResponseEntity.ok().build();
        }

        @PutMapping
        public ResponseEntity<Void> atualizarUsuarioPorId( Integer id, User user){
        userService.atualizarUsuarioPorId( id, user);
        return ResponseEntity.ok().build();



        }




    }

