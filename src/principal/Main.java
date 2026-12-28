package principal;
import java.util.ArrayList;
import model.Desenvolvedor;
import model.Funcionario;
import model.Gerente;
public class Main {
    public static void main(String[] args) {
        
        // cria ArrayList do tipo funcionarios
        ArrayList<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new Desenvolvedor("Junior", 5500, "Java"));

        funcionarios.add(new Desenvolvedor("Ana", 4500, "Python"));

        funcionarios.add(new Gerente("George", 6000, "Analista de TI"));

        funcionarios.add(new Gerente("Luciana", 4500, "RH"));

        //   tipo         | nomeVariavel            | Array que sera percorrido
        //   Funcionario  | funcionarioAtual        | funcionarios 


        // Funcionario é o tipo objeto pra funcionarioEncontrado
        Funcionario funcionarioEncontrado = null;
        // Buscar funcionario pelo nome utilize getNome() e equalsIgnoreCase()
        for (Funcionario funcionarioAtual: funcionarios){
            // procura funcionario
            if(funcionarioAtual.getNome().equalsIgnoreCase("Ana")){
                funcionarioEncontrado = funcionarioAtual;
                break;
                
            }
        }

        if(funcionarioEncontrado != null){
            funcionarios.remove(funcionarioEncontrado);
            System.out.println("Funcionario "+ funcionarioEncontrado.getNome() + " removido com sucesso!");
        }else{
            System.out.println("Funcionario nao encontrado");
        }
               
        System.out.println("Funcionarios cadastrados:"+funcionarios.size());
    }
}
