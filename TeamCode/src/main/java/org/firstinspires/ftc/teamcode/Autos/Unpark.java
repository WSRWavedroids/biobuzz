package org.firstinspires.ftc.teamcode.Autos;

import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static org.firstinspires.ftc.teamcode.Core.Robot.MoveDirection.BACKWARD;
import static org.firstinspires.ftc.teamcode.Core.Robot.MoveDirection.FORWARD;
import static org.firstinspires.ftc.teamcode.Core.Robot.MoveDirection.LEFT;
import static org.firstinspires.ftc.teamcode.Core.Robot.MoveDirection.RIGHT;
import static org.firstinspires.ftc.teamcode.Core.Robot.MoveDirection.TURN_LEFT;
import static org.firstinspires.ftc.teamcode.Core.Robot.MoveDirection.TURN_RIGHT;

import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Core.AutonomousPLUS;
import org.firstinspires.ftc.teamcode.Core.FireMode;
import org.firstinspires.ftc.teamcode.Core.LegacyAutoTuner;
import org.firstinspires.ftc.teamcode.Core.Robot;

@Autonomous(name = "Flower Side Unpark")
public class Unpark extends OpMode {
    private Robot robot;
    private AutonomousPLUS auto;
    private Command testMovement = Command.build()
            .setExecute(() -> LegacyAutoTuner.findNextDistance(auto));
    private Command park = Command.build()
            .setStart(() -> auto.move(FORWARD, 250))
            .setDone(() -> auto.checkMovement());

    private Command runAuto = sequential(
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
