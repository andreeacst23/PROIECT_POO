import java.util.ArrayList;
import java.util.Vector;
import javax.swing.*;
import java.awt.*;
import java.io.*;

public class TestPublicatie {
    public static void main(String[] args) {
        System.out.println("===MANUALE===");
        Manual m1 = new Manual();
        Manual m2 = new Manual("Matematica", "Andrei Popescu", 2023, 50.00, "Matematica", 200, "Liceu", "Art");
        Manual m3 = new Manual(m2);
        m1.setTitlu("Informatica");
        m1.setAutor("Maria Ionescu");
        m1.setAnAparitie(2021);
        m1.setPret(35.00);
        m1.setNrPagini(178);
        m1.setNivelStudiu("Gimnaziu");
        m1.setEditura("Corint");

        m1.afisareInformatii();
        System.out.println("-----------");
        m2.afisareInformatii();
        System.out.println("-----------");
        m3.afisareInformatii();
        System.out.println("\n===ROMANE===");

        Roman r1 = new Roman();
        Roman r2 = new Roman("Baltagul", "Mihail Sadoveanu", 1930, 60.00, "Traditionalist", 250, "Cartea Romaneasca", "Cartonata");
        Roman r3 = new Roman(r2);
        r1.setTitlu("Morometii");
        r1.setAutor("Marin Preda");
        r1.setAnAparitie(1955);
        r1.setPret(60.00);
        r1.setGenLiterar("Realist");
        r1.setNrPagini(500);
        r1.setEditura("Cartea Romaneasca");
        r1.setTipCoperta("Cartonata");

        r2.setNrPagini(r2.getNrPagini() / 2);

        r1.afisareInformatii();
        System.out.println("---------");
        r2.afisareInformatii();
        System.out.println("---------");
        r3.afisareInformatii();

        Object[] manuale = new Object[10];
        manuale[0] = m1;
        manuale[1] = m2;
        manuale[2] = m3;
        manuale[3] = new Manual();
        manuale[4] = new Manual();
        manuale[5] = new Manual();
        manuale[6] = new Manual();
        manuale[7] = new Manual();
        manuale[8] = new Manual();
        manuale[9] = new Manual();

        System.out.println("\nVECTOR PENTRU 10 MANUALE ");
        for (int i = 0; i < manuale.length; i += 2){
            System.out.println(manuale[i]);
    }

        Object[] romane = new Object[10];
        romane[0] = r1;
        romane[1] = r2;
        romane[2] = r3;
        romane[3] = new Roman();
        romane[4] = new Roman();
        romane[5] = new Roman();
        romane[6] = new Roman();
        romane[7] = new Roman();
        romane[8] = new Roman();
        romane[9] = new Roman();

        System.out.println("\nVECTOR PENTRU 10 ROMANE");
        for (int i = 0; i < romane.length; i++) {
            System.out.println(romane[i]);
        }

        System.out.println("\n===== TEST GETTERI =====");
        System.out.println("Titlul manualului: " + m2.getTitlu());
        System.out.println("Autorul romanului: " + r2.getAutor());
        System.out.println("Pretul romanului: " + r2.getPret());


        System.out.println("\n===DICTIONARE===");
        Dictionar d1 = new Dictionar();
        Dictionar d2 = new Dictionar("DEX", "Academia Romana", 2021, 150.00, "Romana", 75000, "Explicativ", "Univers Enciclopedic", true, "Tiparit");
        Dictionar d3 = new Dictionar(d2);
        d1.setTitlu("Oxford English Dictionary");
        d1.setAutor("Oxford Press");
        d1.setAnAparitie(2020);
        d1.setPret(200.00);
        d1.setLimba("Engleza");
        d1.setNumarCuvinte(60000);
        d1.setTipDictionar("Bilingv");
        d1.setEditura("Oxford");
        d1.setEditieRevizuita(true);
        d1.setFormatDictionar("Digital");
        d1.afisareInformatii();
        System.out.println("---------");
        d2.afisareInformatii();
        System.out.println("---------");
        d3.afisareInformatii();

        System.out.println("\n===ENCICLOPEDII===");
        Enciclopedie e1 = new Enciclopedie();
        Enciclopedie e2 = new Enciclopedie("Enciclopedia Universala Britanica", "Britannica", 2018, 450.00, 10, "General", 25000, "Litera", true, "Adulti");
        Enciclopedie e3 = new Enciclopedie(e2);
        e1.setTitlu("Enciclopedia Animalelor");
        e1.setAutor("National Geographic");
        e1.setAnAparitie(2022);
        e1.setPret(120.00);
        e1.setNumarVolume(3);
        e1.setDomeniu("Zoologie");
        e1.setNumarArticole(1500);
        e1.setEditura("RAO");
        e1.setContinePlanseColor(true);
        e1.setGrupTinta("Copii");
        e1.afisareInformatii();
        System.out.println("---------");
        e2.afisareInformatii();
        System.out.println("---------");
        e3.afisareInformatii();

        System.out.println("\n===== TEST GETTERI =====");
        System.out.println("Limba dictionarului: " + d2.getLimba());
        System.out.println("Numar cuvinte dictionar: " + d2.getNumarCuvinte());
        System.out.println("Domeniul enciclopediei: " + e2.getDomeniu());
        System.out.println("Numar volume enciclopedie: " + e2.getNumarVolume());

        System.out.println("\n===== TEST CALCUL PRET =====");
        System.out.println("Pret de baza dictionar: " + d2.getPret() + " -> Pret calculat (* 0.5): " + d2.calculPret());
        System.out.println("Pret de baza enciclopedie: " + e2.getPret() + " -> Pret calculat (* 0.8): " + e2.calculPret());

//TESTARE REVISTA ZIAR

        System.out.println("=== REVISTE ===");

        Revista rev1 = new Revista();
        Revista rev2 = new Revista("National Geographic", "John Smith", 2023,
                25.00, "Stiinta", "Lunara", 100);
        Revista rev3 = new Revista(rev2);

        rev1.setTitlu("Stiinta si Tehnica");
        rev1.setAutor("Mihai Popescu");
        rev1.setAnAparitie(2024);
        rev1.setPret(20.00);
        rev1.setDomeniu("Tehnologie");
        rev1.setPeriodicitate("Saptamanala");
        rev1.setNumarPagini(80);

        rev1.afisareInformatii();
        System.out.println("-----------");
        rev2.afisareInformatii();
        System.out.println("-----------");
        rev3.afisareInformatii();

        // Cream un vector de tip Object cu 10 pozitii
        Object[] reviste = new Object[10];

// Introducem primele 3 obiecte deja create
        reviste[0] = rev1;
        reviste[1] = rev2;
        reviste[2] = rev3;

// Completam vectorul cu alte 7 obiecte Revista
        reviste[3] = new Revista();
        reviste[4] = new Revista();
        reviste[5] = new Revista();
        reviste[6] = new Revista();
        reviste[7] = new Revista();
        reviste[8] = new Revista();
        reviste[9] = new Revista();

// Afisam titlul sectiunii
        System.out.println("\n==== VECTOR PENTRU 10 REVISTE ====");

// Parcurgem vectorul de la prima pana la ultima pozitie
        for (int i = 0; i < reviste.length; i++) {

            // Afisam fiecare obiect din vector
            System.out.println(reviste[i]);
        }


        System.out.println("\n=== ZIARE ===");

        Ziar z1 = new Ziar();
        Ziar z2 = new Ziar("Adevarul", "Redactia Adevarul", 2023,
                5.00, "Nationala", "Bucuresti", 20);
        Ziar z3 = new Ziar(z2);

        z1.setTitlu("Viata Libera");
        z1.setAutor("Redactia Viata Libera");
        z1.setAnAparitie(2024);
        z1.setPret(4.00);
        z1.setEditie("Locala");
        z1.setLocalitate("Galati");
        z1.setNumarPagini(16);

        z2.setLocalitate("Galati");

        z1.afisareInformatii();
        System.out.println("-----------");
        z2.afisareInformatii();
        System.out.println("-----------");
        z3.afisareInformatii();

        // definim un vector de tip Object cu 10 pozitii
        Object[] ziare = new Object[10];

// Introducem primele 3 obiecte deja create
        ziare[0] = z1;
        ziare[1] = z2;
        ziare[2] = z3;

// Completam vectorul cu alte 7 obiecte Ziar
        ziare[3] = new Ziar();
        ziare[4] = new Ziar();
        ziare[5] = new Ziar();
        ziare[6] = new Ziar();
        ziare[7] = new Ziar();
        ziare[8] = new Ziar();
        ziare[9] = new Ziar();

// Afisam titlul sectiunii
        System.out.println("\n==== VECTOR PENTRU 10 ZIARE ====");

// Parcurgem vectorul de la prima pana la ultima pozitie
        for (int i = 0; i < ziare.length; i++) {

            // Afisam fiecare obiect din vector
            System.out.println(ziare[i]);
        }

        System.out.println("\n===== TEST GETTERI =====");

        System.out.println("Titlul revistei: " + rev2.getTitlu());
        System.out.println("Domeniul revistei: " + rev2.getDomeniu());
        System.out.println("Numarul de pagini: " + rev2.getNumarPagini());

        System.out.println("Titlul ziarului: " + z2.getTitlu());
        System.out.println("Localitatea ziarului: " + z2.getLocalitate());
        System.out.println("Pretul ziarului: " + z2.getPret());

        // Vector cu 10 elemente din clasa Dictionar
        Object[] dictionare = new Object[10];
        dictionare[0] = new Dictionar("DEX", "Academia Romana", 2021, 150.00, "Romana", 75000, "Explicativ", "Univers Enciclopedic", true, "Tiparit");
        dictionare[1] = new Dictionar("Oxford English Dictionary", "Oxford Press", 2020, 200.00, "Engleza", 60000, "Explicativ", "Oxford", true, "Tiparit");
        dictionare[2] = new Dictionar("Dictionar Roman-Englez", "Leon Levitchi", 2019, 85.50, "Romana-Engleza", 45000, "Bilingv", "Teora", true, "Tiparit");
        dictionare[3] = new Dictionar("Dictionar Francez-Roman", "Gheorghe Bulgar", 2018, 72.00, "Franceza-Romana", 38000, "Bilingv", "Corint", false, "Tiparit");
        dictionare[4] = new Dictionar("Dictionar de Sinonime", "Mircea Seche", 2022, 95.00, "Romana", 50000, "Sinonime", "Litera", true, "Tiparit");
        dictionare[5] = new Dictionar("Dictionar Medical", "Valeriu Rusu", 2021, 180.00, "Romana", 40000, "Specializat", "Medicala", true, "Tiparit");
        dictionare[6] = new Dictionar("Dictionar German-Roman", "Mihai Isbasescu", 2017, 68.00, "Germana-Romana", 35000, "Bilingv", "Niculescu", false, "Digital");
        dictionare[7] = new Dictionar("Dictionar de Neologisme", "Florin Marcu", 2020, 110.00, "Romana", 42000, "Neologisme", "Saeculum", true, "Tiparit");
        dictionare[8] = new Dictionar("Dictionar Spaniol-Roman", "Ioana Anghel", 2023, 79.90, "Spaniola-Romana", 32000, "Bilingv", "Polirom", true, "Digital");
        dictionare[9] = new Dictionar("Dictionar Juridic", "Ion Deleanu", 2022, 130.00, "Romana", 25000, "Specializat", "CH Beck", true, "Tiparit");

        System.out.println("\n===== VECTOR 10 DICTIONARE =====");
        for (int i = 0; i < dictionare.length; i++) {
            System.out.println("--- Dictionar " + (i + 1) + " ---");
            System.out.println(dictionare[i]);
        }

        // Vector cu 10 elemente din clasa Enciclopedie
        ArrayList<Object> enciclopedii = new ArrayList<>();
        enciclopedii.add(new Enciclopedie("Enciclopedia Universala Britanica", "Britannica", 2018, 450.00, 10, "General", 25000, "Litera", true, "Adulti"));
        enciclopedii.add(new Enciclopedie("Enciclopedia Animalelor", "National Geographic", 2022, 120.00, 3, "Zoologie", 1500, "RAO", true, "Copii"));
        enciclopedii.add(new Enciclopedie("Enciclopedia Istoriei Lumii", "Jane Bingham", 2020, 165.00, 4, "Istorie", 3200, "Corint", true, "General"));
        enciclopedii.add(new Enciclopedie("Enciclopedia Spatiului", "Heather Couper", 2021, 140.00, 2, "Astronomie", 1800, "Litera", true, "Tineri"));
        enciclopedii.add(new Enciclopedie("Enciclopedia Corpului Uman", "Steve Parker", 2019, 135.00, 1, "Medicina", 1200, "RAO", true, "General"));
        enciclopedii.add(new Enciclopedie("Enciclopedia Plantelor", "Christopher Brickell", 2017, 190.00, 2, "Botanica", 5000, "Enciclopedia RAO", true, "Adulti"));
        enciclopedii.add(new Enciclopedie("Enciclopedia Stiintei", "Dorling Kindersley", 2023, 155.00, 1, "Stiinta", 2400, "Litera", true, "Elevi"));
        enciclopedii.add(new Enciclopedie("Enciclopedia Geografica a Lumii", "Silviu Negut", 2020, 210.00, 5, "Geografie", 4100, "Meronia", false, "Adulti"));
        enciclopedii.add(new Enciclopedie("Enciclopedia Artei", "Andrew Graham-Dixon", 2018, 280.00, 3, "Arta", 2900, "Vellant", true, "Adulti"));
        enciclopedii.add(new Enciclopedie("Enciclopedia Tehnologiei", "Clive Gifford", 2024, 145.00, 2, "Tehnologie", 2100, "Art", true, "Tineri"));

        System.out.println("\n===== VECTOR 10 ENCICLOPEDII =====");
        for (Object obj : enciclopedii) {
            System.out.println(obj);
        }
        interfataGrafica(manuale, romane, dictionare, enciclopedii, reviste, ziare);

        scrieInFisier(manuale, "manuale.txt");
        scrieInFisier(romane, "romane.txt");
        scrieInFisier(dictionare, "dictionare.txt");
        scrieInFisier(enciclopedii, "enciclopedii.txt");
        scrieInFisier(ziare, "ziare.txt");
        scrieInFisier(reviste, "reviste.txt");

        citesteDinFisier("manuale.txt");
        citesteDinFisier("romane.txt");
        citesteDinFisier("dictionare.txt");
        citesteDinFisier("enciclopedii.txt");
        citesteDinFisier("ziare.txt");
        citesteDinFisier("reviste.txt");
    }

