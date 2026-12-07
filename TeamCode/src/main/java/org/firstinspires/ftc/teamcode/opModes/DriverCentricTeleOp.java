package org.firstinspires.ftc.teamcode.opModes;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.*;
//use cd %LOCALAPPDATA%\Android\Sdk\platform-tools
//then adb connect 192.168.43.1:5555

@TeleOp(name="driver centric teleop fsociety")
public class DriverCentricTeleOp extends OpMode {

    //    private Intake intake;
//    private Delivery delivery;
    private MecanumDrive mecanumDrive;
    private FlowerServo flowerServo;

    private Intake intake;

//    private GateServo gate;
//    private PIDOuttake pidOuttake;


    private Outtake outtake;
//    private Gate gate;

//    private Intake intake;

//    private PIDOuttake pidOuttake;

//    public double highVelocity = 1350;


//    public double lowVelocity = 900;

//    double curTargetVelocity = highVelocity;

//    double F = 0;
//    double P = 0;
//
//    double[] stepSizes = {10.0, 1.0, 0.1, 0.001, 0.0001};
//
//    int stepIndex = 1;

    @Override

    public void init() {
        flowerServo =  new FlowerServo(this);
//        delivery = new Delivery(this);
        mecanumDrive = new MecanumDrive(this);
        intake = new Intake(this);
//        gate = new GateServo(this);
//        pidOuttake = new PIDOuttake()
        outtake = new Outtake(this);

    }

    @Override
    public void loop() {
//        gate.teleOp(this);
        mecanumDrive.teleOp();
        intake.teleOp(this);
        outtake.teleOp(this);
        flowerServo.teleOp(this);
//        pidOuttake.teleOp(this);


    }

}