package io.gitlab.progettoiss.model;

import java.util.Map;

/**
 * La classe {@code Dialogues} rappresenta un contenitore statico per tutti i dialoghi del gioco.
 * Questa classe funge da modello per la gestione di interazioni con la finestra di dialogo e il diario di bordo.
 */
public final class Dialogues {

    /**
     * {@code dialogueTextMap}, mappa immutabile che associa una Stringa (chiave) a un array di String (valore).
     * Contiene tutti i dialoghi della finestra di dialogo
     */
    public static Map<String, String[]> dialogueTextMap = Map.ofEntries(
        // NPC
        Map.entry("npc", new String[]{"................."}),
        Map.entry("jeremy0", new String[]{
            "Benvenuto #, ti starai chiedendo che succede dato che e' tutto silenzioso......",
            "Bhe tocchera' a te risolvere questo mistero, segui i miei indovinelli e prendi nota",
            "Ecco a te un diario di Bordo. Premi [I] per aprirlo.",
            "Ah quasi dimenticavo..."," Ci sono anche degli oggetti nascosti che potrebbero essere importanti",
            "Ora stammi a sentire..."}),

        Map.entry("jeremy1", new String[]{
            "Ecco l'indovinello 1...",
            "Di ogni bimbo e' il sogno, di ogni goloso e' un bisogno.",
            "Dove i sogni dell'infanzia si possono toccare, dove il dolce nasce devi cercare. ",
            "...Buona esplorazione"}),

        Map.entry("jeremy2", new String[]{
            "Hai risolto l'indovinello ed hai trovato la prima foto, complimenti",
            "Sei piu' vicino alla verita'...","Ecco il secondo indovinello...",
            "Dello schermo ti devi ricordare, dove sorgeva il ring devi passare.",
            "Una penna devi trovare e ispezionare, per il re diventare.",
            "...Buona esplorazione."}),

        Map.entry("jeremy3", new String[]{
            "Hai risolto l'indovinello ed hai trovato la seconda foto, complimenti",
            "Sei un passo piu' vicino alla verita'...Ecco il terzo indovinello...",
            "Li' dove la tua vita e' iniziata, con la luce appena sfocata",
            "Li' dove tutto finisce senza fomento, troverai risposta al tuo tormento.",
            "...Buona esplorazione"}),

        Map.entry("jeremy4", new String[]{
            "Complimenti...hai completato tutti gli indovinelli","spero tu sarai pronto......",
            "Adesso e' il momento della verita', ecco la Nebbia Cinerea.","Con questa potrai scoprire la verita'",
            "Cerca dove la tua avventura ha avuto inizio e trova un modo per guardarti dentro.",
            "Addio amico mio..."}),

        Map.entry("jeremy5", new String[]{
            "......"}),

        // OGGETTI DI TRAMA
        Map.entry("foto1", new String[]{
            "AH ho trovato il pezzo che stavo cercando!",
            "Che strano",
            "Sembra rappresentare il pezzo posteriore della mia macchina.",
            "Meglio tornare da Jeremy."}),

        Map.entry("foto2", new String[]{
            "Cosa ci fa qui questa penna?",
            "Aspetta! E' la penna che cercavo!",
            "C'e' uno scompartimento segreto...",
            "Il secondo pezzo della foto!?",
            ".........",
            "Sembrerebbe un muro tutto rotto e insanguinato......",
            "La situazione mi sta cominciando ad inquietare seriamente....",
            "Meglio tornare da Jeremy..."}),

        Map.entry("foto3", new String[]{
            "Ma certo.",
            "Tutto inizia e finisce in un letto d'ospedale.",
            "Ecco l'ultimo pezzo",
            "Gia', l'ultimo pezzo.......",
            "Come temevo.....",
            "L'ultimo pezzo e' il resto della mia macchina.",
            ".........",
            "C'e' una persona dentro?!",
            "....",
            "Sono stanco di questi giochetti da parte di Jeremy",
            "E' ora di finirla.",}),

        // OGGETTI SECONDARI
        Map.entry("paperella", new String[]{"La mia paperalla di gomma preferita, e' il mio portafortuna"}),
        Map.entry("assunzioni", new String[]{"Il registro delle assunzioni dei nuovi dipendenti eh",
            "Speriamo non facciano tagli al personale di lunga data come me e Jeremy."}),
        Map.entry("giornale", new String[]{"Una pagina di giornale strappata",
            "Si riesce a leggere a malapena, ma sembra che stia parlando di un incidente."}),
        Map.entry("cartella", new String[]{"Una cartella clinica",
            "Non si riesce a leggere bene il nome ma c'e' scritto che il paziente e' in coma",
            "Che brutto....",
            "Aveva la mia stessa eta' il paziente quando e' stato ridotto in coma.",}),

        // DIALOGHI FINALE
        Map.entry("bimbo", new String[]{
            "Sei al capolinea eh, ti sei dimenticato di me",
            "Amavo da piccolo passare il tempo alla gelateria degli amici dei nostri genitori",
            "0 pensieri e 0 pene, il mondo era felice e colorato",
            "Invece, col tempo mi hai rinchiuso in baratro sempre piu' buio",
            "E alla fine tocca pure a me salvarti da cio' che hai fatto",
            "Vai avanti e scopri di nuovo te stesso."}),

        Map.entry("ragazzo", new String[]{
            "Amavo la boxe, era la mia piu' grande passione",
            "Quando hanno tolto il ring ero molto triste: Niente piu' incontri in citta' ",
            "Pero' ho continuato, perche' mi faceva stare bene, mi rendeva felice.",
            "Ma la mia vita non finiva alla boxe, anzi era solo una piccola parte di essa",
            "Ho conosciuto tante persone in palestra e a scuola",
            "tra cui il coach e Jeremy il nostro migliore amico",
            "Mi hai reso davvero triste quando ti sei dimenticato di tutto cio' che avevi",
            "Accecandoti da solo con la tua stessa tristezza",
            "Ora va, la Verita' ti attende.... Vedi di non deluderci di nuovo!"}),

        Map.entry("adulto", new String[]{
            "Sei alla fine del tuo viaggio, il piu' importante della tua vita",
            "Hai deluso tutti sai?",
            "Ti sei concentrato solo sulle cose brutte che ti stavano accadendo",
            "Buttando via tutto il bello della tua vita.",
            "Quando ti hanno licenziato per assumere nuove persone",
            "Sei finito in un baratro di disperazione per colpa delle tue spese",
            "bollette imminenti...",
            "l'affito...",
            "E il non poter piu' sostenere economicamente la tua passione per la boxe",
            "Cosi' un giorno, dopo essere stato sfrattato, ti sei ubriacato",
            "Hai preso la macchina e, bhe a questo punto lo dovresti sapere gia'",
            "Tranquillo, non sei morto, sei in coma",
            "Siamo tutti qui per farti capire a cosa hai rinunciato",
            "E per prepararti al tuo imminente risveglio",
            "Al contrario di te molte persone non hanno questa possibilita'",
            "Non ti aspettare che tutto sara' rose e fiori d'ora in poi",
            "ma hai molto per cui vivere",
            "Siamo tutti qui per chiederti di non buttare via tutto questo un' altra volta",
            "Fallo per tutti.",
            ".........",
            "Sei pronto?",
            ".........",
            "Bene, adesso vivi la tua vita #!","Vivila pensando di bruciare come una fiamma rossa e accecante!"}),

        // VARIE
        Map.entry("armadio", new String[]{"Cosa potrei mettermi oggi? Vediamo...", "Questo no, questo non se ne parla...", "TROVATO, tu sei perfetto!"})
    );

