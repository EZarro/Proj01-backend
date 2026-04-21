package proj01.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import proj01.model.Usuario; // Isso importa sua classe Usuario

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Pronto! Agora você já pode salvar usuários no MySQL.
}