package com.tulinh.game.lwjgl3;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.tulinh.game.core.GameMain;

public class DesktopLauncher {
    public static void main (String[] arg) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setTitle("Tứ Linh Vệ Thần");
        config.setWindowedMode(1280, 720);
        config.useVsync(true);

        new Lwjgl3Application(new GameMain(), config);
    }
}
