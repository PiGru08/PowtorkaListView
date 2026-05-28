import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String tytul, tresc;
        Notatka notatka1,notatka2;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj tytul notatki: ");
        tytul = scanner.nextLine();
        System.out.println("Podaj tresc");
        tresc = scanner.nextLine();
        notatka1 = new Notatka(tytul, tresc);
        notatka1.wyswietlNotatke();
        notatka1.diagnostyczna();
        System.out.println("Podaj tytuł drugiej notatki: ");
        tytul = scanner.nextLine();
        System.out.println("Podaj tresc drugiej notatki: ");
        tresc = scanner.nextLine();
        notatka2 = new Notatka(tytul,tresc);
        notatka2.wyswietlNotatke();
        notatka2.diagnostyczna();


    }
}