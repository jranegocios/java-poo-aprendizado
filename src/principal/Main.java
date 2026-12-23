package principal;

import model.Produto;

public class Main {
    public static void main(String[] args) {
        // instanciar objeto do tipo produto
        Produto notebook = new Produto();

        notebook.nome = "Notebook Lenovo";
        notebook.preco = 35000.00;
        notebook.quantidade = 5;

        notebook.mostrarDados();
    }
}
