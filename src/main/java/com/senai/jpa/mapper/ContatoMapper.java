package com.senai.jpa.mapper;

import org.springframework.stereotype.Component;

import com.senai.jpa.dto.ContatoRequestDto;
import com.senai.jpa.dto.ContatoResponseDto;
import com.senai.jpa.model.Contato;

@Component
public class ContatoMapper {
    public Contato toEntity(ContatoRequestDto contatoRequestDto){
        return new Contato(
            contatoRequestDto.nome(),
            contatoRequestDto.numero()
        );
    }

    public ContatoResponseDto toResponseDto(Contato contato){
        return new ContatoResponseDto(
            contato.getId(),
            contato.getNome(),
            contato.getNumero()
        );
    }
}
