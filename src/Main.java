import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        System.out.print("Digite o horário de entrada (HH:mm): ");
        LocalTime entrada = LocalTime.parse(scanner.next(), formatter);
        System.out.print("Digite a carga horária diária (em horas): ");
        int cargaHoraria = scanner.nextInt();
        LocalTime saidaPrevista = entrada.plusHours(cargaHoraria);
        System.out.print("Digite o horário real de saída (HH:mm): ");
        LocalTime saida = LocalTime.parse(scanner.next(), formatter);

        Duration diferenca = Duration.between(saidaPrevista, saida);

        long horasExtras = diferenca.toHours();
        long minutosExtras = diferenca.toMinutesPart();

        System.out.println("Horário de entrada: " +  entrada);
        System.out.println("Horário de saída previsto: " + saidaPrevista);
        System.out.print("Horário real de saída:  " +   saida);

        if (horasExtras == 0 && minutosExtras == 0) {
            System.out.println("Saldo de horas: 0h 0min");
        } else {
            String sinal;

            if (horasExtras > 0 || minutosExtras > 0) {
                sinal = "+";
            } else {
                sinal = "-";
            }

            System.out.println("Saldo de horas: " + sinal + Math.abs(horasExtras) + "h " + Math.abs(minutosExtras) + "min");
        }
    }
}

