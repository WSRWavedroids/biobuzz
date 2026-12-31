package org.firstinspires.ftc.teamcode.Autos;

import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.lazy;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;

import static org.firstinspires.ftc.teamcode.Core.Robot.MoveDirection.*;

import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.Core.AutonomousPLUS;
import org.firstinspires.ftc.teamcode.Core.FireMode;
import org.firstinspires.ftc.teamcode.Core.LegacyAutoTuner;
import org.firstinspires.ftc.teamcode.Core.Robot;

@Autonomous(name = "Garden Side Auto")
public class GardenAuto extends OpMode {
    private Robot robot;
    private AutonomousPLUS auto;
    private Command testMovement = Command.build()
            .setExecute(() -> LegacyAutoTuner.findNextDistance(auto));

    private Command fire = Command.build()
                .setStart(() -> robot.launcher.fire(FireMode.FIRE_WHENEVER_SAFE))
                .setDone(() -> !robot.launcher.isFiring());

    private Command movefromWall = Command.build()
            .setStart(() -> auto.move(FORWARD, 300))
            .setDone(() -> auto.checkMovement());

    private Command turnAroundOne = Command.build()
            .setStart(() -> auto.move(TURN_RIGHT, 900))
            .setDone(() -> auto.checkMovement());

    private Command strafeOverToGarden = Command.build()
            .setStart(() -> auto.move(RIGHT, 1200))
            .setDone(() -> auto.checkMovement());

    private Command intake = instant(() -> robot.intake.intake());

    private Command grabFromGarden = Command.build()
            .setStart(() -> auto.move(FORWARD, 140))
            .setDone(() -> auto.checkMovement());

    private Command retreatFromGarden = Command.build()
            .setStart(() -> auto.move(BACKWARD, 140))
            .setDone(() -> auto.checkMovement());

    private Command stopIntake = instant(() -> robot.intake.stop());

    private Command strafeLeftTowardsFiringPosition = Command.build()
            .setStart(() -> auto.move(LEFT, 1200))
            .setDone(() -> auto.checkMovement());

    private Command turnAroundToFire = Command.build()
            .setStart(() -> auto.move(TURN_LEFT, 900))
            .setDone(() -> auto.checkMovement());

    private Command backIntoFiringPosition = Command.build()
            .setStart(() -> auto.move(BACKWARD, 250)) // was 300 for full wall. This is to not let balls miss align.
            .setDone(() -> auto.checkMovement());

    private Command strafeToGoPark = Command.build()
            .setStart(() -> auto.move(LEFT, 1000))
            .setDone(() -> auto.checkMovement());

    private Command park = Command.build()
            .setStart(() -> auto.move(FORWARD, 1600))
            .setDone(() -> auto.checkMovement());


    private Command runAuto = sequential(
            fire,
            movefromWall,
            turnAroundOne,
            strafeOverToGarden,
            intake,
            grabFromGarden,
            waitMs(500),
            stopIntake,
            retreatFromGarden,
            strafeLeftTowardsFiringPosition,
            turnAroundToFire,
            backIntoFiringPosition,
            fire,
            movefromWall,
            strafeToGoPark,
            park,
            waitMs(1000)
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
