package sistemaVidaAluno.Service;


import java.util.List;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import sistemaVidaAluno.Entity.TarefasEntity;
import sistemaVidaAluno.Repository.TarefasRepository;


@Service
@RequiredArgsConstructor
public class TarefasService {

private final TarefasRepository repository;
	
	public TarefasEntity cadastrar(TarefasEntity tarefa) {
		return repository.save(tarefa);
	}
	
	public List<TarefasEntity> listar() {
		return repository.findAll();
	}
	
	public TarefasEntity buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Não encontrado"));
		
	}
	
	public TarefasEntity atualizar(Long id, TarefasEntity tarefa) {
		TarefasEntity tarefaExistente = buscarPorId(id);
		
		tarefaExistente.setTitulo(tarefa.getTitulo());
		tarefaExistente.setDescricao(tarefa.getDescricao());
		tarefaExistente.setMateria(tarefa.getMateria());
		tarefaExistente.setDataEntrega(tarefa.getDataEntrega());
		tarefaExistente.setPrioridade(tarefa.getPrioridade());
		tarefaExistente.setStatus(tarefa.getStatus());
		
		
		return repository.save(tarefaExistente);
	}
	
	public void deletar(Long id) {
		TarefasEntity tarefa = buscarPorId(id);
		
		repository.delete(tarefa);
	}}


