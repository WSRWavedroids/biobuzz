package org.firstinspires.ftc.teamcode.Core;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

import org.firstinspires.ftc.teamcode.Interfaces.Launcher;

@Configurable
public class SecondRobotLauncherTester implements Launcher {
    private Robot robot;
    private final int TICKS_PER_ROTATION = 28;


    public SecondRobotLauncherTester(Robot robot) {
        this.robot = robot;
    }
    public static double launcherSpeed = 0, p = 120, i = 0, d = 0, f = 13.8;
    public static boolean isFiring;
    public static double hoodPosition = 0;
    public static boolean stopLauncher = false;
    public static int uptakeSpeed = 0;

    @Override
    public void fire(FireMode mode) {

    }

    @Override
    public void revMotor() {

    }

    @Override
    public void cancelFiring() {

    }

    @Override
    public boolean isFiring() {
        return isFiring;
    }

    @Override
    public void update() {
        robot.launcherMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(p, i, d, f));
        robot.launcherMotorTwo.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(p, i, d, f));

        if (stopLauncher) {
            robot.launcherMotor.setVelocity(0);
            robot.launcherMotorTwo.setVelocity(0);
        } else {
            robot.launcherMotor.setVelocity(launcherSpeed);
            robot.launcherMotorTwo.setVelocity(launcherSpeed
            );
        }

        robot.uptakeMotor.setVelocity(uptakeSpeed);

        robot.hoodServo.setPosition(hoodPosition);

        Robot.panelsTelemetry.addData("Launcher Target", launcherSpeed);
        Robot.panelsTelemetry.addData("Launcher Velocity", robot.launcherMotor.getVelocity());
    }

    @Override
    public void addTelemetry() {

    }
}
