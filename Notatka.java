public class Notatka {
    private static int licznikNotatek;
    private int idNotatki;
    protected String tytul,tresc;

    public Notatka(String tytul, String tresc) {
        this.tytul = tytul;
        this.tresc = tresc;
        licznikNotatek++;
        idNotatki = licznikNotatek;
    }
    public void wyswietlNotatke(){
        System.out.println(tytul+": "+tresc);
    }
    public void diagnostyczna(){
        System.out.println(licznikNotatek+"; "+idNotatki+"; "+tytul+"; "+tresc);
    }
}
