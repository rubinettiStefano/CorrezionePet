package esercizispiegazioni;


import java.util.ArrayList;

/**
 * CLASSE PET
 * Fate attenzione al nome del package, modificate la prima riga in base al vostro progetto
 * * Implementa questa classe definendo le seguenti proprietà:
 * - name (String)
 * - species (String) -> cane, gatto, coniglio ecc
 * - race (String) -> indica la razza dell'animale
 * - age (int)
 * - weight (double) -> peso
 * - height (double) -> altezza
 * - crossBreed (boolean) -> se true, l'animale è un incrocio tra due o più
 * razze, se false è un animale di razza
 * - qualities (ArrayList<String>) -> indica le qualità, pregi e difetti dell'animale
 * - visits (ArrayList<String>) ->  indica le visite veterinarie fatte dall'animale
 * Ogni stringa della lista sarà costituita nella seguente maniera:
 * [data della visita] - [tipo di visita] - [costo visita]
 * Es: 2026-04-02 14:47;operazione frattura zampa anteriore destra;70€
 * Fare riferimento al ProgettoRipassoBanca, dovrà essere gestito
 * in maniera simile al resoconto, quindi ogni visita sarà uguale e
 * seguirà questa struttura, ma invece di fare accumulazione di stringhe
 * per il resoconto, bisogna aggiungere ogni stringa alla lista.
 * INIZIALIZZARE LE DUE LISTE CON VALORE VUOTO, VERRANNO RIEMPITE IN SEUGITO CON DEI METODI.
 * * Requisiti:
 * 1. Crea un costruttore implicito e uno esplicito che accetti e inizializzi tutti questi parametri TRANNE LE DUE LISTE.
 * Il costruttore esplicito dovrà fare tre verifiche:
 * -   Se il peso è 0 o negativo generare un'eccezione.
 * -   Se l'età è 0 o negativa generare un'eccezione.
 * -   Se l'altezza è 0 o negativa generare un'eccezione.
 * 2. Creare getter "standard" di tutte le proprietà String, int e boolean e di qualities
 * 3. Creare getter di visits:
 * -   Versione uno:   se la lista è vuota, generare un'eccezione.
 * Il metodo restituisce solamente le date delle visite o i tipi di visite
 * (oppure un insieme di data + tipo di visita, escludendo il costo),
 * splittando ogni elemento della lista originale in un array di String
 * e prendendo solo gli elementi che ci interessano, creando alla fine
 * un'altra lista che conterrà solamente queste informazioni e restituendola.
 * -   Versione due FACOLTATIVA, da fare alla fine:
 * far inserire una stringa che dice "data" o "tipo visita" e passarla come parametro,
 * valutare con uno switch e fare stessa cosa della prima versione, ma più specifica
 * con solamente una lista di date (sempre String) o tipologie di visita
 * 4. Creare setter:
 * - di ogni proprietà String creare setter che generano eccezione se la stringa è nulla o vuota
 * - di ogni proprietà int creare dei setter che generano eccezione se l'intero inserito è inferiore a 1
 * - NON CREARE DEI SETTER PER LE LISTE, perché verranno creati dei metodi per aggiungere e rimuovere elementi.
 * 5. Creare un metodo getDogSize() (String) -> indicherà la taglia dell'animale:
 * -   Se non è un cane, dare eccezione e dire che non è un cane.
 * -   Se è un cane:
 * - se il peso va fino ai 10kg, la taglia è "Piccola"
 * - se il peso va dai 10 ai 25kg, la taglia è "Media"
 * - se il peso va dai 25 ai 44 kg, la taglia è "Grande"
 * - se il peso supera i 44, la taglia è "Gigante"
 * 6. Creare un metodo getBMI() (double) -> calcolo della massa grassa del cane
 * in base a peso e altezza. Se non è un cane, dare eccezione.
 * Usare lo stesso calcolo che si utilizza per il BMI degli umani.
 * 7. Creare un metodo status() (String) -> va fatta la verifica sulla razza dell'animale.
 * Se non è un cane, generare eccezione. Sfrutta il metodo getBMI() per calcolare
 * lo "status" del cane e restituire sottopeso, normopeso o obeso.
 * 8. Creare un metodo addQuality(String quality) (void) -> verifica in primis che la stringa
 * passata come parametro non sia nulla o vuota, e nel caso in cui lo sia genera eccezione.
 * Aggiunge poi la qualità alla lista.
 * 9. Creare un metodo addVisit(String visit) -> stessa cosa del metodo addQuality.
 * 10. Sovrascrivi il metodo toString() per restituire una stringa formattata bene
 * con i dati dell'animale, con anche le sue qualità e le visite (gestire questa cosa con dei cicli for
 * e stampe fatte bene)
 */
public class Pet {
    // * * Implementa questa classe definendo le seguenti proprietà:
//        * - name (String)
// * - species (String) -> cane, gatto, coniglio ecc
// * - race (String) -> indica la razza dell'animale
//        * - age (int)
// * - weight (double) -> peso
// * - height (double) -> altezza in metri
// * - crossBreed (boolean) -> se true, l'animale è un incrocio tra due o più
//        *                           razze, se false è un animale di razza
// * - qualities (ArrayList<String>) -> indica le qualità, pregi e difetti dell'animale
//        * - visits (ArrayList<String>)
//
    private String name, species, race;
    private int age;
    private double weight, height;
    private boolean crossBreed;
    private ArrayList<String> qualities = new ArrayList<>(), visits = new ArrayList<>();

    public Pet() {
    }

