package org.firstinspires.ftc.teamcode.Core;

import com.bylazar.configurables.annotations.Configurable;

import org.firstinspires.ftc.teamcode.Interfaces.Turret;

@Configurable
public class SecondRobotTurretTester implements Turret {
    private Robot robot;
    public SecondRobotTurretTester(Robot robot) {
        this.robot = robot;
    }
    public static double turretPosition = 0.5;
    @Override
    public void update() {
        robot.turretServo.setPosition(turretPosition);
    }

    @Override
    public void setMode(Mode mode) {

    }

    @Override
    public void addTelemetry() {

    }
}
