package com.casadopaodequeijo.controlevendas;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nome;
    private double preco;
    private int quantidadeVendida;
    private int quantidade;

    public Produto() {
    }

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeVendida = 0;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public int getQuantidadeVendida() { return quantidadeVendida; }
    public void setQuantidadeVendida(int quantidadeVendida) { this.quantidadeVendida = quantidadeVendida; }
    
   // 1. Abre e fecha o registrarVendas direitinho
    public void registrarVendas(int quantidade) {
        this.quantidadeVendida += quantidade;
    } // <-- ESSA CHAVE FECHA O MÉTODO REGISTRARVENDAS!

    // 2. Agora sim, o getQuantidade livre e independente
    public int getQuantidade() {
        return this.quantidade;
    }

    // 3. E o setQuantidade logo abaixo
    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
}