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
        final double globalAngle = Math.atan2(robotPose.y() - hivePose.y(), robotPose.x() - hivePose.x());
        return globalAngle - robotPose.heading();
    }

    @Override
    public double findDistanceToHive() {
        return robot.pedroPathingDriver.getPosition().distance(getHivePose());
    }

    /**
     *
     * @return The position of the nearest valid cell. If there is no valid cell, returns -1;
     */
    private Pose getHivePose() {
        HiveSide currentHiveZone = robot.pedroPathingDriver.findValidHiveZone();
        if (currentHiveZone == HiveSide.NONE) return -1;
        if (robot.alliance == BLUE) {
            return robot.pedroPathingDriver.findValidHiveZone().BLUE_POSE;
        } else {
            return robot.pedroPathingDriver.findValidHiveZone().RED_POSE;
        }
    }
}
