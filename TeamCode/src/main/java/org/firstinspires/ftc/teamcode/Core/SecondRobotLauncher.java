package org.firstinspires.ftc.teamcode.Core;

import static org.firstinspires.ftc.teamcode.Core.FireMode.*;
import static org.firstinspires.ftc.teamcode.Core.SecondRobotLauncher.LauncherState.*;

import org.firstinspires.ftc.teamcode.Interfaces.Launcher;

public class SecondRobotLauncher implements Launcher {
    private Robot robot;
    enum LauncherState {READY, WAIT_SECOND_FOR_SAFE, REVVING_MOTOR, LAUNCHING}
    private LauncherState currentState = LauncherState.READY;
    private FireMode fireMode = NOT_FIRING;
    private boolean firing = false;
    private double targetSpeed = 0;
    private double timerStartTime = 0;

    private static final double TOLERANCE = 25;
    private static final double LAUNCH_THRESHOLD = 50;
    private static final double LAUNCHER_DONE_TIME_SECONDS = 3;

    public SecondRobotLauncher(Robot robot) {
        this.robot = robot;
    }

    @Override
    public void fire(FireMode mode) {
        fireMode = mode;
    }

    @Override
    public void revMotor() {
        double distanceToCell = robot.firingCalculator.findDistanceToHive();
        setMotorVelocity(findMotorSpeed(distanceToCell));
        robot.backHoodServo.setPosition(findFiringAngle(distanceToCell));
    }

    @Override
    public void cancelFiring() {
        reset();
        currentState = READY;
    }

    @Override
    public boolean isFiring() {
        return false;
    }

    @Override
    public void update() {
        switch (currentState) {
            case READY:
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
                if (Math.abs(robot.frontLauncherWheels.getVelocity() - targetSpeed) <= TOLERANCE) {
                    robot.intake.intake();
                    timerStartTime = robot.runtime.seconds();
                    currentState = LAUNCHING;
                }
                break;
            case LAUNCHING:
                if (robot.frontLauncherWheels.getVelocity() - targetSpeed <= LAUNCH_THRESHOLD) {
                    robot.intake.stop();
                    currentState = REVVING_MOTOR;
                } else if (robot.runtime.seconds() - timerStartTime >= LAUNCHER_DONE_TIME_SECONDS) {
                    reset();
                    currentState = READY;
                }
                break;
        }
        if (isFiring()) {
            robot.uptakeMotor.setPower(1);
        }
        else {
            robot.uptakeMotor.setPower(-1);
        }
    }



    @Override
    public void addTelemetry() {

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
    }

    private double findMotorSpeed(double distance) {
        return 0; // TODO
    }
    private double findFiringAngle(double distance) {
        return 0.5;
    }

    private void reset() {
        robot.intake.stop();
        setMotorVelocity(0);
        firing = false;

    }
}
