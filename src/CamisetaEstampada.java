public class CamisetaEstampada extends camiseta{
private static final double DESCONTO = 0.05;

public CamisetaEstampada(String tamanho,String cor, double preco){
    super (tamanho,cor,preco);
}
@Override
public double calcularDesconto() {
    return getPreco() * (1 - CamisetaEstampada.DESCONTO);
  }
}

