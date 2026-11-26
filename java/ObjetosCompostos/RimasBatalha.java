package ObjetosCompostos;
import javax.swing.JOptionPane;
import java.io.*;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class RimasBatalha {
    private Rimadores desafiante;
    private Rimadores desafiado;
    private boolean rimaaprovada;
    ArrayList<String> listapalavras_r1 = new ArrayList<>();
    ArrayList<String> listapalavras_r2 = new ArrayList<>();
    ArrayList<String> listarimas_r1 = new ArrayList<>();
    ArrayList<String> listarimas_r2 = new ArrayList<>();

    public void rimar() throws FileNotFoundException {
        if (rimaaprovada) {
            JOptionPane.showMessageDialog(null, "O DESAFIADO DESSA BATALHA É: " + this.desafiado.getNome());
            this.desafiado.apresentar();
            JOptionPane.showMessageDialog(null, "E QUEM DESAFIOU FOI: " + this.desafiante.getNome());
            this.desafiante.apresentar();
        }
        palavrasrimadas();
    }
    Random randomizador = new Random();
    private void palavrasrimadas() throws FileNotFoundException {
        ArrayList<String> Rima = RimasBatalha.carregar();
        for (int cont = 0; cont < 20; cont++) {
            String sortearpalavra_r1 = Rima.get(randomizador.nextInt(Rima.size()));
            String sortearpalavra_r2 = Rima.get(randomizador.nextInt(Rima.size()));
            listapalavras_r1.add(sortearpalavra_r1);
            listapalavras_r2.add(sortearpalavra_r2);
        }
        System.out.println("Rimas de " + this.desafiante.getNome() + ": " + listapalavras_r1);
        System.out.println("Rimas de " + this.desafiado.getNome() + ": " + listapalavras_r2);

        System.out.println("TURNO DO DESAFIANTE");
        int pontos_desafiante = PegarRima(listapalavras_r1, listarimas_r1); //desafiante
        System.out.println("TURNO DO DESAFIADO");
        int pontos_desafiado = PegarRima(listapalavras_r2, listarimas_r2); //desafiado

                if (pontos_desafiante > pontos_desafiado){
                    System.out.println("VITÓRIA DO DESAFIANTE! " + this.desafiante.getNome() + " GANHOU!!");
                    this.desafiante.setVitoria(this.desafiante.getVitoria()+1);
                    this.desafiado.setDerrota(this.desafiado.getDerrota()+1);
                    System.out.println("Total de vitórias: " + this.desafiante.getVitoria());

                }   else if (pontos_desafiado > pontos_desafiante){
                    System.out.println("VITÓRIA DO DESAFIADO! " + this.desafiado.getNome() + " GANHOU!!");
                    this.desafiado.setVitoria(this.desafiado.getVitoria()+1);
                    this.desafiante.setDerrota(this.desafiante.getDerrota()+1);
                    System.out.println("Total de vitórias: " + this.desafiado.getVitoria());
                } else{
                    System.out.println("DESEMPATE!");                    palavrasrimadas();
                }
    }
    //Pega o final de cada palavra de lista1(listapalavras) e guarda em lista2(listarimas)
    private int PegarRima(ArrayList<String> lista1, ArrayList<String> lista2) {
        for (int k = 0; k < lista1.size(); k++) {
            String rimadaspalavras = lista1.get(k);
            String rimas = rimadaspalavras.substring(rimadaspalavras.length() - 2);
            lista2.add(rimas);
        }
        return contarpontos(lista1,lista2);
    }

    private int contarpontos(ArrayList<String> palavradarima, ArrayList<String> verificandorima){
        //A palavra 0 é comparada com a 1, 2, 3... até a 19; depois a 1 com a 2, 3... e assim por diante. Cada par possível é visto uma vez.
        int pontos = 0;
        for (int k = 0; k < verificandorima.size(); k++){
            for (int l = k+1; l < verificandorima.size(); l++){
                //!a.equals(b) evita que a seja igual a b
                if (!(palavradarima.get(k)).equals(palavradarima.get(l)) && verificandorima.get(k).equals(verificandorima.get(l))){
                    pontos++;
                }
            }
        }
        System.out.println("PONTUAÇÃO DO RIMADOR:" + pontos);
        return pontos;
    }
    //UMA FUNÇÃO, ASSIM COMO DEF E FUNCTION
    /*Número, verdadeiro/falso, um caractere simples: int idade = 18;
    Vários valores juntos, ou algo com comportamento: int[] numeros = new int[5]
    ArrayList cria uma lista de texto vazia. Crie uma lista (ArrayList) de (<>) Strings (String)*/

    private static ArrayList<String> carregar() throws FileNotFoundException{
        ArrayList<String> palavras = new ArrayList<>();
        File arquivo = new File("src/main/java/ObjetosCompostos/pt_BR.dic"); //escolhe o arquivo
        Scanner leitor = new Scanner(arquivo); //vai ler o arquivo

        while (leitor.hasNextLine()){ //enquanto ainda tiver linha pra ver
            String linha = leitor.nextLine().replaceAll("/.*",""); //variavel linha vai pegar a próxima palavra
            //replaceAll troca todos os "regex" por "replacement". ele encontra um padrão e substitui pelo o que você quiser
            palavras.add(linha);
        }
        leitor.close();
        return palavras;
    }

    public void marcarbatalha(Rimadores r1, Rimadores r2) throws FileNotFoundException{
        if (r1 != r2) {
            this.rimaaprovada = true;
            this.desafiante = r1;
            this.desafiado = r2;
            JOptionPane.showMessageDialog(null, "BATALHA DE RIMAS MARCADA!!!");
            rimar();
        }else{
            System.out.println("A batalha de rima não pode ser marcada. Tente novamente!");
        }
    }
    public void placar(Rimadores r1, Rimadores r2){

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

