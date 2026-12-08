package org.firstinspires.ftc.teamcode.Core.PuppetClasses;

import org.firstinspires.ftc.teamcode.Core.Robot;
import org.firstinspires.ftc.teamcode.Interfaces.Turret;

public class PuppetTurret implements Turret {
    private final Robot robot;
    public PuppetTurret(Robot robot) {
        this.robot = robot;
    }

    @Override
    public void update() {

    }

    @Override
    public void getTargetRotation() {

    }

    @Override
    public void getCurrentRotation() {

    }

    @Override
    public boolean isLocked(double tolerance) {
        return false;
    }
}
