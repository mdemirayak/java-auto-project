public class Auto {

    private String name;
    private String kategorie;
    private int gewicht;
    private int leistung;

    public Auto(String name, String kategorie, int gewicht, int leistung) {
        this.name = name;
        this.kategorie = kategorie;
        this.gewicht = gewicht;
        this.leistung = leistung;
    }

    public Auto() {
        name = "Unbekannt";
        kategorie = "Unbekannt";
        gewicht = 0;
        leistung = 0;
    }

    public void ausgeben() {
        System.out.println("Name: " + name);
        System.out.println("Kategorie: " + kategorie);
        System.out.println("Gewicht: " + gewicht + " kg");
        System.out.println("Leistung: " + leistung + " kW");
        System.out.println();
    }

    public void tunen() {
        leistung = leistung + 20;
    }

    public int leistungInPS() {
        return (int)(leistung * 1.36);
    }

    public boolean staerker(Auto anderesAuto) {
        return this.leistung > anderesAuto.leistung;
    }

    public String checkKategorie() {
        if (kategorie.equals("Kleinwagen")) {
            return "Das Auto ist ein Kleinwagen.";
        } else if (kategorie.equals("Rennwagen")) {
            return "Das Auto ist ein Rennwagen.";
        } else if (kategorie.equals("Limousine")) {
            return "Das Auto ist eine Limousine.";
        } else {
            return "Kategorie unbekannt.";
        }
    }
}