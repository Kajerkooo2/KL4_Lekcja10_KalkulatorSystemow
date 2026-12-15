package com.example.kalkulatorprogramistmblkcj;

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
    public static int Nadzisietny(String liczba, int system)
    {
        liczba = liczba.toUpperCase();
        int wynik = 0;
        for(int i = 0; i < liczba.length();i++) {
            char znak = liczba.charAt(i);
            int cyfra = ZNAKI.indexOf(znak);
            wynik = wynik * system + cyfra;
        }
        return wynik;
    }
}
