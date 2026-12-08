package org.firstinspires.ftc.teamcode.Core;

import org.firstinspires.ftc.teamcode.Interfaces.Turret;

public class NewRobotTurret implements Turret {
    private final Robot robot;
    public NewRobotTurret(Robot robot) {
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
    public boolean isLocked() {
        return true;
    }
}
