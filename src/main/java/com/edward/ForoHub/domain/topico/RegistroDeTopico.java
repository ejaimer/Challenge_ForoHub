package com.edward.ForoHub.domain.topico;

import com.edward.ForoHub.domain.Usuario.Usuario;
import com.edward.ForoHub.domain.curso.Curso;
import com.edward.ForoHub.repository.CursoRepository;
import com.edward.ForoHub.repository.TopicoRepository;
import com.edward.ForoHub.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RegistroDeTopico {
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private CursoRepository cursoRepository;
    @Autowired
    private TopicoRepository topicoRepository;

    Usuario usuario = new Usuario();
    Curso curso = new Curso();

    public DatosDetalleTopico registrarTopico(DatosRegistroTopico datosRegistroTopico){
        Optional usuarioRegitrarTopico= usuarioRepository.findById(datosRegistroTopico.idAutor());
        if(!usuarioRegitrarTopico.isPresent()){
            throw new RuntimeException("No existe el usuario con el id solicitado");
        }else {
            usuario = (Usuario) usuarioRegitrarTopico.get();
        }

        Optional cursoRegistrarTopico = cursoRepository.findById(datosRegistroTopico.idCurso());

        if(!cursoRegistrarTopico.isPresent()){
            throw new RuntimeException("No existe el curso con el id solicitado");
        }else {
            curso = (Curso) cursoRegistrarTopico.get();
        }

        Topico topico = new Topico(null, datosRegistroTopico.titulo(), datosRegistroTopico.mensaje(),
                datosRegistroTopico.fechaCreacion(),"abierto",usuario,curso,null);

        topicoRepository.save(topico);

        return new DatosDetalleTopico(topico);
    }

}
