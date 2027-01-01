package org.firstinspires.ftc.teamcode.Core.PuppetClasses;

import com.bylazar.configurables.annotations.Configurable;

import org.firstinspires.ftc.teamcode.Core.Robot;
import org.firstinspires.ftc.teamcode.Interfaces.FiringDetailsCalculator;

@Configurable
public class PuppetTurretPositioner implements FiringDetailsCalculator {
    public PuppetTurretPositioner(Robot robot) {

    }
    public static double angleDegrees = 0;
    public static double distance = 0;

    @Override
    public double findAngleToHive() {
        return Math.toRadians(angleDegrees);
    }

    @Override
    public double findDistanceToHive() {
        return distance;
    }
}
