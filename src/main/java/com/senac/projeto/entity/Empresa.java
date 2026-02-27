package com.senac.projeto.entity;

import jakarta.persistence.*;

import java.util.Set;

@Entity
public class Empresa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "empresa_id", nullable = false)
    private int id;
    @Column(name = "empresa_nome", nullable = false)
    private String nome;
    @Column(name = "empresa_cnpj",nullable = false)
    private String cnpj;
    @Column(name = "empresa_endereco",nullable = false)
    private String endereco;

    @OneToMany(mappedBy = "empresa")
    private Set<Projeto> projetos;

    public Set<Projeto> getProjetos() {
        return projetos;
    }

    public void setProjetos(Set<Projeto> projetos) {
        this.projetos = projetos;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    @Column(name = "empresa_status",nullable = false)
    private int status;
}
