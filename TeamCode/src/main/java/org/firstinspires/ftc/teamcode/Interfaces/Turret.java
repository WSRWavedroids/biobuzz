package org.firstinspires.ftc.teamcode.Interfaces;

public interface Turret {
    void update();
    void getTargetRotation();
    void getCurrentRotation();
    boolean isLocked(double tolerance);

}
