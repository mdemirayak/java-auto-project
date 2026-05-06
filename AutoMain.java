public class AutoMain {

    public static void main(String[] args) {

        Auto a1 = new Auto("Smart Cabrio", "Kleinwagen", 599, 45);
        Auto a2 = new Auto("Porsche 911 Turbo", "Rennwagen", 3299, 222);
        Auto a3 = new Auto("Cadillac Eldorado", "Limousine", 4565, 225);
        Auto myAuto = new Auto();

        Person my = new Person();
        Mitfahrer mitfahrer = new Mitfahrer();

        myAuto.ausgeben();

        a1.ausgeben();
        a2.ausgeben();
        a3.ausgeben();

        a1.tunen();
        System.out.println("Nach dem Tuning:");
        a1.ausgeben();

        System.out.println("Leistung von Auto 3: " + a3.leistungInPS() + " PS");
        System.out.println("Ist Auto 3 stärker als Auto 2? " + a3.staerker(a2));
        System.out.println("Kategorie von Auto 2: " + a2.checkKategorie());

        System.out.println();

        my.halter();

        System.out.println();

        mitfahrer.mitfahrerAusgabe();
    }
}