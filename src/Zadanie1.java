import java.util.HashMap;
import java.util.Map;

public class Zadanie1 {
    public static void main(String[] args) {

        Map<Integer, Integer[]> mapaLiczbIIchCyfr = new HashMap<>();

        for (int i = 100; i <= 999; i++) {
            int cyfraSetki = i / 100;
            int cyfraDziesiatki = (i % 100) / 10;
            int cyfraJednosci = i % 10;
//
//            if (cyfraSetki + cyfry[1] == cyfry[2])
//                mapaLiczbIIchCyfr.put(i, cyfry);
        }
        for (Map.Entry<Integer, Integer[]> entry : mapaLiczbIIchCyfr.entrySet()) {
            System.out.print(entry.getKey() + " ");
        }
    }
}
