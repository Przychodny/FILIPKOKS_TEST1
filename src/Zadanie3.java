import java.util.*;

public class Zadanie3 {
    public static void main(String[] args) {

        System.out.println("Podaj 10 różnych napisów:");
        String[] napisy = new String[10];
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < napisy.length; i++) {
            System.out.print("Napis " + (i + 1) + ": ");
            napisy[i] = scanner.nextLine();
        }
        Arrays.sort(napisy, Comparator.comparingInt(String::length));
        System.out.print("Najdłuższy napis: ");
        System.out.println(napisy[napisy.length - 1] + ", ilość znaków: " + napisy[napisy.length - 1].length());
        System.out.print("Najkrótszy napis: ");
        System.out.println(napisy[0] + ", ilość znaków: " + napisy[0].length());

        System.out.print("Palindromy: ");
        for (String napis : napisy) {
            String odwroconyNapis = new StringBuilder(napis.toLowerCase()).reverse().toString();
            if (napis.toLowerCase().equals(odwroconyNapis)) {
                System.out.print(napis + ", ");
            }
        }
    }
}
