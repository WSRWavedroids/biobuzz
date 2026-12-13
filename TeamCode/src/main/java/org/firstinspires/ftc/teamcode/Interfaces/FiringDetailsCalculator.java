package org.firstinspires.ftc.teamcode.Interfaces;

public interface FiringDetailsCalculator {
    /**
     * Uses the current position of the robot and its current hive zone to find the angle between
     * the robot and the goal.
     * @return The horizontal rotation between the turret and the nearest valid cell in radians
     */
    double findAngleToHive();
    /**
     * Finds the distance to the nearest hive.
     * @return The distance to the current alliance's hive
     */
    double findDistanceToHive();

}
