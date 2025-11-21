package com.tulinh.game.core;

import com.badlogic.gdx.Game;

public class GameMain extends Game {

    @Override
    public void create() {
        // Khởi tạo màn chơi đầu tiên
        setScreen(new GameScreen(this));
    }

    @Override
    public void dispose() {
        // Đảm bảo dispose screen hiện tại
        if (getScreen() != null) {
            getScreen().dispose();
        }
        super.dispose();
    }
}
