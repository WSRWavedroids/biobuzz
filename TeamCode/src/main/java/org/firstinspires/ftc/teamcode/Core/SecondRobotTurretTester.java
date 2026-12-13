package org.firstinspires.ftc.teamcode.Core;

import org.firstinspires.ftc.teamcode.Interfaces.Turret;

public class NewBotTurretTester implements Turret {
    private Robot robot;
    public NewBotTurretTester(Robot robot) {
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
}
