import java.util.Scanner;

public class Atendimento {
    private String codigo;
    private String dia;
    private String tipo;

    public Atendimento(String codigo, String dia, String tipo) {
        this.codigo = codigo;
        this.dia = dia;
        this.tipo = tipo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDia() {
        return dia;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Atendimento{" +
                "codigo='" + codigo + '\'' +
                ", dia='" + dia + '\'' +
                ", tipo='" + tipo + '\'' +
                '}';
    }
    public static void main(String [] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("Quantos atendimentos você quer cadastrar?");
        int quantA = Integer.parseInt(leitor.nextLine());
        Atendimento [] atendimentos = new Atendimento [quantA];

        for (int k=0; k< quantA; k++) {
            System.out.println("Qual o código do atendimento?");
            String codigo = leitor.nextLine();
            System.out.println("Qual o dia do atendimento?");
            String dia = leitor.nextLine();
            System.out.println("Qual a categoria do atendimento? CLÍNICA, ORTOPÉDICO ou CARDIOLÓGICO");
            String tipo = leitor.nextLine().toUpperCase();
            atendimentos[k]  = new Atendimento(codigo, dia, tipo);
        }
        imprimeAtendimentos(atendimentos);
        CQAC(atendimentos);
        EAND(leitor, atendimentos);
    }
    private static void CQAC(Atendimento[] atendimentos){
        int contadorcardio = 0;
        for (int l = 0; l < atendimentos.length; l++){
            if (atendimentos[l].getTipo().equals("CARDIOLOGICO") || (atendimentos[l].getTipo().equals("CARDIOLÓGICO"))){
                contadorcardio++;
                System.out.println("Categoria Cardiológica: " + contadorcardio);
            }
        }

    }
    private static void EAND(Scanner leitor, Atendimento[] atendimentos){
        System.out.println("Qual data você quer verificar se existe?");
        String qualData = leitor.nextLine();
        for (int j = 0; j < atendimentos.length; j++){
            if (atendimentos[j].getDia().equals(qualData)){
                System.out.println("Essa data existe");
                return;
            }
        }
        System.out.println("Essa data não existe");

    }
    private static void imprimeAtendimentos(Atendimento[] atendimentos) {
        System.out.println("Atendimentos feitos:");
        int i=0;
        while (i< atendimentos.length) {
            System.out.println("Ficha:"+atendimentos[i].getCodigo()+", Data:"+atendimentos[i].getDia() +", Categoria:"+atendimentos[i].getTipo());
            i+=1;
        }
    }
}

