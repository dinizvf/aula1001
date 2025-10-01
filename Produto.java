package Atividades;

public class Produto {
    private String nome;
    private double preco; 
    private int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        setPreco(preco); 
        setQuantidade(quantidade);
    }

    private double validarPreco(double preco) {
        if (preco < 0) {
            throw new IllegalArgumentException("O preço não pode ser negativo.");
        }
        return preco;
    }

    private int validarQuantidade(int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException("A quantidade não pode ser negativa.");
        }
        return quantidade;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setPreco(double preco) {
        this.preco = validarPreco(preco);
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = validarQuantidade(quantidade);
    }

    @Override
    public String toString() {
        return String.format("Produto: %s, Preço: R$%.2f, Quantidade: %d", nome, preco, quantidade);
    }
}
