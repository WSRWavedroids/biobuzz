package org.firstinspires.ftc.teamcode.Core;

import org.firstinspires.ftc.teamcode.Interfaces.Turret;

public class RobotTurret implements Turret {
    private final Robot robot;
    public RobotTurret(Robot robot) {
        this.robot = robot;
    }

    @Override
    public void update() {
        //update turret position
        //update launcher speed
    }
    public double currentAngle, targetAngle = 0; //starts facing right, positive angle is counterclockwise
    public double currentSpeed, targetSpeed = 0; //launcher motor speed
    public boolean isTurretStationary = false;

    @Override
    public void setTargetPosition() {
        //call TurretPositioner class' functions
    }

    @Override
    public boolean isLocked(double tolerance) {
        setTargetPosition();
        return Math.abs(currentAngle - targetAngle) < tolerance;
    } //currentAngle can be replaced by actual servo output

}
