package org.firstinspires.ftc.teamcode.subsystems;

//import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;

public class GateServo {
    private final Gamepad driver1, driver2;
    public Servo gate  = null;

    boolean prevLeftX = false;

    public GateServo(OpMode opmode) {
        driver1 = opmode.gamepad1;
        driver2 = opmode.gamepad2;

        HardwareMap hardwareMap = opmode.hardwareMap;
        //temporary stuff in case of disconnect
        try {
            gate = hardwareMap.get(Servo.class, "gate");


        } catch (IllegalArgumentException e) {
            gate = null;
        }
    }

    public void teleOp(OpMode opmode) {

        if(gate != null) {
            if (driver2.x && !prevLeftX) {
//            intake_motor.setVelocity(1350);
                //negative and forward
                prevLeftX = true;
                if (gate.getPosition() == 0.4) {
                    gate.setPosition(0);

                } else if (gate.getPosition() == 0) {

                    gate.setPosition(0.4);
                }
            } else if(!driver2.x) {
                prevLeftX = false;
            }


//        if(intake_motor_outer == null) {
//            opmode.telemetry.addData("Outer Intake: ", "DISCONNECTED");
//        }

//        opmode.telemetry.addData("Intake Velocity: ", intake_motor.getVelocity());
//        opmode.telemetry.addData("Intake Voltage: ", intake_motor.getCurrent(CurrentUnit.AMPS));

        }
    }
}