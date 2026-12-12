package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {
    private final Gamepad driver1, driver2;

    private final double OUTER_POWER = 0.8;
    private final double INNER_POWER = 0.7;

    private DcMotor intake_motor_outer = null;
    private DcMotor intake_motor_inner = null;

    public Intake(OpMode opmode) {
        driver1 = opmode.gamepad1;
        driver2 = opmode.gamepad2;

        HardwareMap hardwareMap = opmode.hardwareMap;
        try {
            intake_motor_outer = hardwareMap.get(DcMotor.class, "outerIntakeMotor");
            intake_motor_outer.setDirection(DcMotorSimple.Direction.REVERSE);

        } catch (IllegalArgumentException e) {
            intake_motor_outer = null;
        }

        try {
            intake_motor_inner = hardwareMap.get(DcMotor.class, "innerIntakeMotor");
//            intake_motor_inner.setDirection(DcMotorSimple.Direction.REVERSE);
        } catch (IllegalArgumentException e) {
            intake_motor_inner = null;
        }
    }

    public void turnOn() {
        if (intake_motor_outer != null) {
            intake_motor_outer.setPower(OUTER_POWER*.75);
        }
        if (intake_motor_inner != null) {
            intake_motor_inner.setPower(-INNER_POWER*.75);
        }
    }

    public void feedOuttake() {
        if (intake_motor_outer != null) {
            intake_motor_outer.setPower(OUTER_POWER);
        }
        if (intake_motor_inner != null) {
            intake_motor_inner.setPower(-INNER_POWER);
        }
    }

    public void turnOff() {
        if (intake_motor_outer != null) {
            intake_motor_outer.setPower(0);
        }
        if (intake_motor_inner != null) {
            intake_motor_inner.setPower(0);
        }
    }

    public void teleOp(OpMode opmode) {
        if (intake_motor_inner != null) {
            if (driver2.right_trigger > 0.1) {
                intake_motor_inner.setPower(-INNER_POWER);
            } else if (driver2.right_bumper) {
                intake_motor_inner.setPower(INNER_POWER);
            } else {
                intake_motor_inner.setPower(0);
            }
        } else {
            opmode.telemetry.addData("Inner Intake", "DISCONNECTED");
        }

        if (intake_motor_outer != null) {
            if (driver2.left_trigger > 0.1) {
                intake_motor_outer.setPower(OUTER_POWER);
            } else if (driver2.left_bumper) {
                intake_motor_outer.setPower(-OUTER_POWER);
            } else {
                intake_motor_outer.setPower(0);
            }
        } else {
            opmode.telemetry.addData("Outer Intake", "DISCONNECTED");
        }

        if (driver2.a) {
            feedOuttake();
        }
    }
}
