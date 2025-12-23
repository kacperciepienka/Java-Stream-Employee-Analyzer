import java.util.Map;

public class RaportFirmy {

    private long liczbaPracownikow;
    private double sredniaPesja;
    private Pracownik najstarszy;
    private double sredniWiek;

    public RaportFirmy(long liczbaPracownikow, double sredniaPesja, Pracownik najstarszy, double sredniWiek) {
        this.liczbaPracownikow = liczbaPracownikow;
        this.sredniaPesja = sredniaPesja;
        this.najstarszy = najstarszy;
        this.sredniWiek = sredniWiek;
    }

    public long getLiczbaPracownikow() {
        return liczbaPracownikow;
    }

    public double getSredniaPesja() {
        return sredniaPesja;
    }

    public double sredniaPesja(){
        return sredniaPesja;
    }

    public Pracownik getNajstarszy() {
        return najstarszy;
    }

    public double getSredniWiek() {
        return sredniWiek;
    }

    @Override
    public String toString() {
        return  "Liczba pracowników firmy:    " + this.liczbaPracownikow + "\n" +
                "Średnia pensja pracowników:  " + (Math.round(getSredniaPesja() * 100.0) / 100.0) + " zł\n" +
                "Najstarszy pracownik firmy:  " + najstarszy.getImie() + "(wiek: " + najstarszy.getWiek() +" lat)" + "\n" +
                "Średni wiek pracowników:     " + (Math.round(getSredniWiek() * 10.0) / 10.0) + "lat\n";
    }
}