    //De aici incep punctele 4 si 5

    public static String cautaManuale(Object[] manuale, String materie, int nrMinimPagini) {
        String rezultat = "";

        for (int i = 0; i < manuale.length; i++) {
            Manual m = (Manual) manuale[i];

            if (materie.equalsIgnoreCase(m.getMaterie()) &&
                    m.getNrPagini() >= nrMinimPagini){
                rezultat += m.toString() + "\n";
            }
        }
        return rezultat;
    }

    public static String cautaRomane(Object[] romane, String genLiterar, int nrMinimPagini) {
        String rezultat = "";

        for (int i = 0; i < romane.length; i++) {
            Roman r = (Roman) romane[i];

            if (genLiterar.equalsIgnoreCase(r.getGenLiterar()) &&
                    r.getNrPagini() >= nrMinimPagini) {
                rezultat += r.toString() + "\n";
            }
        }
        return rezultat;
    }

    public static String cautaDictionare(Object[] dictionare, String limba, int nrMinimCuvinte) {
        String rezultat = "";

        for (int i = 0; i < dictionare.length; i++) {
            Dictionar d = (Dictionar) dictionare[i];

            if (limba.equalsIgnoreCase(d.getLimba()) &&
                    d.getNumarCuvinte() >= nrMinimCuvinte) {
                System.out.println(d);
                rezultat += d.toString() + "\n\n";
            }
        }
        return rezultat;
    }

