package entidades;

public class Produto {
    public int codigo;
    public String nome;
    public double preco;
    public int quantEstoque;

    // ====== CONSTRUTOR ======
    public Produto(int codigo,String nome,double preco,int quantEstoque){
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
        this.quantEstoque = quantEstoque;
    }

    // ========= MÉTODOS ========
    // EXIBIR INFORMAÇÕES
    // EDITAR PRODUTO
    // REMOVER PRODUTO ESTOQUE
    // CALC VALOR TOTAL ESTOQUE

    public void  exibirDados(){
        System.out.println("Código do produto: "+codigo);
        System.out.println("Nome do produto: "+nome);
        System.out.println("Preço do produto: "+preco);
        System.out.println("Quantidade de estoque: "+quantEstoque);
    }

    public void editarProduto(int novoCodigo, String novoNome, double novoPreco, int novoQuantEstoque){
        codigo = novoCodigo;
        nome = novoNome;
        preco = novoPreco;
        quantEstoque = novoQuantEstoque;
    }

    public void removerProduto(){

    }

    public double valorTotalEstoque(double totalEstoque){
        // preco * quantEstoque
        return totalEstoque = preco * quantEstoque;
    }

}
