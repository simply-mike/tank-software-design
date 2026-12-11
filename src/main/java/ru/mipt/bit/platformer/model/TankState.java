package ru.mipt.bit.platformer.model;

/** Domain state that controls movement speed and shooting */
public interface TankState {

    /** A constant, positive, finite multiplier relative to normal movement speed. */
    double movementSpeedFactor();

    default void shoot(Runnable fire) {
        fire.run();
    }

    static TankState forHealth(int health, int initialHealth) {
        if (initialHealth == 0 || 100L * health < 15L * initialHealth) {
            return new HeavyState();
        }
        if (100L * health <= 70L * initialHealth) {
            return new MediumState();
        }
        return new LightState();
    }
}