    public static String cautaEnciclopedii(ArrayList<Object> enciclopedii, String grupTinta, int nrMinimVolume) {
        String rezultat = "";

        for (int i = 0; i < enciclopedii.size(); i++) {
            Enciclopedie enc = (Enciclopedie) enciclopedii.get(i);

            if (grupTinta.equalsIgnoreCase(enc.getGrupTinta()) &&
                    enc.getNumarVolume() >= nrMinimVolume) {
                System.out.println(enc);
                rezultat += enc.toString() + "\n\n";
            }
        }
        return rezultat;
    }


    // TEMA 4 - CAUTARE REVISTE
    public static String cautaReviste(Object[] reviste, String domeniu, int nrMinimPagini) {
        String rezultat = "";

        for (int i = 0; i < reviste.length; i++) {
            Revista r = (Revista) reviste[i];

            if (r.getDomeniu() != null &&
                    domeniu.equalsIgnoreCase(r.getDomeniu()) &&
                    r.getNumarPagini() >= nrMinimPagini) {

                rezultat += r.toString() + "\n";
            }
        }

        return rezultat;
    }

    // TEMA 4 - CAUTARE ZIARE
    public static String cautaZiare(Object[] ziare, String localitate, int nrMinimPagini) {
        String rezultat = "";

        for (int i = 0; i < ziare.length; i++) {
            Ziar z = (Ziar) ziare[i];

            if (z.getLocalitate() != null &&
                    localitate.equalsIgnoreCase(z.getLocalitate()) &&
                    z.getNumarPagini() >= nrMinimPagini) {

                rezultat += z.toString() + "\n";
            }
        }

        return rezultat;
    }
    public static void interfataGrafica(Object[] manuale, Object[] romane,
                                        Object[] dictionare, ArrayList<Object> enciclopedii,
                                        Object[] reviste, Object[] ziare) {
        JFrame f = new JFrame("Cautare publicatii");
        f.setSize(520, 420);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new FlowLayout());

