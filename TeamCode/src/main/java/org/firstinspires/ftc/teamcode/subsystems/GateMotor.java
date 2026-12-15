package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class GateMotor {
    private final Gamepad driver1, driver2;
    public DcMotor gate = null;
    public double gatePower = 0.6;

    public GateMotor(OpMode opmode) {
        driver1 = opmode.gamepad1;
        driver2 = opmode.gamepad2;
        HardwareMap hardwareMap = opmode.hardwareMap;

        try {
            gate = hardwareMap.get(DcMotor.class, "gate");
        } catch (IllegalArgumentException e) {
            gate = null;
        }
    }

    public void turnOn() {
        if (gate != null) {
            gate.setPower(gatePower);
        }
    }

    public void turnOff() {
        if (gate != null) {
            gate.setPower(0.0);
        }
    }

    public void teleOp(OpMode opmode) {
        if (gate != null) {
            if (driver2.dpad_up) {
                turnOn();
            } else {
                turnOff();
            }
        } else {
            opmode.telemetry.addData("Gate Motor", "DISCONNECTED");
        }
    }
}
