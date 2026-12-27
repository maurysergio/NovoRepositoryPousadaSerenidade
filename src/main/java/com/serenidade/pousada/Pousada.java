/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.serenidade.pousada;





import com.serenidade.pousada.Dao.CategoriaQuartoDao;
import com.serenidade.pousada.Dao.ClienteDao;
import com.serenidade.pousada.Dao.ContatoDao;
import com.serenidade.pousada.Dao.JpaUtil;
import com.serenidade.pousada.Dao.PagamentoDao;
import com.serenidade.pousada.Dao.QuartoDao;
import com.serenidade.pousada.Dao.ReservaDao;
import com.serenidade.pousada.Dao.UsuarioDao;
import com.serenidade.pousada.Service.CategoriaQuartoService;
import com.serenidade.pousada.Service.ClienteService;
import com.serenidade.pousada.Service.QuartoService;
import com.serenidade.pousada.Service.ReservaService;
import com.serenidade.pousada.Service.UsuarioService;
import com.serenidade.pousada.model.CategoriaQuarto;
import com.serenidade.pousada.model.Cliente;
import com.serenidade.pousada.model.Quarto;
import com.serenidade.pousada.model.Reserva;
import java.text.SimpleDateFormat;
import java.util.List;

public class Pousada {

    public static void main(String[] args) {
        System.out.println("=== INICIANDO TESTES DO SISTEMA REFATORADO (CAMADA SERVICE + DAO) ===");

        // Instanciando DAOs e Services (Injeção de Dependência)
        UsuarioService usuarioService = new UsuarioService(new UsuarioDao());
        ClienteService clienteService = new ClienteService(new ClienteDao(), new ContatoDao());
        CategoriaQuartoService categoriaService = new CategoriaQuartoService(new CategoriaQuartoDao());
        QuartoService quartoService = new QuartoService(new QuartoDao());
        ReservaService reservaService = new ReservaService(new ReservaDao(), new PagamentoDao());

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

            // Teste de Cadastro e Listagem de Categoria
            System.out.println(" Testando Categoria de Quarto...");
            categoriaService.cadastrar("Suíte Master", "2 Pessoas", 350.00);
            List<CategoriaQuarto> categorias = categoriaService.listar();
            CategoriaQuarto catSelecionada = categorias.get(categorias.size() - 1);
            System.out.println("-> Categoria ativa: " + catSelecionada);

            // Teste de Cadastro de Quarto
            System.out.println(" Testando Cadastro de Quarto...");
            quartoService.cadastrar(101, catSelecionada);
            List<Quarto> quartos = quartoService.listar();
            Quarto quartoSelecionado = quartos.get(quartos.size() - 1);
            System.out.println("-> Quarto ativo: " + quartoSelecionado);

            // Teste de Cadastro de Cliente + Contato
            System.out.println(" Testando Cadastro de Cliente...");
            clienteService.cadastrarClienteComContato("João Silva", "123.456.789-00", "joao@email.com", "(38) 99999-0000");
            List<Cliente> clientes = clienteService.listarTodos();
            Cliente clienteSelecionado = clientes.get(clientes.size() - 1);
            System.out.println("-> Cliente cadastrado: " + clienteSelecionado.getNome());

            // Teste de Criação de Reserva e Bloqueio de Conflito de Datas
            System.out.println(" Testando Reserva e Regra de Disponibilidade...");
            reservaService.criarReserva(
                clienteSelecionado,
                quartoSelecionado,
                sdf.parse("20/12/2026"),
                sdf.parse("23/12/2026")
            );
            System.out.println("-> Reserva criada com sucesso!");

            try {
                // Tentativa proposital de reservar o mesmo quarto nas mesmas datas
                reservaService.criarReserva(
                    clienteSelecionado,
                    quartoSelecionado,
                    sdf.parse("21/12/2026"),
                    sdf.parse("22/12/2026")
                );
            } catch (IllegalStateException ex) {
                System.out.println("-> Bloqueio de conflito funcionou: " + ex.getMessage());
            }

            // Teste de Check-in e Check-out com Cálculo de Diárias
            List<Reserva> reservas = reservaService.listarTodas();
            Reserva ultimaReserva = reservas.get(reservas.size() - 1);

            System.out.println(" Testando Check-in e Check-out...");
            reservaService.realizarCheckIn(ultimaReserva.getIdReserva());
            System.out.println(" Check-in realizado para reserva ID: " + ultimaReserva.getIdReserva());

            double valorPago = reservaService.realizarCheckOut(ultimaReserva.getIdReserva(), "PIX");
            System.out.printf("Check-out finalizado! Total calculado (3 diárias): R$ %.2f%n", valorPago);

        } catch (Exception e) {
            System.err.println("Erro durante a execução dos testes: " + e.getMessage());
            e.printStackTrace();
        } finally {
            JpaUtil.fecharFactory();
            System.out.println("=== TESTES FINALIZADOS ===");
        }
    }
}

