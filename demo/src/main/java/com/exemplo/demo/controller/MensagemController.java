package com.exemplo.demo.controller;

import com.exemplo.demo.dto.MensagemRequestDTO;
import com.exemplo.demo.dto.MensagemResponseDTO;
import com.exemplo.demo.mapper.MensagemMapper;
import com.exemplo.demo.service.MensagemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mensagens")
public class MensagemController {

    private final MensagemService service;

    public MensagemController(MensagemService service) {
        this.service = service;
    }

    @PostMapping
    public MensagemResponseDTO criar(@RequestBody MensagemRequestDTO request) {
        return MensagemMapper.toDTO(
                service.salvar(request.getTexto())
        );
    }

    @GetMapping
    public List<MensagemResponseDTO> listar() {
        return service.listar()
                .stream()
                .map(MensagemMapper::toDTO)
                .toList();
    }
}