        JComboBox<String> tip = new JComboBox<>(new String[]{
            "Manual", "Roman", "Dictionar", "Enciclopedie", "Revista", "Ziar"
        });

        JLabel labelCond1 = new JLabel("Materia:");
        JTextField conditie1 = new JTextField(15);

        JLabel labelCond2 = new JLabel("Numar minim de pagini:");
        JTextField conditie2 = new JTextField(15);

        JButton cauta = new JButton("Cauta");

        JTextArea rezultat = new JTextArea(12, 40);
        rezultat.setEditable(false);

        tip.addActionListener(e -> {
            String selectie = String.valueOf(tip.getSelectedItem());
            switch (selectie) {
                case "Manual" -> {
                    labelCond1.setText("Materia:");
                    labelCond2.setText("Numar minim de pagini:");
                }
                case "Roman" -> {
                    labelCond1.setText("Gen Literar:");
                    labelCond2.setText("Numar minim de pagini:");
                }
                case "Dictionar" -> {
                    labelCond1.setText("Limba:");
                    labelCond2.setText("Numar minim de cuvinte:");
                }
                case "Enciclopedie" -> {
                    labelCond1.setText("Grup tinta:");
                    labelCond2.setText("Numar minim de volume:");
                }
                case "Revista"-> {
                    labelCond1.setText("Domeniu:");
                    labelCond2.setText("Numar minim de pagini");
                }

                case "Ziar"-> {
                    labelCond1.setText("Localitatea:");
                    labelCond2.setText("Numar minim de pagini:");
                }
            }

            f.revalidate();
            f.repaint();
        });

