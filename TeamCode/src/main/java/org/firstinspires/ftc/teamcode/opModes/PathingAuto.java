package org.firstinspires.ftc.teamcode.opModes;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import static com.pedropathing.api.Paths.line;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.GateServo;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;

@Autonomous(name = "Pedro Auto", group = "Autonomous")
public class PathingAuto extends OpMode {
    private Follower follower;
    private Intake intake;
    private Outtake outtake;
    private GateServo gateServo;

    private final PoseFactory poseFactory = PoseFactory.degrees();
    private final Pose startPose = poseFactory.of(54, 8, 270);
    private final Pose shootPose = poseFactory.of(56, 14.6, 270);

    private final Pose parkPose = poseFactory.of(8, 98, 90);

    private final Pose toShootFromBallsControl = poseFactory.of(11, 16, 0);
    private final Pose toBallsControl = poseFactory.of(59, 18, 0);
    private final Pose pickBalls = poseFactory.of(8.5, 7.9, 180);

    private Path startToShoot() {
        return line(startPose, shootPose).linear(startPose, shootPose);
    }

    public Path shootToBalls() {
        return Paths.curve(shootPose, toBallsControl, pickBalls).linear(shootPose, pickBalls);
    }

    public Path shootToPark() {
        return Paths.curve(shootPose, toShootFromBallsControl, parkPose).linear(shootPose, parkPose);
    }
    public Path ballsToShoot() {
        return Paths.curve(pickBalls, toShootFromBallsControl, shootPose).linear(pickBalls, shootPose);
    }

    private Command intakeForSeconds(double maxSeconds) {
        ElapsedTime timer = new ElapsedTime();
        return Command.build()
                .setStart(() -> {
                    timer.reset();
                    intake.turnOn();
                })
                .setDone(() -> timer.seconds() >= maxSeconds)
                .setEnd(endCondition -> intake.turnOff());
    }

    private Command driveAndIntakeCommand() {
        return Command.build()
                .setStart(() -> {
                    follower.follow(shootToBalls());
                    intake.turnOn();
                })
                .setExecute(() -> {
                    // Intake stays running continuously for the full path
                })
                .setDone(() -> !follower.isBusy())
                .setEnd(endCondition -> {
                    intake.turnOff();
                });
    }

    private Command shootCommand() {
        ElapsedTime phaseTimer = new ElapsedTime();
        ElapsedTime feedTimer = new ElapsedTime();
        final boolean[] feedingStarted = {false};

        return Command.build()
                .setStart(() -> {
                    phaseTimer.reset();
                    feedingStarted[0] = false;
                    gateServo.open();
                    outtake.turnOn();
                })
                .setExecute(() -> {
                    double minShootSpeed = outtake.getTargetVelocity() * 0.92;
                    if (!feedingStarted[0] && outtake.getVelocity() >= minShootSpeed) {
                        feedingStarted[0] = true;
                        feedTimer.reset();
                        gateServo.open();
                        intake.feedOuttake();
                    }
                })
                .setDone(() ->
                         //change these times
                        (feedingStarted[0] && feedTimer.seconds() >= 5.0)
                                || phaseTimer.seconds() >= 7.0
                )
                .setEnd(endCondition -> {
                    intake.turnOff();
                    gateServo.close();
                    outtake.turnOff();
                });
    }

    private Command autoRoutine() {
        return sequential(
                follow(follower, startToShoot()),
                shootCommand(),
                driveAndIntakeCommand(),
                follow(follower, ballsToShoot()),
                shootCommand(),
                follow(follower, shootToPark())
        );
    }

    @Override
    public void init() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);
        follower.update();

        intake = new Intake(this);
        outtake = new Outtake(this);
        gateServo = new GateServo(this);
        gateServo.close();
    }

    @Override
    public void start() {
        schedule(autoRoutine());
    }

    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();
    }
}
