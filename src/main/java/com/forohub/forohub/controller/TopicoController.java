package com.forohub.forohub.controller;

import com.forohub.forohub.dto.DatosActualizarTopico;
import com.forohub.forohub.dto.DatosRegistroTopico;
import com.forohub.forohub.dto.DatosRespuestaTopico;
import com.forohub.forohub.model.Topico;
import com.forohub.forohub.model.Usuario;
import com.forohub.forohub.repository.TopicoRepository;
import com.forohub.forohub.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoRepository topicoRepository;
    private final UsuarioRepository usuarioRepository;

    public TopicoController(TopicoRepository topicoRepository, UsuarioRepository usuarioRepository) {
        this.topicoRepository = topicoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    // POST crear topico
    @PostMapping
    public Topico registrarTopico(@RequestBody @Valid DatosRegistroTopico datos){

        if(topicoRepository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())){
            throw new RuntimeException("Ya existe un topico con el mismo titulo y mensaje");
        }

        Usuario autor = usuarioRepository.findById(datos.usuarioId())
                .orElseThrow(() -> new RuntimeException("Autor no encontrado"));

        Topico topico = new Topico();
        topico.setTitulo(datos.titulo());
        topico.setMensaje(datos.mensaje());
        topico.setAutor(autor);
        topico.setStatus("ABIERTO");

        return topicoRepository.save(topico);
    }

    @GetMapping
    public Page<DatosRespuestaTopico> listarTopicos(Pageable paginacion){
        return topicoRepository.findAll(paginacion)
                .map(DatosRespuestaTopico::new);
    }

    @GetMapping("/{id}")
    public Topico obtenerTopico(@PathVariable Long id){

        return topicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Topico no encontrado"));
    }

    @PutMapping("/{id}")
    public Topico actualizarTopico(@PathVariable Long id,
                                   @RequestBody @Valid DatosActualizarTopico datos){

        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Topico no encontrado"));

        topico.setTitulo(datos.titulo());
        topico.setMensaje(datos.mensaje());

        return topicoRepository.save(topico);
    }

    @DeleteMapping("/{id}")
    public void eliminarTopico(@PathVariable Long id){

        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Topico no encontrado"));

        topicoRepository.delete(topico);
    }

}