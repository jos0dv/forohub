package com.forohub.forohub.service;

import com.forohub.forohub.model.Topico;
import com.forohub.forohub.repository.TopicoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TopicoService {

    private final TopicoRepository topicoRepository;

    public TopicoService(TopicoRepository topicoRepository) {
        this.topicoRepository = topicoRepository;
    }

    public List<Topico> listarTopicos() {
        return topicoRepository.findAll();
    }

}