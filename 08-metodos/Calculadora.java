
public class Calculadora {

    public static void main(String[] args) {

        System.out.println("Soma: " + somar (20, 5));
        System.out.println("Subtração:" + subtrair (20, 5));
        System.out.println("Multiplicação:" + multiplicar (20,5));
        System.out.println("Divisão:" + dividir (20,5));

    }

    public static int somar(int numero1, int numero2) {
    int resultado = numero1 + numero2;
    return resultado;
}
    public static int subtrair(int numero1, int numero2){
        int resultado = numero1-numero2;
        return resultado;
    }
    public static int multiplicar(int numero1, int numero2){
        int resultado = numero1*numero2;
        return resultado;
    }
    public static int dividir(int numero1, int numero2){
        int resultado = numero1/numero2;
        return resultado;
    }
}

