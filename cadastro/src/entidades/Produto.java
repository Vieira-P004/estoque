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
    // ADD PRODUTO ESTOQUE
    // REMOVER PRODUTO ESTOQUE
    // CALC VALOR TOTAL ESTOQUE

    public void  exibirDados(){
        System.out.println("Código do produto: "+codigo);
        System.out.println("Nome do produto: "+nome);
        System.out.println("Preço do produto: "+preco);
        System.out.println("Quantidade de estoque: "+quantEstoque);
    }

    public void cadastrarProduto(int codigo, String nome, double preco, int quantEstoque){
        int codigoP = codigo;
        String nomeP = nome;
    }

}
