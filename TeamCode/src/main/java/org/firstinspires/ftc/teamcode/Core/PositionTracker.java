package org.firstinspires.ftc.teamcode.Core;

import static com.qualcomm.robotcore.eventloop.opmode.OpMode.blackboard;
import static org.firstinspires.ftc.teamcode.Core.HiveSide.*;
import static org.firstinspires.ftc.teamcode.Core.Robot.Alliance.*;
import static org.firstinspires.ftc.teamcode.Core.Robot.FrontBack.*;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.utils.Angle;

import org.firstinspires.ftc.teamcode.Interfaces.PedroPathingDriver;
import org.firstinspires.ftc.teamcode.pedro.Constants;

public class PositionTracker implements PedroPathingDriver {

    // TODO rework so alliance doesn't matter. Make use of rotational symmetry.

    private Robot robot;
    private Follower follower;
    private Pose currentPose;
    private final Pose DEFAULT_START_POSE = new Pose(72, 72, 0);

    public PositionTracker(Robot robot) {
        this.robot = robot;
        follower = Constants.create(robot.hardwareMap);

        currentPose = (Pose) blackboard.getOrDefault("Pose", DEFAULT_START_POSE);
        follower.setPose(currentPose);
    }

    @Override
    public void start() {

    }

    @Override
    public void runToPosition(Pose pose) {

    }

    @Override
    public void followPath(Path path) {

    }

    @Override
    public void setPosition(Pose pose) {
        follower.setPose(pose);
    } //TODO add to the init of auto's and make a calibration in teleop

    @Override
    public Pose getPosition() {
        return currentPose;
    }

    @Override
    public Path makePathToPose(Pose targetPose) {
        return null;
    }

    @Override
    public HiveSide findValidHiveZone() { // TODO check this
         if (robot.alliance == BLUE) {
            if (currentPose.x() >= 84) {
                if (currentPose.y() < currentPose.x() - 24) {
                    return AUDIENCE;
                } else if (currentPose.y() > -currentPose.x() + 168) {
                    return SCORING;
                } else {
                    return NONE;
                }
            } else {
                if (currentPose.y() < -currentPose.x() + 144) {
                    return AUDIENCE;
                } else if (currentPose.y() > currentPose.x()) {
                    return SCORING;
                } else {
                    return NONE;
                }
            }
        } else { // Alliance is red
            if (currentPose.x() >= 60) {
                if (currentPose.y() < currentPose.x()) {
                    return AUDIENCE;
                } else if (currentPose.y() > -currentPose.x() + 120) {
                    return SCORING;
                } else {
                    return NONE;
                }
            } else {
                if (currentPose.y() < -currentPose.x() + 144) {
                    return AUDIENCE;
                } else if (currentPose.y() > currentPose.x() + 24) {
                    return SCORING;
                } else {
                    return NONE;
                }
            }
        }
    }

    @Override
    public HiveSide findHiveZone() {
        if (currentPose.y() >= 72) return SCORING;
        else return AUDIENCE;
    }

    @Override
    @Deprecated // Means "don't use". New way uses the FiringDetailsCalculator
    public double findDistanceToHive() {
        Pose hivePose;
        if (robot.alliance == BLUE) {
            hivePose = findValidHiveZone().BLUE_POSE;
        } else {
            hivePose = findValidHiveZone().RED_POSE;
        }

        return currentPose.distance(hivePose);
    }

    @Override
    public void update() {
        follower.localizer.update();
        currentPose = follower.pose();

        blackboard.put("Pose", currentPose);
    }

    public void addTelemetry() {
        robot.telemetry.addLine("Position Tracker");
        robot.telemetry.addLine("Current Pose:");
        robot.telemetry.addLine("X: " + Robot.roundToDecimalPoint(currentPose.x(), 0.01) +
                "Y: " + Robot.roundToDecimalPoint(currentPose.y(), 0.01) +
                "Heading (Degrees): " + Robot.roundToDecimalPoint(Math.toDegrees(currentPose.heading()), 0.01)
        );
        robot.telemetry.addData("Distance to Cell", robot.firingCalculator.findDistanceToHive());
        robot.telemetry.addLine();
    }
}
