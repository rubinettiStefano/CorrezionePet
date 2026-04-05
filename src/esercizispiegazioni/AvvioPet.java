import esercizispiegazioni.Pet;
import libreria.Console;
import libreria.FileReader;

import java.lang.module.Configuration;

/**
 * Fate attenzione al nome del package e al package in cui è inserita la Console, modificate le prime
 * righe in base al vostro progetto.
 */
void main() {
    int cmd = 0;

    ArrayList<Pet> pets = new ArrayList<>();
    initialize(pets);

    do {
        Console.print("\nInserisci il numero del comando (0 per la lista): ");
        cmd = Console.readInt();

        switch (cmd) {
            case 0 -> help();
            case 1 -> printAnimals(pets);
            case 2 -> printAnimalsOfSpecificRace(pets);
            case 3 -> printAnimalByName(pets);
            case 4 -> insertAnimal(pets);
            case 5 -> removeAnimal(pets);
            case 6 -> addVisit(pets);
            case 7 -> getAnimalsBySize(pets);
            case 8 -> getAnimalsByWeightBetween(pets);
            case 9 -> getAnimalsYoungerThan(pets);
            case 10 -> getPureBreedsAnimals(pets);
            case 11 -> addQuality(pets);
            case 12 -> getAnimalsByQuality(pets);
            case 13 -> printAnimalsOfSpecificSpecies(pets);
            case 14 -> getAnimalVisits(pets); // versione 1 o versione 2, in base a quanto scritto nella classe Pet
            case 15 -> getAnimalsByQualities(pets); // aggiuntivo
            case -1 -> Console.print("Uscita dal programma. Buon lavoro!\n");
            default -> Console.print("Comando non presente. Riprova.\n");
        }

    } while (cmd != -1);
}

/**
 * Inizializza la lista nel main.
 * L'inizializzazione va fatta da un file .txt (pets.txt), quindi bisogna
 * la lista passata come parametro e riempirla,
 * creando un animale prendendolo dal file di testo e aggiungerlo alla lista.
 *
 * @return
 */
void initialize(ArrayList<Pet> pets) {
    FileReader fr = new FileReader("pets.txt");
    ArrayList<String> righe = new ArrayList<>();

    while (fr.hasNextLine())
        righe.add(fr.readString());

    for (String r : righe) {
        String[] splitted = r.split(",");
        Pet p = new Pet(
                splitted[0],
                splitted[1],
                splitted[2],
                Integer.parseInt(splitted[3]),
                Double.parseDouble(splitted[4]),
                Double.parseDouble(splitted[5]),
//                Boolean.parseBoolean(splitted[6])
                splitted[6].equals("true")
        );

        pets.add(p);
    }
}

/**
 * Chiedi all'utente il nome dell'animale che vuole cercare.
 * Cercare nella lista un animale che abbia il nome corrispondente
 * e restituirlo.
 * Se l'animale non è presente, generare un'eccezione.
 *
 * @param pets
 */
private Pet searchAnimalByName(ArrayList<Pet> pets) {

    Console.print("Dammi nome animale");
    String resp = Console.readString();

    for (Pet p : pets)
        if (p.getName().equalsIgnoreCase(resp))
            return p;

    throw new RuntimeException("NON TROVATO");
}

/**
 * Richiamare il metodo searchAnimalByname e stampare il risultato
 *
 * @param pets
 */
private void printAnimalByName(ArrayList<Pet> pets) {
    Console.print(searchAnimalByName(pets));
}

/**
 * Scorri la lista e stampa il toString() degli animali.
 *
 * @param pets
 */
private void printAnimals(ArrayList<Pet> pets) {

    for (Pet p : pets)
        Console.print(p);
}

/**
 * Creare una lista di stringhe e inizializzarla a lista vuota.
 * Richiama il metodo searchAnimalByName, scorrere
 * le sue visite utilizzando il getter scritto nella classe Pet, e stamparle.
 * <p>
 * Per la seconda versione, facoltativa (vedere la classe Pet), chiedere all'utente
 * se vuole stampare solamente le date o la tipologia di visita.
 *
 * @param pets
 */
private void getAnimalVisits(ArrayList<Pet> pets) {

    ArrayList<String> lista = new ArrayList<>();
    Pet p = searchAnimalByName(pets);
    Console.print("Dimmi cosa vuoi stampare");
    String daStampare = Console.readString();
    for (String v : p.getVisits(daStampare))
        Console.print(v);
}

