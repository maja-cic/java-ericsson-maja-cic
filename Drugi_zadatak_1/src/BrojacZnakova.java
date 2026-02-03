import java.util.Scanner;

public class BrojacZnakova {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Učitavanje cijelog retka
        String s = sc.nextLine();
        sc.close();

        int slova = 0;
        int znamenke = 0;
        int ostalo = 0;
        int i;
        char ch;

        for (i = 0; i < s.length(); i++) {
            ch = s.charAt(i);

            if (Character.isLetter(ch)) {
                slova++;
            } else if (Character.isDigit(ch)) {
                znamenke++;
            } else {
                ostalo++;
            }
        }

        System.out.println("Slova: " + slova);
        System.out.println("Znamenke: " + znamenke);
        System.out.println("Ostali znakovi: " + ostalo);
    }
}