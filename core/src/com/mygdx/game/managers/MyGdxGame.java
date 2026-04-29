package com.mygdx.game.managers;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;
import com.mygdx.game.AudioManager;
import com.mygdx.game.GameSettings;
import com.mygdx.game.MenuScreen;

public class MyGdxGame extends Game {
	public SpriteBatch batch;
	public OrthographicCamera camera;
	public World world;
	public BitmapFont font;
	public AudioManager audioManager;
	private float accumulator = 0;

	@Override
	public void create() {
		batch = new SpriteBatch();
		camera = new OrthographicCamera();
		camera.setToOrtho(false, GameSettings.SCREEN_WIDTH, GameSettings.SCREEN_HEIGHT);
		world = new World(new Vector2(0, 0), true);
		font = new BitmapFont();
		font.getData().setScale(2f);
		audioManager = new AudioManager();
		setScreen(new MenuScreen(this));
	}

	public void stepWorld() {
		accumulator += Gdx.graphics.getDeltaTime();
		while (accumulator >= GameSettings.STEP_TIME) {
			world.step(GameSettings.STEP_TIME, 6, 2);
			accumulator -= GameSettings.STEP_TIME;
		}
	}

	@Override
	public void dispose() {
		batch.dispose();
		world.dispose();
		font.dispose();
		audioManager.dispose();
	}
}