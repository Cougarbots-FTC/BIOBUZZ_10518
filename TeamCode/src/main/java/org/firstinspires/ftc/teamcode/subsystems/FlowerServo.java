package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class FlowerServo {
    private final Gamepad driver1, driver2;
    public Servo flower = null;

    private boolean prevX = false;
    private boolean isOpen = false; // Tracks the servo's toggle state

    public FlowerServo(OpMode opmode) {
        driver1 = opmode.gamepad1;
        driver2 = opmode.gamepad2;
        HardwareMap hardwareMap = opmode.hardwareMap;

        try {
            flower = hardwareMap.get(Servo.class, "flower");
            flower.setPosition(0.0); // Set a known starting position on init
        } catch (IllegalArgumentException e) {
            flower = null;
        }
    }

    public void teleOp(OpMode opmode) {
        if (flower != null) {
            // Detect rising edge of button press
            if (driver2.x && !prevX) {
                isOpen = !isOpen; // Flip the state
                flower.setPosition(isOpen ? 1 : 0.0);
            }
            prevX = driver2.x; // Upd button history every loop
        } else {
            opmode.telemetry.addData("Flower Servo", "DISCONNECTED");
        }
    }
}
