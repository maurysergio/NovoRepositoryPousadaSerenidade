/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.serenidade.pousada.Service;



import com.serenidade.pousada.Dao.ClienteDao;
import com.serenidade.pousada.Dao.ContatoDao;
import com.serenidade.pousada.model.Cliente;
import com.serenidade.pousada.model.Contato;
import java.util.List;

public class ClienteService {

    private final ClienteDao clienteDao;
    private final ContatoDao contatoDao;

    public ClienteService(ClienteDao clienteDao, ContatoDao contatoDao) {
        this.clienteDao = clienteDao;
        this.contatoDao = contatoDao;
    }

    public void cadastrarClienteComContato(String nome, String cpf, String email, String telefone) {
        if (isVazio(nome) || isVazio(cpf) || isVazio(email) || isVazio(telefone)) {
            throw new IllegalArgumentException("Todos os campos do cliente e contato são obrigatórios.");
        }

        Cliente cliente = new Cliente();
        cliente.setNome(nome.trim());
        cliente.setCpf(cpf.trim());

        Contato contato = new Contato();
        contato.setEmail(email.trim());
        contato.setTelefone(telefone.trim());
        contato.setCliente(cliente);
        cliente.setContato(contato);

        if (!clienteDao.salvar(cliente)) {
            throw new RuntimeException("Erro ao cadastrar cliente e contato.");
        }
    }

    public List<Cliente> listarTodos() {
        return clienteDao.listar();
    }

    private boolean isVazio(String s) {
        return s == null || s.trim().isEmpty();
    }
}

