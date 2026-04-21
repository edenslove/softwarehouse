import java.util.ArrayList;

public class ZespolProjektowy {
        private String nazwaProjektu;
        private ArrayList<Pracownik> pracownicy;

        public ZespolProjektowy(String nazwaProjektu) {
            this.nazwaProjektu = nazwaProjektu;
            this.pracownicy = new ArrayList<>();
        }

        public void dodajPracownika(Pracownik pracownik) {
            pracownicy.add(pracownik);
        }

        public double policzLacznyKoszt() {
            double suma = 0;
            for (Pracownik p : pracownicy) {
                suma += p.obliczKosztMiesieczny(); // Polimorfizm w działaniu
            }
            return suma;
        }

        public void wypiszSkladZespolu() {
            System.out.println("--- Skład zespołu projektu: " + nazwaProjektu + " ---");
            for (Pracownik p : pracownicy) {
                System.out.println(p.toString()); // Użycie nadpisanego toString()
            }
        }

        public void wypiszProgramistow() {
            System.out.println("--- Lista Programistów (użycie instanceof) ---");
            for (Pracownik p : pracownicy) {
                if (p instanceof Programista) {
                    Programista prog = (Programista) p; // Bezpieczne rzutowanie
                    System.out.print(prog.getImie() + " -> ");
                    prog.wypiszTechnologie();
                }
            }
        }
    }

