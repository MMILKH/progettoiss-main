package io.gitlab.progettoiss.controller;

import io.gitlab.progettoiss.model.Uroboro;

/**
 * La classe {@code Utils} contiene funzioni utilitarie.
 * Classe final con metodi static.
 */
public final class Utils {

    /**
     * Sostituisce il simbolo "#" in una stringa con il nome salvato nello Slot della partita (che coincide con il nome del giocatore).
     *
     * @param game L'oggetto di tipo {@link Uroboro} che contiene il gestore dei salvataggi.
     * @param string La stringa in cui verrà effettuata la sostituzione.
     * @return La nuova stringa con la sostituzione.
     */
    public static String replaceNome(Uroboro game, String string) {
        return string.replace("#", game.saveManager.getName());
    }
}
