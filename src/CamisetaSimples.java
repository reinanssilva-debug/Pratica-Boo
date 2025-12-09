public class CamisetaSimples extends camiseta {
    private static final double DESCONTO = 0.1;

    public CamisetaSimples(String tamanho, String cor, double preco) {

     super(tamanho,cor,preco);
}
@Override
public double calcularDesconto(){
    return getPreco() * (1 - DESCONTO);
    }
}