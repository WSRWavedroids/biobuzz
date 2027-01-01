package org.firstinspires.ftc.teamcode.Core;

import static org.firstinspires.ftc.teamcode.Core.Robot.Alliance.BLUE;

import com.pedropathing.math.Pose;

import org.firstinspires.ftc.teamcode.Interfaces.FiringDetailsCalculator;

public class StationaryFiringCalculator implements FiringDetailsCalculator {
    private final Robot robot;
    public StationaryFiringCalculator(Robot robot) {
        this.robot = robot;
    }

    @Override
    public double findAngleToHive() {
        final Pose robotPose = robot.pedroPathingDriver.getPosition();
        final Pose hivePose = getHivePose();
        final double globalAngle = Math.atan2(hivePose.y() - robotPose.y(), hivePose.x() - robotPose.x());
        return globalAngle; //- robotPose.heading();
    }

    @Override
    public double findDistanceToHive() {
        return robot.pedroPathingDriver.getPosition().distance(getHivePose());
    }

    /**
     *
     * @return The position of the nearest cell.
     */
    // TODO rework this so that it doesn't matter what alliance we're on (rotational symmetry)
    private Pose getHivePose() {
        HiveSide currentHiveZone = robot.pedroPathingDriver.findHiveZone();
        if (robot.alliance == BLUE) {
            return currentHiveZone.BLUE_POSE;
        } else {
            return currentHiveZone.RED_POSE;
        }
    }
}
