package org.firstinspires.ftc.teamcode.Interfaces;

import org.firstinspires.ftc.teamcode.Core.FireMode;

public interface Launcher {
    void fire(FireMode mode);

    /**
     * Revs the motor and sets the launcher angle
     */
    void revMotor();
    void cancelFiring();

    boolean isFiring();

    void update();

    void addTelemetry();
}
