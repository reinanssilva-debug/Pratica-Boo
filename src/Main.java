public class Main {
    public static void main(String[] args) {
        camiseta camisetaSimples = new CamisetaSimples("M", "Branca", 50.0);
        camiseta camisetaEstampada = new CamisetaEstampada("G", "Preta", 70.0);

        System.out.println("Camiseta Simples:");
        System.out.println("Tamanho: " + camisetaSimples.getTamanho());
        System.out.println("Cor: " + camisetaSimples.getCor());
        System.out.println("Preço: R$" + camisetaSimples.getPreco());
        System.out.println("Preço com desconto: R$" + camisetaSimples.calcularDesconto());

        System.out.println("\nCamiseta Estampada:");
        System.out.println("Tamanho: " + camisetaEstampada.getTamanho());
        System.out.println("Cor: " + camisetaEstampada.getCor());
        System.out.println("Preço: R$" + camisetaEstampada.getPreco());
        System.out.println("Preço com desconto: R$" + camisetaEstampada.calcularDesconto());
    }
}