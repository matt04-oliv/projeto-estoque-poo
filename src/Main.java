public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto("Arroz", 20.30, 50);
        Produto p2 = new Produto("Feijão", 25.21, 30);

        p1.exibirInfo();
        p2.exibirInfo();

        p2.adicionarQuantidade(20);
        p2.removerQuantidade(10);

        p1.adicionarQuantidade(14);
        p1.removerQuantidade(30);

        p1.calcularValorTotal();
        p2.calcularValorTotal();

    }
}