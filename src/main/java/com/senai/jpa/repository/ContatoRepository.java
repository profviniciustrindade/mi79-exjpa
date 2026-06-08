package com.senai.jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.senai.jpa.model.Contato;
//anotações para informar ao spring que é um repositório
@Repository
//configuração para que o jpa entenda e faça transações com o banco.
public interface ContatoRepository extends JpaRepository<Contato,Long> {
    //função customizada para verificar se existe por contato pelo nome
    boolean existsByNome(String nome);
} 