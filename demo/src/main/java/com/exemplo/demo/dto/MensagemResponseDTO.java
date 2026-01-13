package com.exemplo.demo.dto;

public class MensagemResponseDTO {

    private Long id;
    private String texto;

    public MensagemResponseDTO(Long id, String texto) {
        this.id = id;
        this.texto = texto;
    }

    public Long getId() {
        return id;
    }

    public String getTexto() {
        return texto;
    }
}
