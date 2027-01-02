package principal;

import service.FuncionarioService;
import exception.FuncionarioDuplicadoException;
import model.Desenvolvedor;
import model.Gerente;

public class Main {
    public static void main(String[] args) {
        
        // 1. Criar objeto FuncionarioService
        FuncionarioService f1 = new FuncionarioService();
        
        // 2. Adicionar  desenvolvedores
       try {             
            f1.adicionarFuncionario(new Desenvolvedor("Carlos", 5000, "Java"));
        

            f1.adicionarFuncionario(new Gerente("Carlos", 6000, "Financeiro"));   

        } catch (FuncionarioDuplicadoException e) {
           System.out.println("Erro "+e.getMessage());
        }

        System.out.println("Total: " +f1.quantidadeFuncionarios());
       
    }
}
