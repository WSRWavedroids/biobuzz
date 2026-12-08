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
    public double currentAngle = 0; //starts facing right, positive angle is counterclockwise
    public double targetAngle = 0;
    @Override
    public void getTargetRotation() {
        /*math*/;
    }
    @Override
    public void getCurrentRotation() {
        currentAngle = 0; //get current turret angle
    }

    @Override
    public boolean isLocked(double tolerance) {
        getCurrentRotation();
        getTargetRotation();
        return Math.abs(currentAngle - targetAngle) < tolerance;
    }

}
