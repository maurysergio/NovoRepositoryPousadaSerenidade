
package com.serenidade.pousada.model;

import jakarta.persistence.*;

@Entity
@Table(name = "categoria_quarto")
public class CategoriaQuarto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCategoria;

    @Column(nullable = false, length = 100)
    private String categoria;

    @Column(nullable = false, length = 50)
    private String capacidade;

    @Column(nullable = false)
    private Double valor;

    public Integer getIdCategoria() { return idCategoria; }
    public void setIdCategoria(Integer idCategoria) { this.idCategoria = idCategoria; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getCapacidade() { return capacidade; }
    public void setCapacidade(String capacidade) { this.capacidade = capacidade; }

    public double getValor() { return valor != null ? valor : 0.0; }
    public void setValor(Double valor) { this.valor = valor; }

    @Override
    public String toString() {
        return categoria + " - R$ " + String.format("%.2f", getValor());
    }
}

