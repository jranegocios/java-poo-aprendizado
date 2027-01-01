package principal;

import service.FuncionarioService;
import model.Desenvolvedor;
import model.Gerente;

public class Main {
    public static void main(String[] args) {
        
        // 1. Criar objeto FuncionarioService
        FuncionarioService f1 = new FuncionarioService();
        // 2. Adicionar  desenvolvedores
       try {             
            f1.adicionarFuncionario(new Desenvolvedor("Carlos", 5000, null));
        } catch (IllegalArgumentException e) {
           System.out.println("Erro "+e.getMessage());
        }

        try { 
            f1.adicionarFuncionario(new Gerente("Ana", 6000, null));       
        } catch (IllegalArgumentException e) {
           System.out.println("Erro "+e.getMessage());
        }

        try { 
            f1.adicionarFuncionario(new Desenvolvedor("Pedro", -500, "Java"));
        } catch (IllegalArgumentException e) {
           System.out.println("Erro "+e.getMessage());
        }
       
    }
}
