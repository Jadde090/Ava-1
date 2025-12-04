import java.sql.SQLOutput;
import java.util.Scanner;

public class media {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        Double[] notas=new Double[8];

        //Receber as notas
        System.out.println("Digitar as notas do aluno: " );
        for (int i=0;i<notas.length;i++){
            System.out.println("nota"+(i+1)+": ");
            notas[i]= scanner.nextDouble();
        }

        //Calcular a mádia Bimestral
        double bimestral1 = (notas[0]+ notas[1])/2;
        double bimestral2 = (notas[2]+ notas[3])/2;
        double bimestral3 = (notas[4]+ notas[5])/2;
        double bimestral4 = (notas[6]+ notas[7])/2;
        //Média Semestral
        double semestre1= (bimestral1+bimestral2)/2;
        double semestre2= (bimestral3+bimestral4)/2;
        //Média final
        double mediaFinal = (semestre1+semestre2)/2;
        //Exibir os resultados
        System.out.printf("3Bimestre :%1f%n", bimestral3);
        System.out.printf("4Bimestre :%1f%n", bimestral4);
        System.out.printf("2Semestre :%1f%n", semestre2);
        System.out.println("-------------------");

        System.out.printf("Média final:%.1f%n", mediaFinal);
        scanner.close();
    }
}