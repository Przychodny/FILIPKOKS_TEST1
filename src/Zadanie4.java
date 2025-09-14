import java.util.*;

public class Zadanie4 {
    public static void main(String[] args) {
        //todo wincyj metod
        Map<Integer, Integer> mapaLiczbIIloscIchDzielnikow = new HashMap<>();

        System.out.print("Pisz liczby po spacji, wciśnij enter, aby przerwać:");
        Scanner scanner = new Scanner(System.in);
        String podaneLiczby = scanner.nextLine();
        String[] liczbyStr = podaneLiczby.split(" ");
        scanner.close();
        int[] liczby = new int[liczbyStr.length];

        for (int i = 0; i < liczbyStr.length; i++) {
            liczby[i] = Integer.parseInt(liczbyStr[i]);
        }
        Arrays.sort(liczby);
        System.out.print("Mediana: ");

        var dlugoscTablicy = liczby.length;
        var polowaTablicy = liczby.length / 2;
        if (dlugoscTablicy % 2 != 0) {
            System.out.println(liczby[polowaTablicy]);
        } else {
            double mediana = (double) ((liczby[polowaTablicy - 1]) + liczby[polowaTablicy]) / 2;
            System.out.println(mediana);
        }

        for (int liczba : liczby) {
            int iloscDzielnikow = 0;
            for (int i = 1; i <= liczba; i++) {
                if (liczba % i == 0) {
                    iloscDzielnikow++;
                }
            }
            mapaLiczbIIloscIchDzielnikow.put(liczba, iloscDzielnikow);
        }

        int maxIloscDzielnikow = Collections.max(mapaLiczbIIloscIchDzielnikow.values());

        for (Map.Entry<Integer, Integer> entry : mapaLiczbIIloscIchDzielnikow.entrySet()) {
            if (entry.getValue() == maxIloscDzielnikow) {
                System.out.println(entry.getKey());
            }
        }

        for (int liczba : liczby) {
            if (isPrime(liczba)) {
                System.out.println(liczba);
            }
        }
    }

    private static boolean isPrime(int liczba) {
        if (liczba <= 1) {
            return false;
        }
        for (int i = 2; i < liczba; i++) {
            if (liczba % i == 0) {
                return false;
            }
        }
        return true;
    }
}