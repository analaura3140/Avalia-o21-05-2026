package sistemaVidaAluno.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import sistemaVidaAluno.Entity.TarefasEntity;
import sistemaVidaAluno.Service.TarefasService;

@RestController
@RequestMapping("/tarefas")
@RequiredArgsConstructor
@CrossOrigin("*")


public class TarefasController {

	private final TarefasService service;

	@PostMapping
	public TarefasEntity cadastrar(@RequestBody TarefasEntity tarefas) {
		return service.cadastrar(tarefas);
	}
	
	@GetMapping
	public List<TarefasEntity> listar(){
		return service.listar();
	}
	
	@GetMapping("/{id")
	public TarefasEntity buscarPorId(@PathVariable Long id) {
		return service.buscarPorId(id);
	}
	
	@PutMapping("/{id")
	public TarefasEntity atualizar( @PathVariable Long id, @RequestBody TarefasEntity tarefa) {
		return service.atualizar(id,  tarefa);
		
	}
	
	@DeleteMapping("/{id")
	public String deletar(@PathVariable Long id) {
		service.deletar(id);
		
		return "Tarefa deletada com sucesso";
	}
	
}

