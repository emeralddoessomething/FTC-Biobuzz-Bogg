package org.firstinspires.ftc.teamcode.Commands;

public interface Command {
    void start();

    boolean update();

    default void cancel() {}
}