    public Pet(String name, String species, String race, int age, double weight, double height, boolean crossBreed) {
        setName(name);
        setSpecies(species);
        setRace(race);
        setAge(age);
        setWeight(weight);
        setHeight(height);
        this.crossBreed = crossBreed;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isEmpty())
            throw new RuntimeException("Dammi nome con qualcosa dentro");
        this.name = name;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        if (species == null || species.isEmpty())
            throw new RuntimeException("Dammi specie con qualcosa dentro");
        this.species = species;
    }

    public String getRace() {
        return race;
    }

    public void setRace(String race) {
        if (race == null || race.isEmpty())
            throw new RuntimeException("Dammi razza con qualcosa dentro");
        this.race = race;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 1)
            throw new RuntimeException("Dammi eta sensata");

        this.age = age;
    }

    public double getWeight() {


        return weight;
    }

    public void setWeight(double weight) {
        if (weight <= 0)
            throw new RuntimeException("Dammi peso sensato");
        this.weight = weight;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        if (height <= 0)
            throw new RuntimeException("Dammi altezza sensata");
        this.height = height;
    }

    public boolean isCrossBreed() {
        return crossBreed;
    }

    public void setCrossBreed(boolean crossBreed) {
        this.crossBreed = crossBreed;
    }

    public ArrayList<String> getQualities() {
        return qualities;
    }

    /* Versione due FACOLTATIVA, da fare alla fine:
     * far inserire una stringa che dice "data" o "tipo visita" e passarla come parametro,
     * valutare con uno switch e fare stessa cosa della prima versione, ma più specifica
     * con solamente una lista di date (sempre String) o tipologie di visita*/
    public ArrayList<String> getVisits(String tipoDato)
    {
        if (visits.isEmpty())
            throw new RuntimeException("Lista vuota");

        int pos;
        switch (tipoDato)
        {
            case "data"->pos=0;
            case "tipo"->pos=1;
            case "prezzo"->pos=2;
            default -> throw new RuntimeException("Tipo richiesto non valido");
        }

        ArrayList<String> res = new ArrayList<>();
        //2026-04-02 14:47;operazione frattura zampa anteriore destra;70€
        for (String v : visits)
            res.add(v.split(";")[pos]);
        return res;
    }


    public ArrayList<String> getVisits() {
//        if(visits.size()==0)
        if (visits.isEmpty())
            throw new RuntimeException("Lista vuota");

        ArrayList<String> dateVisite = new ArrayList<>();
        //2026-04-02 14:47;operazione frattura zampa anteriore destra;70€
        for (String v : visits)
            dateVisite.add(v.split(";")[0]);
        return dateVisite;
    }

    /*5. Creare un metodo getDogSize() (String) -> indicherà la taglia dell'animale:
     * -   Se non è un cane, dare eccezione e dire che non è un cane.
     * -   Se è un cane:
     * - se il peso va fino ai 10kg, la taglia è "Piccola"
     * - se il peso va dai 10 ai 25kg, la taglia è "Media"
     * - se il peso va dai 25 ai 44 kg, la taglia è "Grande"
     * - se il peso supera i 44, la taglia è "Gigante"
     */
    public String getDogSize() {
        if (!species.equalsIgnoreCase("cane"))
            throw new RuntimeException("Non posso darti taglia cane di qualcosa che non è un cane");

        if (weight <= 10)
            return "Piccola";

        if (weight <= 25)
            return "Media";

        if (weight <= 44)
            return "Grande";

        return "Gigante";
    }

    /*Creare un metodo getBMI() (double) -> calcolo della massa grassa del cane
     * in base a peso e altezza. Se non è un cane, dare eccezione.
     * Usare lo stesso calcolo che si utilizza per il BMI degli umani.*/
    public double getBMI() {
        if (!species.equalsIgnoreCase("cane"))
            throw new RuntimeException("Non posso darti taglia cane di qualcosa che non è un cane");

        return weight / (height * height);
    }

    /* 7. Creare un metodo status() (String) -> va fatta la verifica sulla razza dell'animale.
     * Se non è un cane, generare eccezione. Sfrutta il metodo getBMI() per calcolare
     * lo "status" del cane e restituire sottopeso, normopeso o obeso.*/
    public String status() {
        if (!species.equalsIgnoreCase("cane"))
            throw new RuntimeException("Non posso darti taglia cane di qualcosa che non è un cane");
        if (getBMI() < 19)
            return "Sottopeso";
        if (getBMI() < 24)
            return "Ottimale";
        if (getBMI() < 29)
            return "Sovrappeso";

        return "Obeso";
    }

    public void addQuality(String q) {
        if (q == null || q.isEmpty())
            throw new RuntimeException("Dammi qualità con qualcosa dentro");

        qualities.add(q);
    }

    public void addVisit(String v) {
        if (v == null || v.isEmpty() || v.split(";").length != 3)
            throw new RuntimeException("Dammi visita fatta bene");
        qualities.add(v);
    }

    @Override
    public String toString() {
        String res = "name='" + name + '\'' +
                ", species='" + species + '\'' +
                ", race='" + race + '\'' +
                ", age=" + age +
                ", weight=" + weight +
                ", height=" + height +
                ", crossBreed=" + crossBreed;
        if (!qualities.isEmpty()) {
            res += "Le qualità sono:";
            for (String q : qualities)
                res += "\n" + q;

        }
        if (!visits.isEmpty()) {
            res += "Le visite sono:";
            for (String v : visits)
                res += "\n" + v;
        }

        return res;
    }

    public boolean hasQuality(String quality)
    {
        for(String q: qualities)
            if(q.equalsIgnoreCase(quality))
                return false;

        return false;

    }
}