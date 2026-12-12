package org.firstinspires.ftc.teamcode.Core;

import org.firstinspires.ftc.teamcode.Interfaces.Turret;
import org.firstinspires.ftc.teamcode.Interfaces.FiringDetailsCalculator;

public class RobotTurret implements Turret {
    private final Robot robot;
    private double targetAngle = 0; //starts facing right, positive angle is counterclockwise
    private double targetPosition = 0;
    private Mode currentMode = Mode.LOCKED_FORWARD;
    public RobotTurret(Robot robot) {
        this.robot = robot;
    }

    /**
     * runs all the turret functions and updates servo position
     */
    @Override
    public void update() {
        switch (currentMode) {
            case ENABLED:
                targetAngle = robot.firingCalculator.findAngleToHive();
                break;
            case LOCKED_ZERO:
                targetAngle = 0;
                break;
            case LOCKED_FORWARD:
                targetAngle = Math.PI/2;
                break;
        }

        targetPosition = radiansToTurretUnits(targetAngle);
        robot.turretServo.setPosition(targetPosition);
    }

    /**
     * sets the turret mode to either locked 0, locked forward, or enabled (dynamic aiming)
     * @param mode
     */
    @Override
    public void setMode(Mode mode) {
        currentMode = mode;
    }

    /**
     * TODO
     * @param rad
     * @return
     */
    private double radiansToTurretUnits(double rad) {
        return 0; //TODO
    }


}
