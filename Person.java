public class Person {

    private String vorname;
    private String nachname;
    private char geschlecht;
    private String geburtsjahr;

    public Person(String vorname, String nachname, char geschlecht, String geburtsjahr) {
        this.vorname = vorname;
        this.nachname = nachname;
        this.geschlecht = geschlecht;
        this.geburtsjahr = geburtsjahr;
    }

    public Person() {
        vorname = "Mehmet";
        nachname = "Demirayak";
        geschlecht = 'M';
        geburtsjahr = "1997";
    }

    public void halter() {
        System.out.println("Vorname vom Fahrzeughalter: " + vorname);
        System.out.println("Nachname vom Fahrzeughalter: " + nachname);
        System.out.println("Geschlecht von der Person: " + geschlecht);
        System.out.println("Geburtsjahr vom Fahrzeughalter: " + geburtsjahr);
    }
}