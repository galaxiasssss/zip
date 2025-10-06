package com.suzuki.model;

import jakarta.persistence.*;

import java.util.List;

@Entity(name = "Ordem")
@Table(name = "tbl_order")

public class ordem {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id;

    private String nome;

    private String endereco;

    @OneToMany
    List<Pedido> pedididoList;

    public ordem(){

    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Pedido> getPedididoList() {
        return pedididoList;
    }

    public void setPedididoList(List<Pedido> pedididoList) {
        this.pedididoList = pedididoList;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
}
