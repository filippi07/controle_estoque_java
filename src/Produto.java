public class Produto {


    private String nome;
    private String descricao;
    private int quantidade;
    private double preco;

    public Produto(String nome, String descricao, int quantidade, double preco) {
        this.nome = nome;
        this.descricao = descricao;
        this.quantidade = quantidade;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String vendas(int qtd){
        if (qtd <= this.quantidade) {
            this.quantidade -= qtd;
            return "alteracao no estoque realizada";
        }
        return "ERRO venda maior que a quantidade em estoque";
    }

    public double calcularDesconto(double desconto){
        desconto = this.preco * desconto / 100;
        return this.preco - desconto;
    }

    public String toString() {
        return "nome: " + this.nome +
               "\npreco: " + this.preco +
               "\nquantidade: " + this.quantidade +
               "\ndescricao:\n" + this.descricao;
    }
}

