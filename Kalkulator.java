public class Kalkulator {

    private static final String ZNAKI = "0123456789ABCDEF";

    public static String Zdziesietnego(int liczba, int system ){
        if(liczba == 0){
            return "";
        }
        String wynik = "";
        while(liczba > 0){
            int reszta = liczba % system;
            wynik = ZNAKI.charAt(reszta) + wynik;
            liczba = liczba / system;
        }

        return wynik;
    }
    public static int Nadzisietny(String liczba, int system){
        return 0;
    }
}
