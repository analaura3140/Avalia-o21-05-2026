package sistemaVidaAluno.Service;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import sistemaVidaAluno.Entity.UsuarioEntity;
import sistemaVidaAluno.Repository.UsuarioRepository;

@Service
@RequiredArgsConstructor
public class UsuarioService {

	private final UsuarioRepository repository;
	
	private UsuarioEntity usuarioLogado;
	
	public String cadastrar(UsuarioEntity usuario) {
		
		UsuarioEntity usuarioExistente = repository.findByEmail(usuario.getEmail());
		
		if(usuarioExistente != null) {
			return "Email já cadastrado";
		}
		
		repository.save(usuario);
		
		return "Usuário cadastrado";
	}
	
	
	public String login(UsuarioEntity usuario) {
		
		UsuarioEntity usuarioBanco = repository.findByEmail(usuario.getEmail());
		
		if(usuarioBanco == null) {
			return "Usuário não encontrado";
		}
		
		if(!usuarioBanco.getSenha().equals(usuario.getSenha())) {
			
			return "Senha incorreta";
		
		}
		
		usuarioLogado = usuarioBanco;
		
		return "Login realizado";
	}
	
	public UsuarioEntity logado() {
		return usuarioLogado;
	}
}
