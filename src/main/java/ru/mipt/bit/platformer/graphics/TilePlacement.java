package ru.mipt.bit.platformer.graphics;

import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;

/** Views use this graphics contract to place sprites and health bars. FieldGraphics implements it. */
public interface TilePlacement {

    void placeAtTileCenter(Rectangle rectangle, GridPoint2 coordinates);

    void placeBetweenTileCenters(Rectangle rectangle, GridPoint2 from,
                                 GridPoint2 to, float progress);
}