        f.add(new JLabel("Alege tipul publicatiei:"));
        f.add(tip);
        f.add(labelCond1);
        f.add(conditie1);
        f.add(labelCond2);
        f.add(conditie2);
        f.add(cauta);
        f.add(new JScrollPane(rezultat));

        cauta.addActionListener(e -> {
            try {
                String valoare1 = conditie1.getText().trim();
                int valoare2 = Integer.parseInt(conditie2.getText().trim());

                String selectie = String.valueOf(tip.getSelectedItem());
                String rezultatCautare = switch (selectie) {
                    case "Manual"       -> cautaManuale(manuale, valoare1, valoare2);
                    case "Roman"        -> cautaRomane(romane, valoare1, valoare2);
                    case "Dictionar"    -> cautaDictionare(dictionare, valoare1, valoare2);
                    case "Enciclopedie" -> cautaEnciclopedii(enciclopedii, valoare1, valoare2);
                    case "Revista" -> cautaReviste(reviste, valoare1, valoare2);
                    case "Ziar" -> cautaZiare(ziare, valoare1, valoare2);

                    default -> "";
                };

                if (rezultatCautare.isEmpty()) {
                    rezultat.setText("Nu exista publicatii care sa indeplineasca aceste conditii.");
                } else {
                    rezultat.setText(rezultatCautare);
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(f, "Introdu un numar intreg valid pentru \""+labelCond2.getText().replace(":","") + "\"!");
            }
        });
        f.setVisible(true);
    }
    // EX 6

    public static void scrieInFisier(Object[] vector, String numeFisier){
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(numeFisier))) {
            for(Object obj : vector){
                bw.write(obj.toString());
                bw.newLine();
                bw.write("------------------");
                bw.newLine();
            }
        } catch (IOException e){
            System.out.println("Eroare la scrierea fisierului: " + e.getMessage());
        }
    }

    public static void scrieInFisier(ArrayList<Object> lista, String numeFisier){
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(numeFisier))) {
            for(Object obj : lista){
                bw.write(obj.toString());
                bw.newLine();
                bw.write("------------------");
                bw.newLine();
            }
        } catch (IOException e){
            System.out.println("Eroare la scrierea fisierului: " + e.getMessage());
        }
    }

    public static void citesteDinFisier(String numeFisier){
        System.out.println("\n=== CITIRE DIN FIISERUL  " + numeFisier + " ===");
        try (BufferedReader br = new BufferedReader(new FileReader(numeFisier))) {
            String linie;
            while((linie = br.readLine()) != null){
                System.out.println(linie);
            }
        } catch (IOException e) {
            System.out.println("Eroare la scrierea fisierului: " + e.getMessage());
        }
    }
}



