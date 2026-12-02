package ru.mipt.bit.platformer.model;

/**
 * Output port. Level reports existing objects on subscription, then additions and removals.
 * LevelGraphics uses these events to update its views.
 */
public interface LevelListener {

    void objectAdded(LevelObject object);

    void objectRemoved(LevelObject object);
}
