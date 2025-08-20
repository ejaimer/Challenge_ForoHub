package com.edward.ForoHub.controller;

import com.edward.ForoHub.domain.topico.DatosDetalleTopico;
import com.edward.ForoHub.domain.topico.DatosRegistroTopico;
import com.edward.ForoHub.domain.topico.RegistroDeTopico;
import com.edward.ForoHub.domain.topico.Topico;
import com.edward.ForoHub.repository.TopicoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

@RestController //es un controlador REST, o sea, que expone endpoints HTTP que devuelven datos en formato JSON (no vistas HTML).
@RequestMapping("/topicos") //define que todos los endpoints de este controlador van a estar bajo la ruta base /topicos
public class TopicoController {
    @Autowired //inyecta automáticamente una instancia de TopicoRepository (interfaz que extiende JpaRepository)
    private RegistroDeTopico registroDeTopico;

    @Transactional //indica que este metodo se ejecuta dentro de una transacción de base de datos. Si ocurre un error en el proceso, se hace rollback automático.
    @PostMapping //mapea este metodo al verbo HTTP POST, o sea, lo llamas cuando envías datos para crear un nuevo recurso.
    public ResponseEntity registrarTopico(@RequestBody @Valid DatosRegistroTopico datosRegistroTopico, UriComponentsBuilder uriComponentsBuilder){
        //@RequestBody: le dice a Spring que el JSON del cuerpo de la petición debe convertirse en un objeto DatosRegistroTopico.
        //@Valid: aplica las validaciones definidas en DatosRegistroTopico (por ejemplo, @NotNull, @Size, etc).
        //UriComponentsBuilder: sirve para construir URLs dinámicamente (ejemplo: la URI del nuevo recurso creado).
        DatosDetalleTopico datosDetalleTopico = registroDeTopico.registrarTopico(datosRegistroTopico);

        //Construye la uri donde se puede acceder al recurso recien creado
        var uri = uriComponentsBuilder .path("/topicos/{id}").buildAndExpand(datosDetalleTopico.id()).toUri();

        //Devuelve una respuesta HTTP 201 (Created)
        //created(uri): agrega en el header Location la URI del nuevo recurso (/topicos/{id}).
        //body(new DatosDetalleTopico(topico)): envía en el cuerpo de la respuesta
        // los datos del tópico recién creado, pero en un DTO (DatosDetalleTopico)
        // para no exponer toda la entidad.
        return ResponseEntity.ok(datosDetalleTopico);

    }

}
