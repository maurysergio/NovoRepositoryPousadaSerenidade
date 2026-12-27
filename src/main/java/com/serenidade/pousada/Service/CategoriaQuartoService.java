/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.serenidade.pousada.Service;

// CategoriaQuartoService.java


import com.serenidade.pousada.Dao.CategoriaQuartoDao;
import com.serenidade.pousada.model.CategoriaQuarto;
import java.util.List;

public class CategoriaQuartoService {

    private final CategoriaQuartoDao categoriaDao;

    public CategoriaQuartoService(CategoriaQuartoDao categoriaDao) {
        this.categoriaDao = categoriaDao;
    }

    public void cadastrar(String nomeCategoria, String capacidade, double valor) {
        if (nomeCategoria == null || nomeCategoria.trim().isEmpty() || capacidade == null || capacidade.trim().isEmpty()) {
            throw new IllegalArgumentException("Categoria e capacidade são obrigatórias.");
        }
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor da diária deve ser maior que zero.");
        }

        CategoriaQuarto cat = new CategoriaQuarto();
        cat.setCategoria(nomeCategoria.trim());
        cat.setCapacidade(capacidade.trim());
        cat.setValor(valor);

        if (!categoriaDao.salvar(cat)) {
            throw new RuntimeException("Erro ao salvar categoria de quarto.");
        }
    }

    public List<CategoriaQuarto> listar() {
        return categoriaDao.listar();
    }

    public boolean excluir(int idCategoria) {
        return categoriaDao.excluir(idCategoria);
    }
}

