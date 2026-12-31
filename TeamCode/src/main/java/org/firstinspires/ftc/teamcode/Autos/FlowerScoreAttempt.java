package org.firstinspires.ftc.teamcode.Autos;

import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static org.firstinspires.ftc.teamcode.Core.Robot.MoveDirection.FORWARD;
import static org.firstinspires.ftc.teamcode.Core.Robot.MoveDirection.RIGHT;

import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Core.AutonomousPLUS;
import org.firstinspires.ftc.teamcode.Core.FireMode;
import org.firstinspires.ftc.teamcode.Core.LegacyAutoTuner;
import org.firstinspires.ftc.teamcode.Core.Robot;

@Autonomous(name = "Flower Side Score")
public class FlowerScoreAttempt extends OpMode {
    private Robot robot;
    private AutonomousPLUS auto;
    private double parkTime = 10;
    private Command fire = Command.build()
            .setStart(() -> robot.launcher.fire(FireMode.FIRE_WHENEVER_SAFE))
            .setDone(() -> !robot.launcher.isFiring());
    private Command testMovement = Command.build()
            .setExecute(() -> LegacyAutoTuner.findNextDistance(auto));
    private Command driveForward = Command.build()
            .setStart(() -> auto.move(FORWARD, 350))
            .setDone(() -> auto.checkMovement());

    private Command park = Command.build()
            .setStart(() -> auto.move(RIGHT, 1200))
            .setDone(() -> auto.checkMovement());

    private Command runAuto = sequential(
            waitMs((30 - parkTime) * 1000),
            fire,
            driveForward,
            park,
            waitMs(500)
    );

    @Override
    public void init() {
        robot = new Robot(hardwareMap, telemetry, this);
        auto = new AutonomousPLUS(robot);
        robot.pedroPathingDriver.setPosition(new Pose(0,0,0));//TODO Set the actual starting position
    }

    @Override
    public void start() {
        auto.speed = 0.25;
        auto.setTolerances(25);
        runAuto.schedule();
    }

    @Override
    public void loop() {
        robot.update();
        if (runAuto.done()) {
            requestOpModeStop();
        }
    }

    @Override
    public void stop() {
        runAuto.cancel();
    }
}
