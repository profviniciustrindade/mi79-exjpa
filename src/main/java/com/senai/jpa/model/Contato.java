package com.senai.jpa.model;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
//serve para o spring identificar que é uma entidade
@Entity
//serve para criar um construtor com todos os argumentos
@AllArgsConstructor
//serve para criar um construtor sem argumentos
@NoArgsConstructor
//serve para configurar a tabela com o nome "contato" 
// se não utilizar ele assume que o nome da tabela é o nome da entidade
@Table(name="contato")
// cria os getters
@Getter
// cria os setters
@Setter
public class Contato {
    // identifica o atributo como id para o jpa
    @Id
    // configura como auto incrementavel
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    // altera o nome da coluna no branco, e torna ela podendo ser nula
    @Column(name = "nome_contato", nullable = true)
    private String nome;

    @Column(name = "numero_contato", nullable = true)
    private String numero;

    public Contato(String nome, String numero){
        this.nome=nome;
        this.numero=numero;
    }
}
