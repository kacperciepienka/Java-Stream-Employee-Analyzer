void main() {
    Path path = Paths.get("dane", "pracownicy.txt");

    try(Stream<String> linie = Files.lines(path)){
        List<Pracownik> pracownicy = linie
                .map(linia -> linia.split(";"))
                .map(pracownik -> new Pracownik(pracownik[0], Integer.parseInt(pracownik[1]), pracownik[2], Integer.parseInt(pracownik[3])))
                .toList();

        // Raport firmy
        long liczbaPracownikow = pracownicy.size();
        double sredniaPesja = pracownicy.stream()
                .mapToInt(Pracownik::getPensja)
                .average()
                .orElse(0.0);
        Pracownik najstarszy = pracownicy.stream()
                .max(Comparator.comparing(Pracownik::getWiek))
                .orElse(null);
        double sredniWiek = pracownicy.stream()
                .mapToInt(Pracownik::getWiek)
                .average()
                .orElse(0.0);

        RaportFirmy raportFirmy = new RaportFirmy(liczbaPracownikow, sredniaPesja, najstarszy, sredniWiek);

        // Raport działu
        Map<String, RaportDzialow> raportDzialowMap = pracownicy.stream()
                .collect(Collectors.groupingBy(
                        Pracownik::getDzial,
                        Collectors.collectingAndThen(Collectors.toList(), lista -> {
                            long liczbaPracownikowDzialu = lista.size();
                            double sredniaPesjaDzialu = lista.stream()
                                    .mapToInt(Pracownik::getPensja)
                                    .average()
                                    .orElse(0.0);
                            Pracownik najlepiejZarabiajacyDzialu = lista.stream()
                                    .max(Comparator.comparing(Pracownik::getPensja))
                                    .orElse(null);
                            String imionaDzialu = lista.stream()
                                    .map(Pracownik::getImie)
                                    .collect(Collectors.joining(", "));

                            return new RaportDzialow(liczbaPracownikowDzialu, sredniaPesjaDzialu, najlepiejZarabiajacyDzialu, imionaDzialu);
                        })
                ));

        System.out.println("======= Raport Firmy =======");
        System.out.println(raportFirmy);

        raportDzialowMap.forEach((dzial, raport) -> {
            System.out.println(dzial);
            System.out.println(raport);
        });


    }catch (java.io.IOException e){
        System.out.println("Coś poszło nie tak... ☹️");
    }
}