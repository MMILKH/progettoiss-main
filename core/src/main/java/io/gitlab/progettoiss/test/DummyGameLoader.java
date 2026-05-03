package io.gitlab.progettoiss.test;
import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessApplicationConfiguration;

/**
 * Classe DummyGameLoader.
 * Carica una simulazione di gioco in modalità headless, utile per test automatizzati
 * senza l'interfaccia grafica.
 */
public class DummyGameLoader {

    /*
     * bootUpDummy() avvia una simulazione di gioco in modalità headless.
     * Crea una configurazione headless e lancia un'applicazione senza interfaccia grafica
     * utilizzando la classe DummyGame.
     */
    public static void bootUpDummy() {
        HeadlessApplicationConfiguration config = new HeadlessApplicationConfiguration();
        new HeadlessApplication(new DummyGame(), config); // Avvia l'applicazione headless
    }

    /*
     * Classe interna DummyGame che implementa ApplicationListener.
     * Tutti i metodi sono vuoti, in quanto non è necessaria l'interazione con la grafica.
     */
    private static class DummyGame implements ApplicationListener {
        @Override
        public void create() {}

        @Override
        public void resize(int width, int height) {}

        @Override
        public void render() {}

        @Override
        public void pause() {}

        @Override
        public void resume() {}

        @Override
        public void dispose() {}
    }
}