    /**
     * {@code dialogueTitleMap}, mappa immutabile che associa una Stringa (chiave) ad una StringA (valore).
     * Contiene tutti i titoli della finestra di dialogo
     */
    public static Map<String, String> dialogueTitleMap = Map.ofEntries(
        // NPC
        Map.entry("npc", "Volto sconosciuto?"),
        Map.entry("jeremy0", "JEREMY"),
        Map.entry("jeremy1", "JEREMY"),
        Map.entry("jeremy2", "JEREMY"),
        Map.entry("jeremy3", "JEREMY"),
        Map.entry("jeremy4", "JEREMY"),
        Map.entry("jeremy5", "JEREMY"),
        Map.entry("bimbo", "INFANZIA"),
        Map.entry("ragazzo", "ADOLESCENZA"),
        Map.entry("adulto", "VERITA'"),

        // OGGETTI
        Map.entry("foto1", "OGGETTO TROVATO!"),
        Map.entry("foto2", "OGGETTO TROVATO!"),
        Map.entry("foto3", "OGGETTO TROVATO!"),
        Map.entry("paperella", "OGGETTO TROVATO!"),
        Map.entry("assunzioni", "OGGETTO TROVATO!"),
        Map.entry("giornale", "OGGETTO TROVATO!"),
        Map.entry("cartella", "OGGETTO TROVATO!"),

        // VARIE
        Map.entry("armadio", "ARMADIO DELL'INDECISIONE")
    );

