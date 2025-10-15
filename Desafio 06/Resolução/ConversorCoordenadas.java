/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bugcup2025;
import java.util.Scanner;

public class ConversorCoordenadas {
    

    public static double converterParaDecimal(int graus, int minutos, double segundos, char hemisferio) {
        double decimal = graus + (minutos / 60.0) + (segundos / 3600);
        if (hemisferio == 'S' || hemisferio == 's' || hemisferio == 'N' || hemisferio == 'n' ||hemisferio == 'W' || hemisferio == 'w' || hemisferio == 'E' || hemisferio == 'e') {
            decimal *= -1;
        }
        return decimal;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite latitude em graus, minutos, segundos e hemisfério (N/S):");
        int grausLat = sc.nextInt();
        int minutosLat = sc.nextInt();
        double segundosLat = sc.nextDouble();
        char hemisferioLat = sc.next().charAt(0);
        double latitude = converterParaDecimal(grausLat, minutosLat, segundosLat, hemisferioLat);
        System.out.println("Digite longitude em graus, minutos, segundos e hemisfério (E/W):");
        int grausLon = sc.nextInt();
        int minutosLon = sc.nextInt();
        double segundosLon = sc.nextDouble();
        char hemisferioLon = sc.next().charAt(0);
        double longitude = converterParaDecimal(grausLon, minutosLon, segundosLon, hemisferioLon);
        System.out.printf("Coordenadas em decimal: \nLatitude: %.6f\nLongitude: %.6f\n" , latitude, longitude);

        sc.close();
    }
}

