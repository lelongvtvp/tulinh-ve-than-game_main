package com.tulinh.game.core;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class GameScreen implements Screen {

    private final GameMain game;
    private OrthographicCamera camera;
    private SpriteBatch batch;

    // Texture test
    private Texture testTexture;
    private float testX;
    private float testY;

    // Kích thước viewport (tạm thời fix cứng)
    private static final float VIEWPORT_WIDTH = 800;
    private static final float VIEWPORT_HEIGHT = 480;

    public GameScreen(GameMain game) {
        this.game = game;

        // Khởi tạo camera
        camera = new OrthographicCamera();
        camera.setToOrtho(false, VIEWPORT_WIDTH, VIEWPORT_HEIGHT);

        // Khởi tạo batch
        batch = new SpriteBatch();

        // Load texture test từ assets/sprites/test.png
        testTexture = new Texture("sprites/test.png");

        // Tính vị trí để vẽ texture ở giữa màn hình
        float texW = testTexture.getWidth();
        float texH = testTexture.getHeight();
        testX = (VIEWPORT_WIDTH - texW) / 2f;
        testY = (VIEWPORT_HEIGHT - texH) / 2f;
    }

    @Override
    public void show() {
        // Có thể để trống, vì ta đã init trong constructor
    }

    @Override
    public void render(float delta) {
        // Xóa màn hình
        Gdx.gl.glClearColor(0f, 0f, 0.2f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        // Cập nhật camera
        camera.update();
        batch.setProjectionMatrix(camera.combined);

        // Vẽ
        batch.begin();
        batch.draw(testTexture, testX, testY);
        batch.end();
    }

    @Override
    public void resize(int width, int height) {
        // Tạm thời chưa xử lý, sau này dùng Viewport cho đẹp
    }

    @Override
    public void pause() { }

    @Override
    public void resume() { }

    @Override
    public void hide() {
        // Gọi khi screen bị thay thế bởi screen khác
    }

    @Override
    public void dispose() {
        // Giải phóng tài nguyên
        batch.dispose();
        testTexture.dispose();
    }
}
