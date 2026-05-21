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
import sistemaVidaAluno.Entity.AlunoEntity;
import sistemaVidaAluno.Service.AlunoService;

@RestController
@RequestMapping("/aluno")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AlunoController {
	
	private final AlunoService alunoservice;
	
	@PostMapping
	public AlunoEntity cadastrar(@RequestBody AlunoEntity aluno) {
		return alunoservice.cadastrar(aluno);
	}
	
	@GetMapping
	public List<AlunoEntity> listar() {
		return alunoservice.listar();
		}

	@GetMapping("/{id}")
	public AlunoEntity buscarPorId(@PathVariable Long id) {
		return alunoservice.buscarPorId(id);
	}
	
	@PutMapping("/{id}")
	public AlunoEntity atualizar(
			@PathVariable Long id,
			@RequestBody AlunoEntity aluno) {
		
		return alunoservice.atualizar(id,  aluno);
}

@DeleteMapping("/{id}")
public String deletar(@PathVariable Long id) {
	alunoservice.deletar(id);
	
	return "Aluno deletado com sucesso";
}
}
