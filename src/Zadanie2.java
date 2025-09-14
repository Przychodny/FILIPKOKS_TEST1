import java.util.HashMap;
import java.util.Map;

public class Zadanie2 {
    public static void main(String[] args) {
        for (int i = 10; i <= 99; i++) {
            int iloscDzielnikow = 0;
            for (int j = 1; j <= i; j++)
                if (i % j == 0) {
                    iloscDzielnikow++;
                }
            System.out.println("Dla: " + i + "ilosc dzielnikow: " + iloscDzielnikow);
        }

    }
}
