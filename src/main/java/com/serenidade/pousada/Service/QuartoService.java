/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.serenidade.pousada.Service;

// QuartoService.java


import com.serenidade.pousada.Dao.QuartoDao;
import com.serenidade.pousada.model.CategoriaQuarto;
import com.serenidade.pousada.model.Quarto;
import java.util.List;

public class QuartoService {

    private final QuartoDao quartoDao;

    public QuartoService(QuartoDao quartoDao) {
        this.quartoDao = quartoDao;
    }

    public void cadastrar(int numero, CategoriaQuarto categoria) {
        if (numero <= 0) {
            throw new IllegalArgumentException("Informe um número de quarto válido.");
        }
        if (categoria == null) {
            throw new IllegalArgumentException("Selecione uma categoria para o quarto.");
        }

        Quarto quarto = new Quarto();
        quarto.setNumero(numero);
        quarto.setCategoria(categoria);

        if (!quartoDao.salvar(quarto)) {
            throw new RuntimeException("Erro ao salvar quarto.");
        }
    }

    public List<Quarto> listar() {
        return quartoDao.listar();
    }

    public boolean excluir(int idQuarto) {
        return quartoDao.excluir(idQuarto);
    }
}

