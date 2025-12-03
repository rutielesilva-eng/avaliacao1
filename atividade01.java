import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double n1, n2, n3, n4, n5, n6, n7, n8;

        // Entrada das notas
        System.out.println("Digite as 8 notas anuais:");

        System.out.print("Nota 1: ");
        n1 = sc.nextDouble();

        System.out.print("Nota 2: ");
        n2 = sc.nextDouble();

        System.out.print("Nota 3: ");
        n3 = sc.nextDouble();

        System.out.print("Nota 4: ");
        n4 = sc.nextDouble();

        System.out.print("Nota 5: ");
        n5 = sc.nextDouble();

        System.out.print("Nota 6: ");
        n6 = sc.nextDouble();

        System.out.print("Nota 7: ");
        n7 = sc.nextDouble();

        System.out.print("Nota 8: ");
        n8 = sc.nextDouble();

        // Cálculos
        double b1 = (n1 + n2) / 2;
        double b2 = (n3 + n4) / 2;
        double b3 = (n5 + n6) / 2;
        double b4 = (n7 + n8) / 2;

        double semestre1 = (b1 + b2) / 2;
        double semestre2 = (b3 + b4) / 2;

        double mediaFinal = (semestre1 + semestre2) / 2;

        // Saída
        System.out.println("\n--- RESULTADOS ---");
        System.out.println("1º Bimestre: " + b1);
        System.out.println("2º Bimestre: " + b2);
        System.out.println("1º Semestre: " + semestre1);
        System.out.println("----------------------------");
        System.out.println("3º Bimestre: " + b3);
        System.out.println("4º Bimestre: " + b4);
        System.out.println("2º Semestre: " + semestre2);
        System.out.println("----------------------------");
        System.out.println("Média Final: " + mediaFinal);

        sc.close();
    }
}
