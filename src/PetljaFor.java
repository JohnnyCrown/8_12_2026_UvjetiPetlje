public class PetljaFor {
    public static void main(String[] args) {
        System.out.println("*****For petlja*****");

        for (int i = 0; i <= 10; i++) {
            System.out.println("Broj: " + i);
        }

        System.out.println();
        System.out.println("*****Foreach petlja*****"); // enhanced for

        int [] brojevi = {2,3,4,5,6,9};

        for (int i : brojevi) {
            System.out.println(i);
        }

        // zbrojiti sve parne brojeve od 99 do 201
        // izračunaj umnožak brojeva između 44 i 55

        int zbroj = 0;

        for (int i = 99; i <= 201; i++) {
            if (i % 2 == 0) {
                zbroj += i;
            }
        }

        System.out.println("Zbroj: " + zbroj);

        long umnožak = 1;

        for (int i = 44; i <= 55; i++) {
            umnožak *= i;
        }

        System.out.println("Umnožak: " + umnožak);
    }
}
