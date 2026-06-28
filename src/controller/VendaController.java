package controller;

import java.lang.invoke.ClassSpecializer.Factory;
import java.util.ArrayList;
import java.util.List;

import model.Cliente;
import model.Item;
import model.Venda;
import util.Dado;

public class VendaController {
    private List<Venda> vendas;
    

    public VendaController(List<Venda> vendas) {
        this.vendas = vendas;
        carregarDados();
    }

    public void registrarVenda(Venda venda) throws Exception{
        try {
            vendas.add(venda);

            salvarDados();
        } catch (Exception e) {
            throw new Exception("Erro ao realizar o cadastro");
        }
    }

    public Venda abrirVenda(Cliente cliente){
        return Venda.criarVenda(gerarId(), cliente, new ArrayList<Item>());

    }

    private int gerarId(){
        return vendas.stream()
            .mapToInt(Venda::getId)
            .max()
            .orElse(0) + 1;
    }

    public List<Venda> listar() throws Exception{
        try {

        if(vendas.isEmpty()) throw new Exception("Não existem Vendas cadastrados");
        return vendas;

        } catch (Exception e) {
            throw new Exception("Erro ao listar o cadastro");
        }
    }
    
    private void carregarDados(){
        try {
            vendas = Dados.ler("Venda");
        } catch (Exception e) {
            System.err.println("Dados de venda não podem ser carregados");
        }
    }

    private void salvarDados(){
        try {
            Dados.salvar(vendas, "Venda");
        } catch (Exception e) {
            System.err.println("Dados de Venda não podem ser salvos " + e.getMessage());
        }
    }

    
}
