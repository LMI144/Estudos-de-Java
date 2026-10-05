package ObjetosCompostos;
import javax.swing.JOptionPane;
public class Rimadores {
    private String nome;
    private int vitoria, derrota;

    public Rimadores(String nome, int vitoria, int derrota) {
        this.nome = nome;
        this.vitoria = vitoria;
        this.derrota = derrota;
    }

    public void apresentar(){
        JOptionPane.showMessageDialog(null,"Rimador: " + this.getNome());
        JOptionPane.showMessageDialog(null,"Vitórias: " + this.getVitoria());
        JOptionPane.showMessageDialog(null,"Derrotas: " + this.getDerrota());

    }
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getVitoria() {
        return vitoria;
    }

    public void setVitoria(int vitoria) {
        this.vitoria = vitoria;
    }

    public int getDerrota() {
        return derrota;
    }

    public void setDerrota(int derrota) {
        this.derrota = derrota;
    }
}
