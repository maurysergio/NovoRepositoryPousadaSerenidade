/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.serenidade.pousada.model;



import jakarta.persistence.*;

@Entity
@Table(name = "quarto")
public class Quarto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_quarto")
    private Integer idQuarto;

    @Column(nullable = false)
    private Integer numero;

    @ManyToOne
    @JoinColumn(name = "id_categoria")
    private CategoriaQuarto categoria;

    public Integer getIdQuarto() { return idQuarto; }
    public void setIdQuarto(Integer idQuarto) { this.idQuarto = idQuarto; }

    public Integer getNumero() { return numero; }
    public void setNumero(Integer numero) { this.numero = numero; }

    public CategoriaQuarto getCategoria() { return categoria; }
    public void setCategoria(CategoriaQuarto categoria) { this.categoria = categoria; }

    @Override
    public String toString() {
        String nomeCat = (categoria != null) ? categoria.getCategoria() : "Sem Categoria";
        return "Quarto " + numero + " (" + nomeCat + ")";
    }
}

