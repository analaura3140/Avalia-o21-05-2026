package sistemaVidaAluno.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sistemaVidaAluno.Entity.TarefasEntity;

public interface TarefasRepository extends JpaRepository<TarefasEntity, Long> {

}
