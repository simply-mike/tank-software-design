package ru.mipt.bit.platformer.setup;

import ru.mipt.bit.platformer.model.Level;

import java.io.IOException;

/** Output port for GameDesktopLauncher. FileLevelSource reads a level and RandomLevelSource generates one. */
public interface LevelSource {
    Level load() throws IOException;
}
