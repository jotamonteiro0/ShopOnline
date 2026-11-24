package model;

public class ItemCarrinho {
    private Produto produto;
    private int quantidade;

    //Construtor da classe
    public ItemCarrinho(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    //Retorna o preço do item multiplicado pela sua quantidade
    public double getSubtotal() {
        return produto.getPreco() * quantidade;
    }

    //Mostra uma mensagem personalizável
    @Override
    public String toString() {
        return String.format("%s x %d = R$ %.2f", produto.getNome(), quantidade, getSubtotal());
    }
}
