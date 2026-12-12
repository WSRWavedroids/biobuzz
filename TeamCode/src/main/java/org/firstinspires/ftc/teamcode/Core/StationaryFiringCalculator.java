package org.firstinspires.ftc.teamcode.Core;

import static org.firstinspires.ftc.teamcode.Core.Robot.Alliance.BLUE;

import com.pedropathing.math.Pose;

import org.firstinspires.ftc.teamcode.Interfaces.FiringDetailsCalculator;

public class StationaryFiringCalculator implements FiringDetailsCalculator {
    private final Robot robot;
    public StationaryFiringCalculator(Robot robot) {
        this.robot = robot;
    }

    /**
     * returns the horizontal rotation to aim the turret at the hive (TODO Michael is this deg or rad?)
     * @return
     */
    @Override
    public double findAngleToHive() {
        final Pose robotPose = robot.pedroPathingDriver.getPosition();
        final Pose hivePose = getHivePose();
        final double globalAngle = Math.atan2(robotPose.y() - hivePose.y(), robotPose.x() - hivePose.x());
        return globalAngle - robotPose.heading();
    }

    /**
     * returns the distance to the current alliance's hive
     * @return
     */
    @Override
    public double findDistanceToHive() {
        return robot.pedroPathingDriver.getPosition().distance(getHivePose());
    }

    /**
     * returns the current alliance's hive position
     * @return
     */
    private Pose getHivePose() {
        if (robot.alliance == BLUE) {
            return robot.pedroPathingDriver.findHiveZone().BLUE_POSE;
        } else {
            return robot.pedroPathingDriver.findHiveZone().RED_POSE;
        }
    }
}
