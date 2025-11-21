package com.tulinh.game.core;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class GameScreen implements Screen {

    private final GameMain game;
    private OrthographicCamera camera;
    private SpriteBatch batch;

    public GameScreen(GameMain game) {
        this.game = game;

        // Tạm thời fix size, sau này có thể dùng config
        camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 480);

        batch = new SpriteBatch();

        // TODO: sau này load Player, map, asset... tại đây
    }

    @Override
    public void show() {
        // Gọi khi screen này được set lần đầu

    }

    @Override
    public void render(float delta) {
        // Xóa màn hình với background màu xanh đậm
        Gdx.gl.glClearColor(0f, 0f, 0.2f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();
        // TODO: vẽ Player, map, HUD sau này
        batch.end();
    }

    @Override
    public void resize(int width, int height) {
        // Tạm thời bỏ trống, sau này xử lý viewport
    }

    @Override
    public void pause() { }

    @Override
    public void resume() { }

    @Override
    public void hide() {
        // Gọi khi screen này bị thay bởi screen khác
    }

    @Override
    public void dispose() {
        // Giải phóng tài nguyên
        batch.dispose();
    }
}
