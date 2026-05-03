package io.gitlab.progettoiss.model;

import io.gitlab.progettoiss.model.entities.Item;

import java.util.Map;

/**
 * La classe {@code Items} rappresenta un contenitore statico per tutti gli {@link Item}.
 * Questa classe funge da modello per la gestione di una collezione di oggetti di tipo {@code Item}.
 */
public final class Items {

    /**
     * {@code itemMap}, mappa immutabile che associa una Stringa (chiave) a un Item {@link Item}.
     * Contiene tutti gli Item del gioco
     */
    public static Map<String, Item> itemMap = Map.of(
        "diario", new Item("diario", "Diario di Bordo"),
        "foto1", new Item("foto1", "Foto 1"),
        "foto2", new Item("foto2", "Foto 2"),
        "foto3", new Item("foto3", "Foto 3"),
        "nebbia", new Item("nebbia", "Nebbia Cinerea"),
        "paperella", new Item("paperella", "Paperella di Gomma"),
        "giornale", new Item("giornale", "Pagina di Giornale"),
        "assunzioni", new Item("assunzioni", "Registro Assunzioni"),
        "cartella", new Item("cartella", "Cartella Clinica"));
}
