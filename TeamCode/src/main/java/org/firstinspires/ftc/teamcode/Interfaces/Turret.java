package org.firstinspires.ftc.teamcode.Interfaces;

public interface Turret {
    void update();
    void setTargetPosition();
    boolean isLocked(double tolerance);

}
