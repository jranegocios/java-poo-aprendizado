package principal;

import service.FuncionarioService;
import model.Desenvolvedor;
import model.Funcionario;
import model.Gerente;

public class Main {
    public static void main(String[] args) {
        
        // 1. Criar objeto FuncionarioService
        FuncionarioService f1 = new FuncionarioService();

        // 2. Adicionar dois desenvolvedores
       try { 
            f1.adicionarFuncionario(new Desenvolvedor("Calos", 6000, "Java"));
            f1.adicionarFuncionario(new Desenvolvedor("Ana", 3000, "PHP"));
       
        } catch (IllegalArgumentException e) {
           System.out.println("Erro "+e.getMessage());
        }

        // 3. Adicionar dois gerentes
        f1.adicionarFuncionario(new Gerente("Flavio", 45000, "Frente de loja"));
        f1.adicionarFuncionario(new Gerente("Bernardo", 6450, "Pessoal"));

        // 4. Listar funcionarios
        System.out.println("========Lista de Funcionarios========");
        f1.listarFuncionarios();

        // 5. Buscar funcionarios chamado Ana
        System.out.println("========Buscando Funcionario========");
        Funcionario encontrado = f1.buscarFuncionario("ana");
        if(encontrado != null ){
            System.out.println("Funcionario encontrado : " + encontrado.getNome());
        }else{
            System.out.println("Funcionario não encontrado");
        }
        
        
        // 6. Remover funcionario chamado Ana
        System.out.println("========Remover contato========");
        System.out.println("Funcionario encontrado: "+ f1.buscarFuncionario("Ana").getNome() +" removido com sucesso!");
        f1.removerFuncionario("Ana");

        // 7. Mostrar quantidade de funcionarios
        System.out.println("========Qunatidade de funcionarios========");
        System.out.println("Quantidade Funcionarios: "+ f1.quantidadeFuncionarios());
        System.out.println("======================================");
    }
}
