import java.util.*;

public class Ucilica {

    private static Scanner scanner = new Scanner(System.in);
    private static List<GeometrijskiLik> likovi = new ArrayList<>();

    public static void main() {
        int izbor;

        do {
            System.out.println("\n--- UČILICA GEOMETRIJE ---");
            System.out.println("1. Dodaj novi lik");
            System.out.println("2. Ispiši sve likove");
            System.out.println("3. Sortiraj po površini (uzlazno)");
            System.out.println("0. Izlaz");
            System.out.print("Odabir: ");

            if (!scanner.hasNextInt()) {
                // korisnik je unio slovo ili simbol
                System.out.println("Neispravan unos. Nemoj unosit slova ili znakove.");
                scanner.next();       // ODBACI taj krivi unos
                izbor = -1;      // postavi na nevažeću vrijednost
            } else {
                izbor = scanner.nextInt();
            }

            switch (izbor) {
                    case 1 -> dodajLik();
                    case 2 -> {System.out.println("\n--- POPIS SVIH LIKOVA ---");ispisiSve();}
                    case 3 -> sortirajPoPovrsini();
                    case 0 -> System.out.println("Doviđenja!");
                    default -> {
                        // Ovdje NE ispisujemo grešku ako je već bila slovo
                        if (izbor != -1) {
                            System.out.println("Neispravan unos. Očekuje se broj 0-3.");
                        }
                    }
            }
        } while (izbor != 0);
    }

    private static void dodajLik() {

        int odabir;

        System.out.println("\nOdaberite lik:");
        System.out.println("1. Trokut");
        System.out.println("2. Krug");
        System.out.println("3. Pravokutnik");
        System.out.print("Odabir: ");

        if (!scanner.hasNextInt()) {
            // korisnik je unio slovo ili simbol
            System.out.println("Biraš redni broj lika. Nemoj unosit slova ili znakove.");
            scanner.next();       // ODBACI taj krivi unos
            odabir = -1;      // postavi na nevažeću vrijednost
        } else {
            odabir = scanner.nextInt();
        }
        switch (odabir) {
                case 1 -> {
                    System.out.print("a: ");
                    double a = scanner.nextDouble();
                    System.out.print("b: ");
                    double b = scanner.nextDouble();
                    System.out.print("c: ");
                    double c = scanner.nextDouble();
                    likovi.add(new Trokut(a, b, c));
                }
                case 2 -> {
                    System.out.print("r: ");
                    double r = scanner.nextDouble();
                    likovi.add(new Krug(r));
                }
                case 3 -> {
                    System.out.print("a: ");
                    double a = scanner.nextDouble();
                    System.out.print("b: ");
                    double b = scanner.nextDouble();
                    likovi.add(new Pravokutnik(a, b));
                }
            default -> {
                // Ovdje NE ispisujemo grešku ako je već bila slovo
                if (odabir != -1) {
                    System.out.println("Nemoj tako. Očekuje se broj 1-3.");
                }
            }
        }
    }

    private static void ispisiSve() {
        if (likovi.isEmpty()) {
            System.out.println("Nema kreiranih likova.");
            return;
        }

        for (GeometrijskiLik lik : likovi) {
            System.out.printf("%s | Površina: %.2f | Opseg: %.2f%n",
                    lik.toString(), lik.povrsina(), lik.opseg());
        }
    }

    private static void sortirajPoPovrsini() {
        likovi.sort(Comparator.comparingDouble(GeometrijskiLik::povrsina));
        System.out.println("\n--- Likovi su sada sortirani po površini:");
        ispisiSve();

    }
}