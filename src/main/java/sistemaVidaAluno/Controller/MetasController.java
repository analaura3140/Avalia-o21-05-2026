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
import sistemaVidaAluno.Entity.MetasEntity;
import sistemaVidaAluno.Service.MetasService;

@RestController
@RequestMapping("/metas")
@RequiredArgsConstructor
@CrossOrigin("*")
public class MetasController {
   
	private final MetasService service;
	
	@PostMapping
	public MetasEntity cadastrar(@RequestBody MetasEntity metas) {
		return service.cadastrar(metas);
	}
	
	@GetMapping
	public List<MetasEntity> listar(){
		return service.listar();

	}
	
	@GetMapping("/{id")
	public MetasEntity buscarPorId(@PathVariable Long id) {
		return service.buscarPorId(id);
		
	}
	
	@PutMapping("/{id")
	public MetasEntity atualizar( @PathVariable Long id, @RequestBody MetasEntity metas) {
		return service.atualizar(id,  metas);
	}
	
	@DeleteMapping("/{id")
	public String deletar(@PathVariable Long id) {
		service.deletar(id);
		
		return "Meta deletada";
	}
}
