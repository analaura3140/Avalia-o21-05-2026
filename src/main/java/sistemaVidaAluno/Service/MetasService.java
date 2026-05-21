package sistemaVidaAluno.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import sistemaVidaAluno.Entity.MetasEntity;
import sistemaVidaAluno.Repository.MetasRepository;

@Service
@RequiredArgsConstructor
public class MetasService {
	
	private final MetasRepository repository;
	
	public MetasEntity cadastrar(MetasEntity metas) {
		return repository.save(metas);
	}

	public List<MetasEntity> listar(){
		return repository.findAll();
		
	}
	
	public MetasEntity buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Meta não encontrada"));
		
	}
	
	public MetasEntity atualizar(Long id, MetasEntity metas) {
		
		MetasEntity metaExistente = buscarPorId(id);
		
		metaExistente.setTitulo(metas.getTitulo());
		metaExistente.setDescricao(metas.getDescricao());
		metaExistente.setCategoria(metas.getCategoria());
		metaExistente.setPrazo(metas.getPrazo());
		metaExistente.setProgresso(metas.getProgresso());
		metaExistente.setStatus(metas.getStatus());
		
		return repository.save(metaExistente);
		
	}
	
	public void deletar(Long id) {
		MetasEntity metas = buscarPorId(id);
		
		repository.delete(metas);
	}
}


