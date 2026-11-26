package ObjetosCompostos;
import java.io.FileNotFoundException;
public class
RimadoresObjetosCompostos {
    static void main(String[] args)  throws FileNotFoundException {
        Rimadores r[] = new Rimadores[2];
        r[0] = new Rimadores("Luís", 0, 0);
        r[1] = new Rimadores("Artur", 0, 0);
        RimasBatalha l1 =  new RimasBatalha();
        l1.marcarbatalha(r[0],r[1]);
    }
}
