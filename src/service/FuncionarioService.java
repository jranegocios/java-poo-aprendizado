package service;

import java.util.ArrayList;

import exception.FuncionarioDuplicadoException;
import model.Funcionario;

public class FuncionarioService {
    
    private ArrayList<Funcionario> funcionarios = new ArrayList<>();

    // Adicionar funcionario
    public void adicionarFuncionario(Funcionario funcionario){
        // validar nome vazio
        if(funcionario == null){
            throw new FuncionarioDuplicadoException("O nome do funcionario nao pode ser nulo!");
        }

        // percorrer lista
        for(Funcionario funcionarioAtual : funcionarios){
            //  verificar nome duplicados
            if(funcionarioAtual.getNome().equalsIgnoreCase(funcionario.getNome())){
                throw new FuncionarioDuplicadoException("Funcionario ja cadastrado!");
            }
        }

        // adicionar somente se passar pelas validacoes
        funcionarios.add(funcionario);
    }

    // Listar funcionarios
    public void listarFuncionarios(){
       
        // verificar se lista esta vazia
        if(funcionarios.isEmpty()){
            System.out.println("Nenhum funcionario cadastrado !");
        }else{
            // percorre a lista
            for(Funcionario funcionarioAtual : funcionarios){
                funcionarioAtual.mostrarDados();
            }
        }
    }

    // Buscar funcionarios
    public Funcionario buscarFuncionario(String nome){
        // percorrer lista
        for(Funcionario funcionarioAtual: funcionarios){
            // verifica se o nome esta na lista
            if(funcionarioAtual.getNome().equalsIgnoreCase(nome)){
                return funcionarioAtual;
            }
        }
        return null;
    }

    // Remover funcionario
    public boolean removerFuncionario(String nome){
        Funcionario funcionarioEncontrado = buscarFuncionario(nome);
        
        // verificar se o funcionario existe
        if(funcionarioEncontrado != null){
            funcionarios.remove(funcionarioEncontrado);
            return true;
        }
        return false;
    }

    // Quantidade de funcionarios
    public int quantidadeFuncionarios(){
        return funcionarios.size();
    }
}
