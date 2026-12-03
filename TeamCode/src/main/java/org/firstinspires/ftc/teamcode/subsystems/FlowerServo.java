package org.firstinspires.ftc.teamcode.subsystems;

//import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class FlowerServo {
    private final Gamepad driver1, driver2;
    public Servo flower  = null;

    boolean preUpArw = false;

    public FlowerServo(OpMode opmode) {
        driver1 = opmode.gamepad1;
        driver2 = opmode.gamepad2;

        HardwareMap hardwareMap = opmode.hardwareMap;
        //temporary stuff in case of disconnect
        try {
            flower = hardwareMap.get(Servo.class, "flower");


        } catch (IllegalArgumentException e) {
            flower = null;
        }
    }

    public void teleOp(OpMode opmode) {

        if(flower != null) {
                if (driver2.x && !preUpArw) {
//            intake_motor.setVelocity(1350);
                    //negative and forward
                    preUpArw = true;
                    if (flower.getPosition() == 0) {
                        flower.setPosition(0.4);

                    } else {

                        flower.setPosition(0);
                    }
                } else if(!driver2.x) {
                    preUpArw = false;
                }


//        if(intake_motor_outer == null) {
//            opmode.telemetry.addData("Outer Intake: ", "DISCONNECTED");
//        }

//        opmode.telemetry.addData("Intake Velocity: ", intake_motor.getVelocity());
//        opmode.telemetry.addData("Intake Voltage: ", intake_motor.getCurrent(CurrentUnit.AMPS));

        }
    }
}