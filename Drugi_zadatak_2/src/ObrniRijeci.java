import java.util.*;

public class ObrniRijeci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        sc.close();
		int i,j;

        // Trim makne vodeće i završne razmake, split po bilo kojem bijelom znaku
        String[] rijeci = s.trim().split("\\s+");

        // Ako je unos bio prazan ili samo razmaci
        if (rijeci.length == 1 && rijeci[0].isEmpty()) {
            System.out.println("");
            return;
        }

		// Ispiši u obrnutom redoslijedu
		for (i= rijeci.length-1; i>=0; i--) {
			System.out.print(rijeci[i]+" ");
		}
		
    }
}
