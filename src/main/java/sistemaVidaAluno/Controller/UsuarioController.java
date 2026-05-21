package sistemaVidaAluno.Controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.RequiredArgsConstructor;
import sistemaVidaAluno.Entity.UsuarioEntity;
import sistemaVidaAluno.Service.UsuarioService;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
@CrossOrigin("*")
public class UsuarioController {

	private final UsuarioService service;
	
	@PostMapping("/cadastrar")
	public String cadastrar(@RequestBody UsuarioEntity usuario) {
		
		return service.cadastrar(usuario);
	}
	
	@PostMapping("/login")
	public String login(@RequestBody UsuarioEntity usuario) {
		return service.login(usuario);
	}
	
	@GetMapping("/logado")
	public UsuarioEntity logado() {
		return service.logado();
	}
}
