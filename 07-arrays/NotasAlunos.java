
public class NotasAlunos {

    public static void main(String[] args) {

        double[] notas = {8.0, 7.5, 9.0, 6.5, 10.0};

        for (int i = 0; i < notas.length; i++) {
            System.out.println(notas[i]);
        }

        System.out.println("Primeira nota: " + notas[0]);

        System.out.println("Segunda nota: " + notas[1]);
       
        System.out.println("Terceira nota:" + notas[2]);

        System.out.println("Quinta nota:" + notas[4]);

        System.out.println("Quarta nota:" + notas[3]);

        double soma = 0;

        for (int i = 0; i < notas.length; i++) {
            soma = soma + notas[i];
        }

        double media = soma / notas.length;

        System.out.println("Média: " + media);
    }
}
