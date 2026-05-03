package io.gitlab.progettoiss.lwjgl3;

import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import io.gitlab.progettoiss.model.Uroboro;

public class Lwjgl3Launcher {
    public static void main (String[] arg) {
        Graphics.DisplayMode primaryMode = Lwjgl3ApplicationConfiguration.getDisplayMode();
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setResizable(false);
        config.setFullscreenMode(primaryMode);
        new Lwjgl3Application(Uroboro.getInstance(), config);
    }
}
