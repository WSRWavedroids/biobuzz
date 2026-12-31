package org.firstinspires.ftc.teamcode.Interfaces;

import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;


import org.firstinspires.ftc.teamcode.Core.HiveSide;
import org.firstinspires.ftc.teamcode.Core.Robot;

public interface PedroPathingDriver {
    void start();
    /**
    * @return Robot goes to a given pose
     */
    void runToPosition(Pose pose);
    /**
     * @return Robot follows a given path
     */
    void followPath(Path path);
    /**
     * @return Robots current pose
     */
    void setPosition(Pose pose);
    /**
     * @return Sets robots pose
     */
    Pose getPosition();
    /**
     * @return Creates a path to a pose.
     */
    Path makePathToPose(Pose targetPose);
    /**
     * @return The cell that the robot is in position to fire into. Else, NONE.
     */
    HiveSide findValidHiveZone();
    /**
     * @return The Hive zone the robot is in.
     */
    HiveSide findHiveZone();
    /**
     * @return Finds distance to the closest hive on your alliance.
     */
    double findDistanceToHive();

    void update();

    void addTelemetry();

}
