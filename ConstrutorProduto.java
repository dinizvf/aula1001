package Atividades;


public class ConstrutorProduto {
    public static void main(String[] args) {
        try {
        	
            Produto produto1 = new Produto("Caneta", 1.50, 100);

            System.out.println(produto1);

            produto1.setPreco(2.00);
            produto1.setQuantidade(50);

            System.out.println(produto1);

            produto1.setPreco(-1.00); 
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
