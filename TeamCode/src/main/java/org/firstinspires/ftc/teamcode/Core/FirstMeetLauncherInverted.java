package org.firstinspires.ftc.teamcode.Core;

import static org.firstinspires.ftc.teamcode.Core.FireMode.NOT_FIRING;
import static org.firstinspires.ftc.teamcode.Core.FirstMeetLauncherInverted.LauncherState.*;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

import org.firstinspires.ftc.teamcode.Interfaces.Launcher;

public class FirstMeetLauncherInverted implements Launcher {
    private final Robot robot;
    //private final ezPID front, back;
    enum LauncherState {
        STANDBY, WAIT_SECOND_FOR_SAFE, REV_MOTOR, LIFT, ADJUST_FOR_NECTAR, RESET
    }
    private LauncherState currentState = STANDBY;
    private boolean firing = false;
    private double timerStartTime = 0;
    private FireMode fireMode = NOT_FIRING;
    private double frontTargetSpeed, backTargetSpeed = 0;

    private final int TICKS_PER_ROTATION = 28;
    private final double p = 600;
    private final double i = 0;
    private final double d = 0.0;
    private final double f = 25;
    private final double KNEECAP = 1;
    private final double TOLERANCE = 20;


    private static final double NECTAR_FIRE_TIME = 1;
    private static final double POLLEN_FIRE_TIME = 1;

    /**
     * When we fire pollen, "0 degrees" is no longer straight up. This number is the offset, in
     * degrees, required to find the temporary relative zero.
     */
    private static final double DEGREES_OFFSET_WHILE_POLLEN = 0; //TODO

    public FirstMeetLauncherInverted(Robot robot) {
        this.robot = robot;
//        front = new ezPID(robot.frontLauncherWheels, TICKS_PER_ROTATION, p, i, d, f, KNEECAP, TOLERANCE, ezPID.movementType.SPEED);
//        back = new ezPID(robot.launcherMotor, TICKS_PER_ROTATION, p, i, d, f, KNEECAP, TOLERANCE, ezPID.movementType.SPEED);
        robot.frontLauncherWheels.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(p, i, d, f));
        robot.launcherMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(p, i, d, f));
    }

    @Override
    public void fire(FireMode mode) {
        fireMode = mode;
    }

    @Override
    public void revMotor() {

    }

    @Override
    public void cancelFiring() {

    }

    @Override
    public boolean isFiring() {
        return firing;
    }

    @Override
    public void update() {
        switch (currentState) {
            case STANDBY:
                switch (fireMode) {
                    case NOT_FIRING:
                        break;
                    case FIRE_NOW_IF_READY:
                        fireMode = NOT_FIRING;
                        if (isSafeToFire()) {
                            startRevvingMotors();
                        }
                        break;
                    case WAIT_FOR_SECOND_FOR_SAFE:
                        fireMode = NOT_FIRING;
                        timerStartTime = robot.runtime.seconds();
                        currentState = WAIT_SECOND_FOR_SAFE;
                        break;
                    case FIRE_WHENEVER_SAFE:
                        if (isSafeToFire()) {
                            startRevvingMotors();
                            fireMode = NOT_FIRING;
                        }
                        break;
                }
                break;
            case WAIT_SECOND_FOR_SAFE:
                if (isSafeToFire()) {
                    startRevvingMotors();
                } else if (robot.runtime.seconds() - timerStartTime >= 1) {
                    currentState = STANDBY;
                }
                break;
            case REV_MOTOR:
                if (Math.abs(robot.frontLauncherWheels.getVelocity() - frontTargetSpeed) <= TOLERANCE && Math.abs(robot.launcherMotor.getVelocity() - backTargetSpeed) <= TOLERANCE) {
                    lift();
                }
                break;
            case LIFT:
                if (robot.runtime.seconds() - timerStartTime >= NECTAR_FIRE_TIME) {
                    //adjustForNectar();
                    currentState = RESET;
                }
                break;
            case ADJUST_FOR_NECTAR:
                if (robot.runtime.seconds() - timerStartTime >= POLLEN_FIRE_TIME) {
                    currentState = RESET;
                }
                break;
            case RESET:
                robot.flipperLift.setPosition(0.825);

                robot.leftLauncherServo.setPosition(0.5);
                robot.rightLauncherServo.setPosition(0.5);

                robot.frontHoodServo.setPosition(1);
                robot.backHoodServo.setPosition(1);

                frontTargetSpeed = 100;
                backTargetSpeed = 0;
                robot.frontLauncherWheels.setVelocity(100);
                robot.launcherMotor.setVelocity(0);

                currentState = STANDBY;
                firing = false;
                break;
        }
    }

    @Override
    public void addTelemetry() {
        robot.telemetry.addLine("Launcher:");
        robot.telemetry.addData("Launcher State", currentState);
        robot.telemetry.addData("Firing", firing);
        robot.telemetry.addData("Front Wheel Velocity", robot.frontLauncherWheels.getVelocity());
        robot.telemetry.addData("Front Wheel Target Velocity", frontTargetSpeed);
        robot.telemetry.addData("Back Wheel Velocity", robot.launcherMotor.getVelocity());
        robot.telemetry.addData("Back Wheel Target Velocity", backTargetSpeed);
        robot.telemetry.addLine();
    }

    private void startRevvingMotors() {
        firing = true;

        frontTargetSpeed = findFrontMotorSpeed();
        backTargetSpeed = findBackMotorSpeed();

        robot.frontLauncherWheels.setVelocity(frontTargetSpeed);
        robot.launcherMotor.setVelocity(backTargetSpeed);

        robot.leftLauncherServo.setPosition(0);
        robot.rightLauncherServo.setPosition(1);

        robot.frontHoodServo.setPosition(findFrontHoodPollenPosition());
        robot.backHoodServo.setPosition(findBackHoodPollenPosition());

        timerStartTime = robot.runtime.seconds();
        currentState = REV_MOTOR;
    }


    private void lift() {
        robot.flipperLift.setPosition(0);
        timerStartTime = robot.runtime.seconds();
        currentState = LIFT;
    }

    private void adjustForNectar() {
        robot.leftLauncherServo.setPosition(0.5);
        robot.rightLauncherServo.setPosition(0.5);

        robot.frontHoodServo.setPosition(findFrontHoodPollenPosition());
        robot.backHoodServo.setPosition(findBackHoodPollenPosition());

        timerStartTime = robot.runtime.seconds();
        currentState = ADJUST_FOR_NECTAR;
    }

    private boolean isSafeToFire() {
        return true;
    }

    private double findFrontMotorSpeed() {
        return 700;
    }

    private double findBackMotorSpeed() {
        return 700;
    }

    private double findFrontHoodNectarPosition() {return 1;}
    private double findBackHoodNectarPosition() {
        return 0.8;
    }

    private double findFrontHoodPollenPosition() {return 1;}
    private double findBackHoodPollenPosition() {
        return angleToServoPosition(
            findHoodAngle(0) + DEGREES_OFFSET_WHILE_POLLEN
        );
    }


    private static final double TUNED_SERVO_UNITS = 0.5;
    private static final double TUNED_DEGREES = 60;
    private double angleToServoPosition(double angleDegreesFromVertical) {
        return (TUNED_DEGREES - angleDegreesFromVertical) * TUNED_SERVO_UNITS / TUNED_DEGREES;
    }

    private double findHoodAngle(double distance) {
        return 60;
    }
}
