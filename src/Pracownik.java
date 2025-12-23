public class Pracownik {

    // Pola
    private String imie;
    private int pensja;
    private String dzial;
    private int wiek;

    // Konstruktor
    public Pracownik(String imie, int pensja, String dzial, int wiek) {
        this.imie = imie;
        this.pensja = pensja;
        this.dzial = dzial;
        this.wiek = wiek;
    }

    // Gettery
    public String getImie() {
        return imie;
    }

    public int getPensja() {
        return pensja;
    }

    public String getDzial() {
        return dzial;
    }

    public int getWiek() {
        return wiek;
    }

    @Override
    public String toString() {
        return "🧑‍💼 " + this.imie + "  ->  pensja: " + this.pensja + " zł💵    dział -> " + this.dzial + "  wiek: " + this.wiek;
    }
}
