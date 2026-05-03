package io.gitlab.progettoiss.view;

import com.badlogic.gdx.utils.viewport.ScreenViewport;

/**
 * Factory per la creazione di istanze di {@code ScreenView} basate su un tipo specificato.
 */
public class ScreenViewFactory {

    /**
     * Crea e restituisce un'istanza di {@code ScreenView} in base al tipo specificato.
     *
     * @param viewType il tipo di vista da creare. I valori validi sono:
     *                 <ul>
     *                   <li>"Menu" - restituisce un'istanza di {@code MenuView}</li>
     *                   <li>"NewGame" - restituisce un'istanza di {@code NewGameView}</li>
     *                   <li>"LoadGame" - restituisce un'istanza di {@code LoadGameView}</li>
     *                   <li>"Settings" - restituisce un'istanza di {@code SettingsView}</li>
     *                   <li>"Gameplay" - restituisce un'istanza di {@code GameplayView}</li>
     *                 </ul>
     * @return un'istanza della classe {@code ScreenView} corrispondente al tipo specificato.
     * @throws IllegalArgumentException se il tipo di vista fornito non è riconosciuto.
     */
    public static ScreenView createView(String viewType) {
        switch (viewType) {
            case "Menu":
                return new MenuView(new ScreenViewport());
            case "NewGame":
                return new NewGameView(new ScreenViewport());
            case "LoadGame":
                return new LoadGameView(new ScreenViewport());
            case "Settings":
                return new SettingsView(new ScreenViewport());
            case "Gameplay":
                return new GameplayView(new ScreenViewport());
            default:
                throw new IllegalArgumentException("Tipo di view sconosciuto: " + viewType);
        }
    }
}
