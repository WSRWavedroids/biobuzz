package org.firstinspires.ftc.teamcode.Utility;

import static android.os.SystemClock.sleep;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.Utility;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import java.util.Random;

@Utility(name = "Motor Speed Tester")
public class MotorSpeedTester extends OpMode {

    private DcMotor motor;
    private Random random;
    private VoltageSensor voltageSensor;
    private double targetPower = 0;

    @Override
    public void init() {
        motor = hardwareMap.get(DcMotor.class, "motor");
        voltageSensor = hardwareMap.get(VoltageSensor.class, "Control Hub");

    }

    @Override
    public void loop() {
        motor.setPower(targetPower);
        targetPower += (0.01 * gamepad1.left_stick_y);
        if (gamepad1.dpadUpWasPressed()) targetPower += 0.01;
        if (gamepad1.dpadDownWasPressed()) targetPower -= 0.01;
        if (gamepad1.crossWasPressed()) targetPower = 0;
        telemetry.addData("Target Power", targetPower);
    }
}