/**
 * Creare una lista di Pet e inizializzarla a lista vuota.
 * Scorrere la lista passata come parametro e aggiungere alla
 * lista iniziale solamente gli animali di razza pura.
 * Stampare il risultato.
 *
 * @param pets
 */
private void getPureBreedsAnimals(ArrayList<Pet> pets) {
    ArrayList<Pet> pureBreeds = new ArrayList<>();

    for (Pet p : pets)
        if (!p.isCrossBreed())
            pureBreeds.add(p);

    Console.print(pureBreeds);

}

/**
 * Chiedere all'utente di inserire un intero che indica il limite
 * di età degli animali. Circondare la richiesta con un ciclo
 * while o do-while e con un try-catch, come fatto per l'esercizio
 * dei Computer.
 * Creare una lista di Pet e inizializzarla a lista vuota.
 * Scorrere la lista passata come parametro e trovare solamente gli
 * animali la cui età è inferiore a quella definita dall'utente, e
 * inserirli nella lista creata in precedenza.
 * Stampare il risultato.
 *
 * @param pets
 */
private void getAnimalsYoungerThan(ArrayList<Pet> pets) {

    Console.print("Dammi età massima");
    int max;
    while (true) {

        try {
            max = Console.readInt();
            break;
        } catch (RuntimeException e) {
            Console.print("Buffone dammi numero");
        }
    }

    ArrayList<Pet> younger = new ArrayList<>();

    for (Pet p : pets)
        if (p.getAge() < max)
            younger.add(p);

    Console.print(younger);

}

/**
 * Chiedere all'utente di inserire due interi che indicano il peso minimo
 * e il peso massimo. Circondare la richiesta con un ciclo
 * while o do-while e con un try-catch, come fatto per l'esercizio
 * dei Computer.
 * Creare una lista di Pet e inizializzarla a lista vuota.
 * Scorrere la lista passata come parametro e trovare solamente gli
 * animali il cui peso è compreso tra i due valori definiti dall'utente, e
 * inserirli nella lista creata in precedenza.
 * Stampare il risultato.
 *
 * @param pets
 */
private void getAnimalsByWeightBetween(ArrayList<Pet> pets) {
    Console.print("Dammi peso minimo");
    double minimo;
    while (true) {

        try {
            minimo = Console.readDouble();
            break;
        } catch (RuntimeException e) {
            Console.print("Buffone dammi numero");
        }
    }

    double massimo;
    while (true) {

        try {
            massimo = Console.readDouble();

            if (massimo <= minimo) {
                Console.print("BUFFONE, IL MASSIMO DEVE ESSERE MAGGIORE DEL MINIMO");
            } else
                break;
        } catch (RuntimeException e) {
            Console.print("Buffone dammi numero");
        }
    }

    ArrayList<Pet> pesoCompreso = new ArrayList<>();

    for (Pet p : pets)
        if (p.getWeight() >= minimo && p.getWeight() <= massimo)
            pesoCompreso.add(p);

    Console.print(pesoCompreso);

}

// Non lo scrivo per ogni metodo, ma da qui in poi ogni volta che c'è una
// richiesta di qualche utente, circondatela con un ciclo e con il try-catch
// come per i metodi precedenti.

/**
 * Chiedere all'utente di inserire una String che indichi la dimensione
 * dell'animale ("Piccola","Media","Grande","Gigante").
 * Creare due liste di Pet e inizializzarle a liste vuote.
 * Scorrere la lista passata come parametro e trovare solamente i cani e
 * aggiungerli a una delle due liste.
 * Scorrere la lista appena riempita, trovare solamente i cani
 * che hanno quella taglia e aggiungerli alla seconda lista creata.
 * Stampare il risultato.
 *
 * @param pets
 */
private void getAnimalsBySize(ArrayList<Pet> pets) {
    Console.print("Dammi taglia, iniziale maiuscola,tutto il resto minuscolo");
    String taglia = Console.readString();

    ArrayList<Pet> cani = new ArrayList<>();

    for (Pet p : pets)
        if (p.getSpecies().equalsIgnoreCase("cane"))
            cani.add(p);

    ArrayList<Pet> tagliaGiusta = new ArrayList<>();

    for (Pet p : cani)
        if (p.getDogSize().equalsIgnoreCase(taglia))
            tagliaGiusta.add(p);

    Console.print(tagliaGiusta);

}

