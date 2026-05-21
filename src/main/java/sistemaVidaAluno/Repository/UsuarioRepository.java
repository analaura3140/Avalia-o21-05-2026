package sistemaVidaAluno.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sistemaVidaAluno.Entity.UsuarioEntity;

public interface UsuarioRepository  extends JpaRepository<UsuarioEntity, Long> {
	
	UsuarioEntity findByEmail(String email);

}
