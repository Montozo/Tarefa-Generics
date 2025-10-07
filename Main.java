
import java.util.ArrayList;

public class Main{
    public static void main(String[] args){

        ArrayList<Produto> lista = new ArrayList<>();

        lista.add(new Produto("HotHod" , 20));
        lista.add(new Produto("Pc" , 38));
        lista.add(new Produto("Tevelisao" , 10));

        ListaUtil.OrdenarExibir(lista);
    }
}