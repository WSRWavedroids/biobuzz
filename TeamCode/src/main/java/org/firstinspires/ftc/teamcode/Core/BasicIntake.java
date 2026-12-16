package org.firstinspires.ftc.teamcode.Core;

import org.firstinspires.ftc.teamcode.Interfaces.Intake;

public class BasicIntake implements Intake {

    private final Robot robot;

    public BasicIntake(Robot robot) {
        this.robot = robot;
    }


    @Override
    public void intake() {
        robot.intakeTransferMotor.setPower(1);

    }

    @Override
    public void outtake() {
        robot.intakeTransferMotor.setPower(-1);
    }
    @Override
    public void stop() {
        robot.intakeTransferMotor.setPower(0);
    }

    @Override
    public void update() {}

    @Override
    public void addTelemetry() {
        robot.telemetry.addLine("Intake:");
        robot.telemetry.addData("Intake Motor Speed", robot.intakeTransferMotor.getVelocity());
        robot.telemetry.addLine();
    }
}