    /**
     * {@code entryDiarioMap}, mappa immutabile che associa una Stringa (chiave) ad una StringA (valore).
     * Contiene tutte le entry del diario di bordo
     */
    public static Map<String, String> entryDiarioMap = Map.ofEntries(
        Map.entry("0diario", "-Jeremy mi ha consegnato un diario, ma che sta succedendo? Anche la citta' sembra un surrogato della mia..."),
        Map.entry("1foto1", "\n- Ho parlato con Jeremy e questo e' il primo indovinello: Di ogni bimbo e' il sogno, di ogni goloso e' un bisogno.\n " +
            "Dove i sogni dell'infanzia si possono toccare, dove il dolce nasce devi cercare..... Sara' meglio cercare in citta' "),
        Map.entry("2foto1", "Ho trovato la prima foto nel porta coni gelato AH!......sembra sia il pezzo posteriore della mia macchina, chissa' cosa vorra' dire."),
        Map.entry("3foto2", "\n-Jeremy mi ha detto che Il secondo indovinello e': dello schermo ti devi ricordare, dove sorgeva il ring devi passare." +
            "Una penna devi trovare e ispezionare, per il re diventare.\n" +
            "Per lo schermo intendera' sicuramente la mia tv dove guardavo da ragazzo sempre gli incontri di box della palestra cittadina, peccato che abbiano tolto il ring per mettere un Tatami.\n" +
            "Meglio darsi da fare."),
        Map.entry("4foto2", "Ho trovato la seconda foto....., Che inquietudine e' di un muro tutto rotto e insanguinato."),
        Map.entry("5foto3", "\n- Parlando con Jeremy mi ha detto che mi manca l'ultimo pezzo. Il terzo indovinello e': \n" +
            "Li' dove la tua vita a' iniziata, con la luce appena sfocata,\n" +
            "Li' dove tutto finisce senza fomento, troverai risposta al tuo tormento.\n" +
            "Dov'e' che tutto iniza e tutto finisce? Meglio cominciare dove ancora non sono stato."),
        Map.entry("6foto3", "Ho trovato la terza foto....... Tutto insieme rapprensenta la mia macchina incidentata, ma la cosa piu' strana e' che c'e' qualcuno dentro.\n" +
            "Questa storia deve finire"),
        Map.entry("7finale", "\n- Ho la nebbia cinerea (Grande Riferimento), e' il momento della verita', sono pronto, devo cercare dove tutto e' iniziato e guardarmi dentro...")
    );
}
