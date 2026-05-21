package sistemaVidaAluno.Service;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import sistemaVidaAluno.Entity.CursosEntity;
import sistemaVidaAluno.Repository.CursosRepository;

@Service
@RequiredArgsConstructor
public class CursosService {
	
	private final CursosRepository repository;
	
	public CursosEntity cadastrar(CursosEntity cursos) {
		return repository.save(cursos);
	}
	
	public CursosEntity buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Curso não encontrado"));
		
	}
	
	public CursosEntity atualizar(Long id, CursosEntity cursos) {
		
		CursosEntity cursoExistente = buscarPorId(id);
		
		cursoExistente.setNome(cursos.getNome());
		cursoExistente.setInstituicao(cursos.getInstituicao());;
		cursoExistente.setCargaHoraria(cursos.getCargaHoraria());
		cursoExistente.setArea(cursos.getArea());
		cursoExistente.setNivel(cursos.getNivel());
		cursoExistente.setStatus(cursos.getStatus());
		
		return repository.save(cursoExistente);
	}
	
	public void deletar(Long id) {
		CursosEntity cursos =  buscarPorId(id);
		
		repository.delete(cursos);
	}

}
