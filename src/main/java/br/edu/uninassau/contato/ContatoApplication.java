package br.edu.uninassau.contato;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class ContatoApplication {

    @GetMapping("/contato")
    public String listarContato() {
        return "Contato listado com sucesso!";
    }

    @PostMapping("/contato")
    public String criarContato() {
        return "Contato criado com sucesso!";
    }

    @PutMapping("/contato")
    public String atualizarContato() {
        return "Contato atualizado com sucesso!";
    }

    @DeleteMapping("/contato")
    public String deletarContato() {
        return "Contato deletado com sucesso!";
    }

    public static void main(String[] args) {
        SpringApplication.run(ContatoApplication.class, args);
    }
}