public class Mitfahrer {

    public void mitfahrerAusgabe() {

        String[] namen = {"Megan Fox", "Peter Fox", "Jean Reno", "Jennifer Lopez"};
        char[] geschlecht = {'W', 'M', 'M', 'W'};
        String[] geburtsjahr = {"1986", "1981", "1948", "1969"};

        for (int i = 0; i < namen.length; i++) {
            System.out.println("Mitfahrer: " + namen[i]);
            System.out.println("Geschlecht: " + geschlecht[i]);
            System.out.println("Geburtsjahr: " + geburtsjahr[i]);
            System.out.println();
        }
    }
}