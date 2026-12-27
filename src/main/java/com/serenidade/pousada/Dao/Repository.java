/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.serenidade.pousada.Dao;


import java.util.List;

public interface Repository<T> {
    boolean salvar(T entidade);
    T buscarPorId(int id);
    List<T> listar();
    boolean excluir(int id);
}

