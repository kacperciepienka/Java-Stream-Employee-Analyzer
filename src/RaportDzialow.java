public class RaportDzialow {

    private long liczbaPracownikowDzialu;
    private double sredniaPesjaDzialu;
    private Pracownik najlepiejZarabiajacyDzialu;
    private String imionaDzialu;

    public RaportDzialow(long liczbaPracownikowDzialu, double sredniaPesjaDzialu, Pracownik najlepiejZarabiajacyDzialu, String imionaDzialu) {
        this.liczbaPracownikowDzialu = liczbaPracownikowDzialu;
        this.sredniaPesjaDzialu = sredniaPesjaDzialu;
        this.najlepiejZarabiajacyDzialu = najlepiejZarabiajacyDzialu;
        this.imionaDzialu = imionaDzialu;
    }

    public long getLiczbaPracownikowDzialu() {
        return liczbaPracownikowDzialu;
    }

    public double getSredniaPesjaDzialu() {
        return sredniaPesjaDzialu;
    }

    public Pracownik getNajlepiejZarabiajacyDzialu() {
        return najlepiejZarabiajacyDzialu;
    }

    public String getImionaDzialu() {
        return imionaDzialu;
    }

    @Override
    public String toString() {
        return  "Liczba pracowników w dziale:   " + this.liczbaPracownikowDzialu + "\n" +
                "Średnia pensja w dziale:       " + (Math.round(getSredniaPesjaDzialu() * 100.0) / 100.0) + " zł\n" +
                "Najlepiej w dziale zarabia:    " + najlepiejZarabiajacyDzialu.getImie() +
                " (" + najlepiejZarabiajacyDzialu.getPensja() + " zł)"  + "\n" +
                "Imiona pracowników działu:     " + imionaDzialu + "\n";
    }
}