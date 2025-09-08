import java.util.Scanner;

public class MediaEscolar {

    public double nota1;
    public double nota2;
    public double nota3;
    public double pesoNota1;
    public double pesoNota2;
    public double pesoNota3;
    public double mediaFinal;
    public String nomeAluno;

    public void obterDadosDoAluno(){
        Scanner leitor = new Scanner(System.in);
        System.out.println("Dados do aluno");
        System.out.println("------------------------");
        System.out.print("Qual o seu nome? ");
        nomeAluno = leitor.nextLine();

        System.out.print("Qual o valor da nota 1? ");
        nota1 = leitor.nextDouble();
        System.out.print("Qual o peso da nota 1? ");
        pesoNota1 = leitor.nextDouble();

        System.out.print("Qual o valor da nota 2? ");
        nota2 = leitor.nextDouble();
        System.out.print("Qual o peso da nota 2? ");
        pesoNota2 = leitor.nextDouble();

        System.out.print("Qual o valor da nota 3? ");
        nota3 = leitor.nextDouble();
        System.out.print("Qual o peso da nota 3? ");
        pesoNota3 = leitor.nextDouble();

        calcularMediaPonderadaDoAluno();

    }

    public void calcularMediaPonderadaDoAluno(){
        System.out.println("Calculando a média do aluno...");

        double somaNotasVersusPeso =
                (nota1 * pesoNota1) + (nota2 * pesoNota2) + (nota3 * pesoNota3);

        double somaPesoDasNotas = pesoNota1 + pesoNota2 + pesoNota3;

        mediaFinal = somaNotasVersusPeso / somaPesoDasNotas;

        exibirMediaFinalDoAluno();
    }

    public void exibirMediaFinalDoAluno(){
        System.out.println();
        System.out.println("MEDIA FINAL DO ALUNO");
        System.out.println("A média ponderada do(a) aluno(a) " + nomeAluno + " é: " + mediaFinal);
        System.out.println("--------------------------");
    }

}
