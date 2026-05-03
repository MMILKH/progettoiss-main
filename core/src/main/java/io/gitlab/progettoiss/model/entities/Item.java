package io.gitlab.progettoiss.model.entities;

/**
 * La classe {@code Item} descrive la struttura di un Item nel sistema.
 * È un modello che utilizza un id ed un nome.
 */
public class Item {
    private String id;
    private String nome;

    /**
     * Costruisce un oggetto {@code Item} con il dato id e nome.
     *
     * @param id Il identificativo univoco dell'item.
     * @param nome Il nome dell'item.
     */
    public Item(String id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public String getId() { return id; }
    public String getNome() { return nome; }
}
