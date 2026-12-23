package principal;

import model.Funcionario;
import model.Produto;

public class Main {
    public static void main(String[] args) {
        // instanciar objeto do tipo produto
        Produto notebook = new Produto();
        notebook.nome = "Notebook Lenovo";
        notebook.preco = 35000.00;
        notebook.quantidade = 5;

        // instancia dois objetos do tipo funcionario
        Funcionario f1 = new Funcionario();
        Funcionario f2 = new Funcionario();

        f1.nome = "Junior";
        f1.cargo = "Gerente";
        f1.salario = 5000.00;

        f2.nome = "Debora";
        f2.cargo = "Caixa";
        f2.salario = 1750.00;

        f1.mostrarDados();
        f2.mostrarDados();
        notebook.mostrarDados();

    }
}
