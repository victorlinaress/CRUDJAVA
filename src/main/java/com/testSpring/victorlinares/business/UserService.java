package com.testSpring.victorlinares.business;

import com.testSpring.victorlinares.infrastructure.entitys.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repository.UserRepository;



@Service
public class UserService {
    private final UserRepository repository;


    @Autowired
    public UserService(UserRepository repository) { //injecao de dependência
        this.repository = repository;
    }

    public void salvarUsuario(User user){
        repository.saveAndFlush(user);

    }

    public User buscarUsuarioPorEmail(String email){
        return repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email não encontrado"));
    }

    public void deletarUsuarioPorEmail(String email){
        repository.deleteByEmail(email);
    }

    public void atualizarUsuarioPorId(Integer id, User user) {
        User userEntity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found")); // busca pelo id, lança erro se não achar

            User userAtualizado = User.builder()
                    .id(userEntity.getId())
                    .email (user.getEmail() != null
                            ? user.getEmail() //atualiza o email se for informado pelo user
                            : userEntity.getEmail()) //mantém o email atual
                    .name(user.getName() != null
                    ? user.getName() //atualiza o name se for informado pelo user
                    : userEntity.getName()) //mantém o name atual
            .build();

repository.saveAndFlush(userAtualizado);

        }
    }

