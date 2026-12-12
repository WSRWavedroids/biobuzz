package org.firstinspires.ftc.teamcode.Core.PuppetClasses;

import com.bylazar.configurables.annotations.Configurable;

import org.firstinspires.ftc.teamcode.Interfaces.FiringDetailsCalculator;

@Configurable
public class PuppetTurretPositioner implements FiringDetailsCalculator {
    public static double angleRad = 0;
    public static double distance = 0;

    @Override
    public double findAngleToHive() {
        return 0;
    }

    @Override
    public double findDistanceToHive() {
        return 0;
    }
}
