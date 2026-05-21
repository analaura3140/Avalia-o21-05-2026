package sistemaVidaAluno.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sistemaVidaAluno.Entity.AlunoEntity;

public interface  AlunoRepository extends JpaRepository<AlunoEntity, Long> {
	
}


