import java.util.ArrayList;

public class Koszyk {

    private ArrayList<Produkt> produkty = new ArrayList<>();

    public void dodajProdukt(Produkt produkt) {
        produkty.add(produkt);
    }

    public void pokazKoszyk() {

        double suma = 0;

        System.out.println("\nKoszyk:");

        for (Produkt p : produkty) {
            System.out.println(p.getNazwa() + " - " + p.getCena() + " zł");
            suma += p.getCena();
        }

        System.out.println("Suma: " + suma + " zł");
    }
}