/**
 * Crare un nuovo Pet e inizializzarlo richiamando il metodo getAnimalByName.
 * Chiedere all'utente la data della visita (data e ora, oppure utilizzare la data
 * attuale con LocalDateTime.now(), a vostra scelta), la tipologia di visita e il
 * suo costo, e salvare le risposte in delle variabili.
 * Concatenare le variabili in una stringa seguendo l'ordine esplicitato alle righe
 * 18 e 19 della classe Pet.
 * Richiamare il metodo addVisit dell'oggetto creato in precedenza e passargli
 * la stringa appena creata.
 * Stampare un messaggio di successo con il resoconto.
 *
 * @param pets
 */
private void addVisit(ArrayList<Pet> pets) {
    Pet p = searchAnimalByName(pets);

    Console.print("Dammi data visita, devi mettere in formato yyyy-MM-dd hh:mm");
    String data = Console.readString();
    Console.print("Ora tipologia");
    String tipologia = Console.readString();
    Console.print("Ora prezzo (basta numero, euro lo metto io)");
    double prezzo = Console.readDouble();

    String v = data + ";" + tipologia + ";" + prezzo + "€";

    p.addVisit(v);

    Console.print("BRAVO");
}

/**
 * Creare un nuovo Pet e inizializzarlo richiamando il metodo getAnimalByName.
 * Scorrere la lista passata come parametro e rimuovere l'animale che si è cercato
 * richiamando il metodo .remove() della lista, passandogli come parametro l'oggetto
 * Pet che è stato trovato prima.
 * Stampare in seguito un messaggio.
 *
 * @param pets
 */
private void removeAnimal(ArrayList<Pet> pets) {
    Pet p = searchAnimalByName(pets);
    pets.remove(p);
    Console.print("YEE,È STATO ADOTTATO " + p.getName());
}

/**
 * Chiedere all'utente di inserire i valori per creare un nuovo animale (nome, peso, altezza ecc),
 * creare un nuovo oggetto con quei valori e inserirlo nella lista passata come parametro.
 * Stampare in seguito un messaggio conclusivo.
 *
 * @param pets
 */
private void insertAnimal(ArrayList<Pet> pets) {
    Pet p = new Pet();

    Console.print("Dammi nome");
    while (true) {
        try {
            p.setName(Console.readString());
            break;
        } catch (RuntimeException e) {
            Console.print("RIMETTILO");
        }
    }

    //uguale identico per le altre proprietà


    //una volta messe tutte
    pets.add(p);
    Console.print("MA BRAVISSIMO, ORA è NELLA LISTA");


}

/**
 * Chiedere all'utente di inserire una razza specifica da cercare e salvare la
 * sua risposta in una variabile di tipo String.
 * Inserire questa richiesta in un ciclo while (come fatto per l'esercizio del computer)
 * e in un try-catch, stampando un messaggio di errore qualora la razza non fosse presente
 * all'interno della lista.
 * Crare un ArrayList<Pet> e inizializzarlo a lista vuota.
 * Scorrere la lista passata come parametro e inserire nella lista creata in precedenza
 * solamente gli animali di quella specifica razza.
 *
 * @param pets
 */
private void printAnimalsOfSpecificRace(ArrayList<Pet> pets) {
    Console.print("Dammi razza");
    while (true) {
        String razza = Console.readString();

        ArrayList<Pet> risultato = new ArrayList<>();

        for (Pet p : pets)
            if (p.getRace().equalsIgnoreCase(razza))
                risultato.add(p);

        if (risultato.isEmpty()) {
            Console.print("razza non presente, rimettila");
        } else {
            Console.print(risultato);
            break;
        }
    }
}

/**
 * Chiedere all'utente di inserire una specie specifica da cercare e salvare la
 * sua risposta in una variabile di tipo String.
 * Inserire questa richiesta in un ciclo while (come fatto per l'esercizio del computer)
 * e in un try-catch, stampando un messaggio di errore qualora la specie non fosse presente
 * all'interno della lista.
 * Crare un ArrayList<Pet> e inizializzarlo a lista vuota.
 * Scorrere la lista passata come parametro e inserire nella lista creata in precedenza
 * solamente gli animali di quella specifica specie.
 *
 * @param pets
 */
private void printAnimalsOfSpecificSpecies(ArrayList<Pet> pets) {
    Console.print("Dammi specie");
    while (true) {
        String specie = Console.readString();

        ArrayList<Pet> risultato = new ArrayList<>();

        for (Pet p : pets)
            if (p.getSpecies().equalsIgnoreCase(specie))
                risultato.add(p);

        if (risultato.isEmpty()) {
            Console.print("specie non presente, rimettila");
        } else {
            Console.print(risultato);
            break;
        }
    }

}

