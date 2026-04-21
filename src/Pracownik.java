public class Pracownik {
    private String idPracownika;
    private String imie;
    private String nazwisko;
    private double stawkaBazowa;

    public Pracownik (String idPracownika, String imie, String nazwisko, double stawkaBazowa) {
        this.idPracownika = idPracownika;
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.stawkaBazowa = stawkaBazowa;
    }


    public final String pobierzIdPracownika() {
        return idPracownika;
    }

    public double obliczKosztMiesieczny() {
        return stawkaBazowa;
    }

    public String przedstawSie() {
        return "Jestem pracownikiem zespołu: " + imie + " " + nazwisko;
    }

    public String getImie() { return imie; }
    public String getNazwisko() { return nazwisko; }
    public double getStawkaBazowa() { return stawkaBazowa; }

    @Override
    public String toString() {
        return "-------------DANE PRACOWNIKA------------\n"
                + "\n Id Pracownika: " + this.idPracownika
                + "\n Imie: " + this.imie
                + "\n Nazwisko: " + this.nazwisko
                + "\n Stawka Bazowa: " + this.stawkaBazowa;
    }

    @Override
    public boolean equals(Object o) {
        Pracownik that = (Pracownik) o;
        return this.idPracownika == that.idPracownika;
    }


}
