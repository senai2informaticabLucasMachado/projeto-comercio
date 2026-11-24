package br.com.senai.infob.backend.projeto_comercio.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table (name="usuario")
public class Usuario {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer Id;
    
    @Column (name="nome")
    private String nome;
    
    @Column (name="email")
    private String email;
    
    @Column (name="senha")
    private String senha;
    public Usuario() {
    }
    public Usuario(Integer id, String nome, String email, String senha) {
        Id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }
    public Integer getId() {
        return Id;
    }
    public void setId(Integer id) {
        Id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getSenha() {
        return senha;
    }
    public void setSenha(String senha) {
        this.senha = senha;
    }

    
}
