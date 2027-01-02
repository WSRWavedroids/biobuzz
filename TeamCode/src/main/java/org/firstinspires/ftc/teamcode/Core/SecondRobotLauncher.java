package org.firstinspires.ftc.teamcode.Core;

import static org.firstinspires.ftc.teamcode.Core.FireMode.*;
import static org.firstinspires.ftc.teamcode.Core.SecondRobotLauncher.LauncherState.*;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

import org.firstinspires.ftc.teamcode.Interfaces.Launcher;

public class SecondRobotLauncher implements Launcher {
    private Robot robot;
    enum LauncherState {READY, WAIT_SECOND_FOR_SAFE, REVVING_MOTOR, LAUNCHING, STALL_DETECTED}
    private LauncherState currentState = LauncherState.READY;
    private FireMode fireMode = NOT_FIRING;
    private boolean firing = false;
    private double targetSpeed = 0;
    private double timerStartTime = 0;

    private static final double TOLERANCE = 25;
    private static final double LAUNCH_THRESHOLD = -40;
    private static final double LAUNCHER_DONE_TIME_SECONDS = 1;

    public SecondRobotLauncher(Robot robot) {
        this.robot = robot;
        robot.launcherMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(120, 0, 0, 13.8));
        robot.launcherMotorTwo.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(120, 0, 0, 13.8));
    }

    @Override
    public void fire(FireMode mode) {
        fireMode = mode;
    }

    @Override
    public void revMotor() {
        double distanceToCell = robot.firingCalculator.findDistanceToHive();
        setMotorVelocity(findMotorSpeed(distanceToCell));
        robot.hoodServo.setPosition(findFiringAngle(distanceToCell));
    }

    @Override
    public void cancelFiring() {
        reset();
        currentState = READY;
    }

    @Override
    public boolean isFiring() {
        return firing;
    }

    @Override
    public void update() {
        switch (currentState) {
            case READY:
                robot.uptakeMotor.setVelocity(-250);
                switch (fireMode) {
                    case NOT_FIRING:
                        break;
                    case FIRE_NOW_IF_READY:
                        fireMode = NOT_FIRING;
                        if (isSafeToFire()) {
                            startRevvingMotor();
                        }
                        break;
                    case WAIT_FOR_SECOND_FOR_SAFE:
                        fireMode = NOT_FIRING;
                        timerStartTime = robot.runtime.seconds();
                        currentState = WAIT_SECOND_FOR_SAFE;
                        break;
                    case FIRE_WHENEVER_SAFE:
                        if (isSafeToFire()) {
                            startRevvingMotor();
                            fireMode = NOT_FIRING;
                        }
                        break;
                }
                break;
            case WAIT_SECOND_FOR_SAFE:
                if (isSafeToFire()) {
                    startRevvingMotor();
                } else if (robot.runtime.seconds() - timerStartTime >= 1) {
                    currentState = LauncherState.READY;
                }
                break;
            case REVVING_MOTOR:
                if (Math.abs(robot.launcherMotor.getVelocity() - targetSpeed) <= TOLERANCE) {
                    robot.intake.intake();
                    robot.uptakeMotor.setVelocity(1500);
                    timerStartTime = robot.runtime.seconds();
                    currentState = LAUNCHING;
                }
                break;
            case LAUNCHING:
                if (Math.abs(robot.launcherMotor.getVelocity() - targetSpeed) <= LAUNCH_THRESHOLD) {
                    robot.intake.stop();
                    robot.uptakeMotor.setVelocity(-250);
                    currentState = REVVING_MOTOR;
                } else if (robot.runtime.seconds() - timerStartTime >= LAUNCHER_DONE_TIME_SECONDS) {
                    reset();
                    currentState = READY;
                } else if (Math.abs(robot.uptakeMotor.getVelocity()) <= 100 && robot.runtime.seconds() - timerStartTime >= 0.5) {
                    // This detects if the uptake motor has jammed and unjams it.
                    robot.uptakeMotor.setVelocity(-250);
                    timerStartTime = robot.runtime.seconds();
                    currentState = STALL_DETECTED;
                }
                break;
            case STALL_DETECTED:
                if (robot.runtime.seconds() - timerStartTime >= 0.5) {
                    currentState = REVVING_MOTOR;
                }
                break;
        }
    }



    @Override
    public void addTelemetry() {
        robot.telemetry.addLine("Launcher:");
        robot.telemetry.addData("Launcher Velocity", robot.launcherMotor.getVelocity());
        robot.telemetry.addData("Launcher Velocity", robot.launcherMotorTwo.getVelocity());
        robot.telemetry.addData("Launcher Target Velocity", targetSpeed);
        robot.telemetry.addData("Uptake Velocity", robot.uptakeMotor.getVelocity());
        robot.telemetry.addData("State", currentState);
        robot.telemetry.addLine();
    }

    private boolean isSafeToFire() {
        return true; // TODO
    }

    private void startRevvingMotor() {
        firing = true;

        revMotor();

        timerStartTime = robot.runtime.seconds();
        currentState = LauncherState.REVVING_MOTOR;
    }

    private void setMotorVelocity(double velocity) {
        targetSpeed = velocity;
        robot.launcherMotor.setVelocity(velocity);
        robot.launcherMotorTwo.setVelocity(velocity);
    }

    private double findMotorSpeed(double distance) {
        return 68.48764 * Math.sin(0.236685 * distance - 2.30397) + 770.69946;
    }
    private double findFiringAngle(double distance) {
        return 0.756501 / (1 + Math.pow(Math.E, -(0.0921831 * distance - 0.76824)));
    }

    private void reset() {
        robot.intake.stop();
        setMotorVelocity(0);
        firing = false;

    }
}
