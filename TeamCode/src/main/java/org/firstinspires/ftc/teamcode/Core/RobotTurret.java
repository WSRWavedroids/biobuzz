package org.firstinspires.ftc.teamcode.Core;

import org.firstinspires.ftc.teamcode.Interfaces.Turret;

public class RobotTurret implements Turret {
    private final Robot robot;
    private double targetAngle = 0; //starts facing right, positive angle is counterclockwise
    private double targetPosition = 0;
    private Mode currentMode = Mode.ENABLED;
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
                targetAngle = robot.firingCalculator.findAngleToHive() - robot.pedroPathingDriver.getPosition().heading();
                break;
            case LOCKED_FORWARD:
                targetAngle = 0;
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

    @Override
    public void addTelemetry() {
        robot.telemetry.addLine("Turret");
        robot.telemetry.addData("Target Angle", Robot.roundToDecimalPoint(Math.toDegrees(targetAngle), 0.01));
        robot.telemetry.addData("Reduced Target Angle", Robot.roundToDecimalPoint(Math.toDegrees(clampedRadians), 0.01));
        robot.telemetry.addData("Target Position", Robot.roundToDecimalPoint(targetPosition, 0.01));
    }

    private double clampedRadians = 0;
    /**
     * TODO
     * @param rad
     * @return
     */
    private double radiansToTurretUnits(double rad) {
        while (rad < -Math.PI) {
            rad += 2 * Math.PI;
        }
        while (rad > Math.PI) {
            rad -= 2 * Math.PI;
        }
        rad = limitAngle(rad, Math.toRadians(45));
        clampedRadians = rad; // (rad + (3 * Math.PI)) % (2 * Math.PI) - (Math.PI);
        return 1 - (rad / (2 * Math.PI) + 0.5);

    }

    private double limitAngle(double target, double limit) {
        if (target > limit) return limit;
        else if (target < -limit) return -limit;
        else return target;
    }
}
