package org.firstinspires.ftc.teamcode.Core;

import org.firstinspires.ftc.teamcode.Interfaces.Intake;

public class SecondRobotIntakeTester implements Intake {
    private Robot robot;
    public SecondRobotIntakeTester(Robot robot) {
        this.robot = robot;
    }
    public static double intakeTransferSpeed = 0;
    @Override
    public void intake() {

    }

    @Override
    public void outtake() {

    }

    @Override
    public void stop() {

    }

    @Override
    public void update() {
    robot.intakeTransferMotor.setPower(intakeTransferSpeed);
    }

    @Override
    public void addTelemetry() {

    }
}
