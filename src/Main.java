import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcao;
        int hora;
        int dia;

        do {
            System.out.println("""
                    *--------------------------*
                        Conversor de tempo
                    *--------------------------*   \s
                    1 - Hora em minutos(h -> m)
                    2 - Hora em segundos(h -> s)
                    3 - Hora em dias(h -> d)
                    4 - Dia em hora(d -> h)
                    5 - Sair
                    *--------------------------* \s
                    """);
            opcao = entrada.nextInt();
            switch (opcao) {
                case 1:
                    System.out.println("Digite a hora: ");
                    hora = entrada.nextInt();
                    horaEmMinutos(hora);
                    break;
                case 2:
                    System.out.println("Digite a hora: ");
                    hora = entrada.nextInt();
                    horaEmSegundos(hora);
                    break;
                case 3:
                    System.out.println("Digite a hora:");
                    hora = entrada.nextInt();
                    horaEmDia(hora);
                    break;
                case 4:
                    System.out.println("Digite os dias:");
                    dia = entrada.nextInt();
                    diaEmHora(dia);
                    break;
                case 5:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção incorreta!!");
                    break;

            }
        } while (opcao != 5);
        entrada.close();
    }

    //Métodos que realizam as conversões
    public static void horaEmMinutos(int hora) {
        int minutos = hora * 60;
        System.out.println("*--------------------------*");
        pluralizarPalavras(hora, "Hora", "Horas");
        System.out.println("Minutos: " + minutos);
    }

    public static void horaEmSegundos(int hora) {
        int segundos = hora * 3600;
        System.out.println("*--------------------------*");
        pluralizarPalavras(hora, "Hora", "Horas");
        System.out.println("Segundos: " + segundos + " segundos");
    }

    public static void horaEmDia(int hora) {
        int dia = hora / 24;
        System.out.println("*--------------------------*");
        pluralizarPalavras(hora, "Hora", "Horas");
        pluralizarPalavras(dia, "Dia", "Dias");
    }

    public static void diaEmHora(int dia) {
        int hora = dia * 24;
        System.out.println("*--------------------------*");
        pluralizarPalavras(dia, "Dia", "Dias");
        pluralizarPalavras(hora, "Hora", "Horas");

    }


    // Exibe a palavra "hora" no singular ou plural de acordo com o valor informado
    public static void pluralizarPalavras(int valor, String singular, String plural) {
        if (valor == 1) {
            System.out.println(singular + ": " + valor);
        } else {
            System.out.println(plural + ": " + valor);
        }
    }


}