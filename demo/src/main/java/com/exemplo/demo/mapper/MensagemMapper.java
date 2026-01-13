package com.exemplo.demo.mapper;

import com.exemplo.demo.dto.MensagemResponseDTO;
import com.exemplo.demo.entity.Mensagem;

public class MensagemMapper {

    public static MensagemResponseDTO toDTO(Mensagem mensagem) {
        return new MensagemResponseDTO(
                mensagem.getId(),
                mensagem.getTexto()
        );
    }
}
