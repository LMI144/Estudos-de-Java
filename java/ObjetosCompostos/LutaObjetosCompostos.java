package ObjetosCompostos;
public class LutaObjetosCompostos {
    public static void main(String[] args) {
        //peso entre 52.2 e 120.2
        //nome, vitoria,derrota,peso
        Lutadores l[] = new Lutadores[2];
        l[0] = new Lutadores("Luis", 99, 0, 90f);
        l[1] = new Lutadores("Artur", 0, 99, 90f);
        Luta luta1 = new Luta();

        luta1.marcarluta(l[0],l[1]);
        luta1.lutar();
    }
}
