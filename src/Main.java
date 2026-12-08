import java.util.logging.Logger;

public class Main {
    public static void main(String[] args) {
        int a = 30;

        System.out.println();
        System.out.println("*****Primjeri uvjetovanja*****");
        System.out.println();

        // ako je izraz istinit ispisuje se blok naredbi u zagradi nakon izraza
//        if (a > 30) {
//            System.out.println("Broj " + a + " je veći od traženoga!");
//        } else {
//            // ako izraz u zagradi nije istinit, izvršava se else blok naredbi
//            System.out.println("Broj " + a + " je manji od traženoga!");
//        }

        // Proširena if naredba
        if (a > 30) {
            System.out.println("Broj " + a + " je veći od traženoga!");
        } else if (a == 30) {
            // Provjera je li varijabla a jednaka (==) broju 30
            System.out.println("Broj " + a + " je jednak traženom broju!");
        } else {
            // ako izraz u zagradi nije istinit, izvršava se else blok naredbi
            System.out.println("Broj " + a + " je manji od traženoga!");
        }

        System.out.println();
        System.out.println("*****Zadatak 1*****");
        System.out.println();
        // Zadatak ovisno o unesenoj ocijeni od 1 - 5 ispiši tekstualnu vrijednost ocjene (nedovoljan, dovoljan, dobar, vrlo dobar, odličan)

        int ocjena = -5;

        if (ocjena == 1) {
            System.out.printf("Ocjena %d je nedovoljan", ocjena);
        } else if (ocjena == 2) {
            System.out.printf("Ocjena %d je dovoljan", ocjena);
        } else if (ocjena == 3) {
            System.out.printf("Ocjena %d je dobar", ocjena);
        } else if (ocjena == 4) {
            System.out.printf("Ocjena %d je vrlo dobar", ocjena);
        } else if (ocjena == 5) {
            System.out.printf("Ocjena %d je odličan", ocjena);
        } else {
            System.out.printf("Unesena ocjena %d nije valjana", ocjena);
        }

        System.out.println("\n");
        System.out.println("*****Naredba Switch*****");
        System.out.println();

        switch (ocjena) {
            case 1:
                System.out.printf("Ocjena %d je nedovoljan", ocjena);
                break;
            case 2:
                System.out.printf("Ocjena %d je dovoljan", ocjena);
                break;
            case 3:
                System.out.printf("Ocjena %d je dobar", ocjena);
                break;
            case 4:
                System.out.printf("Ocjena %d je vrlo dobar", ocjena);
                break;
            case 5:
                System.out.printf("Ocjena %d je odličan", ocjena);
                break;
            default:
                System.out.printf("Unesena ocjena %d nije valjana", ocjena);
        }

        System.out.println("\n");
        System.out.println("*****Provjera parni/neparni brojevi*****");
        System.out.println();

        int broj = 1;

        switch (broj) {
            case 1:
            case 3:
            case 5:
                System.out.printf("Neparan broj");
                break;
            case 2:
            case 4:
                System.out.printf("Paran broj");
                break;
            default:
                System.out.printf("Uneseni broj %d mora bit od 1 do 5", broj);
        }

        System.out.println("\n");
        System.out.println("*****Vježba switch*****");
        System.out.println();
        // Vježba switch
        // Na osnovu unesenog dana ispiši je li uneseni dan radni dan ili vikend. Pokrijte slučaj i kada je uneseni dan nepostojeći dan u tjednu.

        String dan = "Utorak";
        dan = dan.toLowerCase();

        switch (dan) {
            case "ponedjeljak":
            case "utorak":
            case "srijeda":
            case "četvrtak":
            case "petak":
                System.out.printf("Dan %s je radni dan", dan);
                break;
            case "subota":
            case "nedjelja":
                System.out.printf("Dan %s je vikend", dan);
                break;
            default:
                System.out.printf("Uneseni dan %s nije valjan", dan);
        }
    }
}