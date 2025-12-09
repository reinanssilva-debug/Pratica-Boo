public abstract class camiseta {
    private String tamanho;
    private String cor;
    private double preco;

    public camiseta(String tamanho, String cor, double preco) {
        this.tamanho = tamanho;
        this.cor = cor;
        this.preco = preco;
    }

    public String getTamanho() {
        return tamanho;
    }

    public String getCor() {
        return cor;
    }
    public double getPreco() {
        return preco;
    }
    public abstract double calcularDesconto();
}