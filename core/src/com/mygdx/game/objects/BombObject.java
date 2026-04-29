package com.mygdx.game.objects;

import com.badlogic.gdx.physics.box2d.World;
import com.mygdx.game.GameSettings;
import com.mygdx.game.GameResources;
import java.util.Random;

public class BombObject extends GameObject {
    public boolean isCollected = false;

    public BombObject(World world) {
        super(
                GameSettings.Bomb_WIDTH / 2f + 40 + new Random().nextInt(GameSettings.SCREEN_WIDTH - 80 - GameSettings.Bomb_WIDTH),
                GameSettings.SCREEN_HEIGHT + GameSettings.Bomb_HEIGHT / 2f,
                GameSettings.Bomb_WIDTH, GameSettings.Bomb_HEIGHT,
                GameResources.HEALTH_PACK_IMG_PATH, GameSettings.CATEGORY_HEALTH_PACK, world
        );
        setLinearVelocity(0, -GameSettings.Bomb_SPEED);
    }

    public boolean isInFrame() {
        return getY() + getHeight() / 2 > 0;
    }
}