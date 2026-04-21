package proj01.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import proj01.model.Usuario;
import proj01.repository.UsuarioRepository;

@RestController
@RequestMapping("/usuarios") // O endereço da sua API será localhost:8080/usuarios
public class UsuarioController {

    @Autowired
    private UsuarioRepository repository; // Liga o controller ao banco

    @GetMapping
    public List<Usuario> listar() {
        return repository.findAll(); // Busca todos os usuários no banco
    }
}