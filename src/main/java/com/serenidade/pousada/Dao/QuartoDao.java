/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.serenidade.pousada.Dao;

// QuartoDao.java (Bug corrigido: agora exclui Quarto e não CategoriaQuarto)

import com.serenidade.pousada.model.Quarto;

public class QuartoDao extends GenericDao<Quarto> {
    public QuartoDao() { super(Quarto.class); }
}
