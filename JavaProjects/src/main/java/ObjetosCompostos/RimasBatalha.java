package ObjetosCompostos;
import javax.swing.JOptionPane;
import java.io.IOException;
import java.util.List;
import java.util.Random;
//fazer uma randomizador com 20 palavras para usar na batalha de rimas (palavras aleatorias mesmo). Quem tiver com mais palavras que rimam ganha
public class RimasBatalha {
    private Rimadores desafiante;
    private Rimadores desafiado;
    private boolean rimaaprovada;


    String listapalavras;

    public void rimar() {
        if (rimaaprovada){
            System.out.println("O DESAFIADO DESSA BATALHA É: " + this.desafiado.getNome());
            this.desafiado.apresentar();
            System.out.println("E QUEM DESAFIOU FOI: " + this.desafiante.getNome());
            this.desafiante.apresentar();


            }
        }


    public void marcarbatalha(Rimadores r1, Rimadores r2){
        if (r1 != r2){
            this.rimaaprovada = true;
            this.desafiante =  r1;
            this.desafiado = r2;
            JOptionPane.showMessageDialog(null,"BATALHA DE RIMAS MARCADA!!!");
        }
    }
    public Rimadores getDesafiante() {
        return desafiante;
    }

    public void setDesafiante(Rimadores desafiante) {
        this.desafiante = desafiante;
    }

    public Rimadores getDesafiado() {
        return desafiado;
    }

    public void setDesafiado(Rimadores desafiado) {
        this.desafiado = desafiado;
    }

    public boolean isRimaaprovada() {
        return rimaaprovada;
    }

    public void setRimaaprovada(boolean rimaaprovada) {
        this.rimaaprovada = rimaaprovada;
    }


}
