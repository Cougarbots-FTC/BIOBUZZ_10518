package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class GateServo {
    private static final double CLOSED_POS = 0.0;
    private static final double OPEN_POS = 0.4;

    private final Gamepad driver1, driver2;
    public Servo gate = null;

    private boolean isOpen = false;
    private boolean prevX = false;

    public GateServo(OpMode opmode) {
        driver1 = opmode.gamepad1;
        driver2 = opmode.gamepad2;

        HardwareMap hardwareMap = opmode.hardwareMap;
        try {
            gate = hardwareMap.get(Servo.class, "gate");
        } catch (IllegalArgumentException e) {
            gate = null;
        }
    }

    public void open() {
        isOpen = true;
        if (gate != null) {
            gate.setPosition(OPEN_POS);
        }
    }

    public void close() {
        isOpen = false;
        if (gate != null) {
            gate.setPosition(CLOSED_POS);
        }
    }

    public boolean isOpen() {
        return isOpen;
    }

    public void teleOp(OpMode opmode) {
        if (gate != null) {
            if (driver2.dpad_up && !prevX) {
                prevX = true;
                if (isOpen) {
                    close();
                } else {
                    open();
                }
            } else if (!driver2.dpad_up) {
                prevX = false;
            }
            opmode.telemetry.addData("Gate State", isOpen ? "OPEN" : "CLOSED");
        } else {
            opmode.telemetry.addData("Gate Servo", "DISCONNECTED");
        }
    }
}
