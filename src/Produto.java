public class Produto {
    String nome;
    double preco;
    int quantidade;


    public Produto(String n, double p, int i){
        this.nome = n;
        this.preco = p;
        this.quantidade = i;
    }

    public void exibirInfo(){
        System.out.println("Nome produto" + this.nome);
        System.out.println("Preço produto" + this.preco);
        System.out.println("Quantidade no estoque: " + this.quantidade);
    }

    public void adicionarQuantidade(int quantidadeInserida){
        this.quantidade += quantidadeInserida;
    }

    public void removerQuantidade(int quantidadeRemovida){
        if (quantidadeRemovida <= this.quantidade){
            System.out.println("ADICIONANDO QUANTIDADE...");
            this.quantidade -= quantidadeRemovida;
        }
        else return;
    }

    public double calcularValorTotal(){
        double valorTotal = this.quantidade * this.preco;
        return valorTotal;
    }
}
