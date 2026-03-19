package br.com.thnocard.gof_java.controller;

import br.com.thnocard.gof_java.model.Users;
import br.com.thnocard.gof_java.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/users") // Prefixo para re-direcionar a página
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping() // Mapeando o caminho...
    public List<Users> getUsers() {
        return userRepository.findAll();
    }

    @GetMapping("/{username}") // Obtendo informações de um(a) usuário(a)
    public Users getOne(@PathVariable("username") String username) {
        return userRepository.findByUsername(username);
    }

    @DeleteMapping("/{idUser}")
    public void delete(@PathVariable("idUser") Integer idUser) {
        userRepository.deleteById(idUser);
    }

    @PostMapping()
    public void postUser(@RequestBody Users user) {
        userRepository.save(user);

    }

    @PutMapping()
    public void putUser(@RequestBody Users user) {
        userRepository.save(user);
    }

}