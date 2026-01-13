package com.exemplo.demo.service;

import com.exemplo.demo.entity.Mensagem;
import com.exemplo.demo.repository.MensagemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MensagemService {

    private final MensagemRepository repository;

    public MensagemService(MensagemRepository repository) {
        this.repository = repository;
    }

    public Mensagem salvar(String texto) {
        Mensagem mensagem = new Mensagem(texto);
        return repository.save(mensagem);
    }

    public List<Mensagem> listar() {
        return repository.findAll();
    }
}
