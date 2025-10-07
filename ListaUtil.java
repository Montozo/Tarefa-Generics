
import java.util.Collections;
import java.util.List;

public class ListaUtil {
    
    public static void OrdenarExibir(List<?> lista){
        Collections.sort((List)lista);

        for (Object listas : lista) {
            System.out.println(listas);
        }
    }
}
