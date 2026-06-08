package com.senai.jpa.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.senai.jpa.dto.ContatoRequestDto;
import com.senai.jpa.dto.ContatoResponseDto;
import com.senai.jpa.mapper.ContatoMapper;
import com.senai.jpa.model.Contato;
import com.senai.jpa.repository.ContatoRepository;


import lombok.RequiredArgsConstructor;
//anotação para informar ao spring que é service
@Service
//anotação para informarao spring para injetar as dependências via construtor
@RequiredArgsConstructor
public class ContatoService {
    private final ContatoRepository contatoRepository;
    
    private final ContatoMapper contatoMapper;

    public ContatoResponseDto criarContato(ContatoRequestDto requestDto){
        // verificar se existe por nome
        if(contatoRepository.existsByNome(requestDto.nome())){
            throw new RuntimeException("O contato já existe!");
        }

        // transforma em entidade
        Contato contato = contatoMapper.toEntity(requestDto);

        //salva no banco de dados
        contatoRepository.save(contato);

        //transforma em response
        return contatoMapper.toResponseDto(contato);
    }

    public List<ContatoResponseDto> buscarTodos(){
        //busca todos os contatos do banco de dados
        List<Contato> contatos = contatoRepository.findAll();

        //transforma cada contato da lista em um contato response
        return contatos.stream()
            .map(contatoMapper::toResponseDto)
            .toList();
    }

    public ContatoResponseDto buscarPorId(Long id){
        // busca um contato no banco de dados pelo id, caso não encontrar retorna exception
        Contato contato = contatoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contato Não existe!"));

        return contatoMapper.toResponseDto(contato);
    }

    public ContatoResponseDto atualizarPorId(Long id, ContatoRequestDto contatoRequestDto){
        // busca um contato no banco de dados pelo id, caso não encontrar retorna exception
        Contato contato = contatoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contato Não existe!"));

        //atualiza as novas informações no objeto
        contato.setNome(contatoRequestDto.nome());
        contato.setNumero(contatoRequestDto.numero());

        //salva o contato após atualização no banco
        contatoRepository.save(contato);

        //transforma em response
        return contatoMapper.toResponseDto(contato);
    }

    public void deletarPorId(Long id){
        // verifica se o contato existe no banco de dados, se não existe retorna exception
        if(!contatoRepository.existsById(id)){
            throw new RuntimeException("Contato Não existe!");
        }

        contatoRepository.deleteById(id);
    }
}
