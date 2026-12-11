package ru.mipt.bit.platformer.command;

/** Input port. Keyboard and AI controllers queue actions for TankGame to execute. */
@FunctionalInterface
public interface Command {

    void execute();
}
