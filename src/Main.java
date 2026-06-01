import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Produkt p1 = new Produkt("Laptop", 3000);
        Produkt p2 = new Produkt("Myszka", 100);
        Produkt p3 = new Produkt("Klawiatura", 200);

        Koszyk koszyk = new Koszyk();

        Scanner sc = new Scanner(System.in);

        int wybor;

        do {
            System.out.println("\nSKLEP");
            System.out.println("1. Laptop - 3000 zł");
            System.out.println("2. Myszka - 100 zł");
            System.out.println("3. Klawiatura - 200 zł");
            System.out.println("4. Pokaż koszyk");
            System.out.println("0. Wyjście");

            wybor = sc.nextInt();

            switch (wybor) {

                case 1:
                    koszyk.dodajProdukt(p1);
                    System.out.println("Dodano laptop.");
                    break;

                case 2:
                    koszyk.dodajProdukt(p2);
                    System.out.println("Dodano myszkę.");
                    break;

                case 3:
                    koszyk.dodajProdukt(p3);
                    System.out.println("Dodano klawiaturę.");
                    break;

                case 4:
                    koszyk.pokazKoszyk();
                    break;
            }

        } while (wybor != 0);

        System.out.println("Koniec programu.");
    }
}