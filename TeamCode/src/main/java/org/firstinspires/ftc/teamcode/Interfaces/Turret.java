package org.firstinspires.ftc.teamcode.Interfaces;

public interface Turret {
    enum Mode {ENABLED, LOCKED_FORWARD}
    void update();
    void setMode(Mode mode);

    void addTelemetry();

}
