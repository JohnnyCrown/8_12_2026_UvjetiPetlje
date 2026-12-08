public class PetljaWhile {
    public static void main(String[] args) {
        int a = 20;

//        while (a <= 30) {
//            System.out.println(a);
//            a++; // povećaj vrijednost varijable za 1
//        }

        while (a > 10) {
            System.out.println(a);
            a--; // smanji vrijednost varijable za 1
        }

        // Do while petlja - izvršava se makar jednom, makar uvjet bio ne istinit
        System.out.println();
        System.out.println("*****Do while petlja*****");
        do {
            System.out.println(a);
            a--;
        } while (a > 10);
    }
}