/**
 * Chiedere all'utente di inserire una qualità di un animale e salvare la sua risposta
 * in una variabile di tipo String.
 * Creare un ArrayList di Pet e inizializzarla a lista vuota.
 * Scorrere la lista di animali passata come parametro, scorrere le qualità
 * di ogni singolo animale e trovare gli animali che abbiano
 * la qualità richiesta dall'utente.
 * Aggiungere quell'animale all'interno della lista vuota creata in precedenza e stamparla.
 *
 * @param pets
 */
private void getAnimalsByQuality(ArrayList<Pet> pets) {

    String quality = Console.readString();

    ArrayList<Pet> risultato = new ArrayList<>();

//    for (Pet p : pets)
//        for(String q: p.getQualities())
//            if(q.equalsIgnoreCase(quality))
//                risultato.add(p);

    for (Pet p : pets)
        if (p.hasQuality(quality))
            risultato.add(p);

    Console.print(risultato);
}

/**
 * Come l'esercizio precedente, ma un po' più complesso:
 * Creare una variabile di tipo String e inizializzarla a stringa vuota.
 * Con un ciclo do-while e try-catch, chiedere all'utente la qualità da inserire
 * e concatenare la sua risposta alla stringa creata in precedenza, separata da uno spazio.
 * Continuare a far inserire qualità finché non vorrà interrompere.
 * Splittare la stringa in base allo spazio e scorrere la lista passata come parametro.
 * All'interno di questo for, scorrere l'array appena creato e verificare che ci siano
 * tutte le qualità che l'utente cerca.
 * Se non è presente alcun animale con tutte quelle qualità, stampare un messaggio di errore,
 * altrimenti stampare il risultato.
 * <p>
 * AGGIUNTIVO: Se non è presente alcun animale con tutte quelle qualità,
 * verificare che ne esista qualcuno con ALMENO UN PAIO di esse
 * (utilizzare un contatore per verificare quante siano presenti) e aggiungerlo alla lista.
 *
 * @param pets
 */

private void getAnimalsByQualities(ArrayList<Pet> pets)
{

    Console.print("Inserisci le qualità, dopo averne inserita una premi invio e continua così, se premi invio senza inserire niente allora confermi le qualità fino a quel momento");

    String response ="";
    String qualitiesString ="";
    do {
        response = Console.readString();
        qualitiesString+=response+" ";


    }while (!response.isBlank());

    String[] qualities = qualitiesString.split(" ");

    ArrayList<Pet> risultato = new ArrayList<>();

    for(Pet p:pets)
    {
        int qualityCounter=0;
        for(String q:p.getQualities())
            for(String qu : qualities)
                if(q.equalsIgnoreCase(qu))
                    qualityCounter++;

        //questo per controllare che tutte le qualità fossero presenti
        //if(qualityCounter==qualities.length)
        if(qualityCounter>=2)
            risultato.add(p);
    }
}

/**
 * Creare un animale inizializzandolo con il metodo searchAnimalByName.
 * Chiedere all'utente di inserire una qualità dell'animale e salvare il risultato
 * in una stringa.
 * Aggiungere la stringa appena creata alla lista di qualità dell'animale, e stampare
 * un messaggio finale.
 *
 * @param pets
 */
private void addQuality(ArrayList<Pet> pets) {

    Pet p = searchAnimalByName(pets);

    Console.print("dammi qualita");
    String quality = Console.readString();

    p.addQuality(quality);

    Console.print("BRAVO");
}

void help() {
    String commands = """
            =================== MENU ESERCIZI ===================
            -1 - Termina programma
             0 - HELP (Mostra questo menu)
             1 - Stampa gli animali presenti
             2 - Stampa gli animali appartenenti a una razza specifica
             3 - Trova e stampa un animale in base al suo nome
             4 - Inserisci un animale nella lista
             5 - Rimuovi un animale dalla lista
             6 - Aggiungi visita veterinaria a un animale
             7 - Trova animali di una specifica taglia
             8 - Trova animali con il peso compreso tra due valori
             9 - Trova animali più giovani di una data età
            10 - Trova animali di razza pura
            11 - Aggiungi qualità a un dato animale
            12 - Trova animali in base a una qualità
            13 - Stampa animali di una specie specifica
            14 - Stampa visite di un determinato animale
            15 - Trova animali in base a determinate qualità
            =====================================================
            """;
    Console.print(commands);
}