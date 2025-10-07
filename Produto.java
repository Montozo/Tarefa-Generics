public class Produto implements Comparable<Produto>{
    private String nome;
    private double preco;

    public Produto(String nome , double preco) {
        this.nome = nome;
        this.preco = preco;
    }
    @Override
    public int compareTo(Produto o) {
       return Double.compare(this.preco, o.preco);
    }

    @Override
    public String toString(){
        return this.nome + " Valor: " + this.preco;
    }

}
