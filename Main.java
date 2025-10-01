package Atividade3;

public class Main {
    public static void main(String[] args) {
        Automovel carro = new Automovel("Toyota", "Corolla", 2020, "Prata", 4, "1.8L");
        Moto moto = new Moto("Honda", "CB500", 2019, "Vermelha", 500);

        System.out.println(carro);
        System.out.println(moto);
    }
}