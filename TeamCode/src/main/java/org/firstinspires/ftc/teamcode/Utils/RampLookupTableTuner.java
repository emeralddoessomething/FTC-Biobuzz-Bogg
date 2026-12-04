package org.firstinspires.ftc.teamcode.Utils;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.JoinedTelemetry;
import com.bylazar.telemetry.PanelsTelemetry;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.Utility;

import org.firstinspires.ftc.teamcode.Pedro.Constants;
import org.firstinspires.ftc.teamcode.SubSystems.AutoTeleOpTransfer.TransferClass;
import org.firstinspires.ftc.teamcode.SubSystems.Shooter;
import org.firstinspires.ftc.teamcode.SubSystems.Transfer;

@Configurable
@Utility(name = "Ramp Lookup Table Tuner")
public class RampLookupTableTuner extends OpMode {
    Follower follower;
    Shooter shooter;
    Transfer transfer;
    JoinedTelemetry joinedTelemetry;
    private Pose redAudience = new Pose(59.50, 55);
    private Pose redScoring = new Pose(59.50, 85);
    private Pose blueAudience = new Pose(85, 55);
    private Pose blueScoring = new Pose(85, 85);

    private Toggle autoRampAngle = new Toggle();

    public static double rampPosition = 0.0;

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        follower.setPose(new Pose(60, 9, Math.toRadians(90))); // Red default up against wall facing up twords hive

        shooter = new Shooter(hardwareMap);
        shooter.setTargetRpm(0);

        transfer = new Transfer(hardwareMap);
        transfer.setBlockerState(Transfer.BlockerState.CLEAR);

        joinedTelemetry = new JoinedTelemetry(PanelsTelemetry.INSTANCE.getFtcTelemetry(), telemetry);

        DrawingUtil.init();
    }

    @Override
    public void loop() {
        shooter.update();
        follower.manual(DriveUtil.getRobotCentricDrivePowers(gamepad1));
        follower.update();

        if(gamepad1.rightBumperWasPressed()) {
            shooter.bumpRpm(100);
        }

        if(gamepad1.leftBumperWasPressed()) {
            shooter.bumpRpm(-100);
        }

        autoRampAngle.update(gamepad1.a);

        if(autoRampAngle.isEnabled()) {
            shooter.automaticRampUpdate(follower.pose());
        } else {
            shooter.setRampPosition(rampPosition);
        }

        if(gamepad1.right_trigger >= 0.1) {
            transfer.setMotorState(Transfer.MotorState.FORWARD);
            transfer.setServoState(Transfer.ServoState.FORWARD);
        } else {
            transfer.setMotorState(Transfer.MotorState.STOP);
            transfer.setServoState(Transfer.ServoState.STOP);
        }

        Pose robotPose = follower.pose();
        Pose closestHive = HeadingLock.findNearestPose(TransferClass.alliance, robotPose);

        DrawingUtil.drawRobot(follower.pose(), 7, "#3F51B5");
        DrawingUtil.drawCircle(redAudience, 2, "#eb4034");
        DrawingUtil.drawCircle(redScoring, 2, "#eb4034");
        DrawingUtil.drawCircle(blueAudience, 2, "#eb4034");
        DrawingUtil.drawCircle(blueScoring, 2, "#eb4034");

        DrawingUtil.drawCircle(closestHive, 2, "#34eb37");

        DrawingUtil.update();

        joinedTelemetry.addLine("Auto Ramp Update: " + autoRampAngle.isEnabled());
        joinedTelemetry.addLine("Current ramp position: " + shooter.getRampServo().getPosition());
        joinedTelemetry.addLine();
        joinedTelemetry.addLine("Distance from target hive: " + robotPose.distance(closestHive) + "in");
        joinedTelemetry.addLine();
        joinedTelemetry.addLine("Shooter RPM / Target RPM: " + Round.round(shooter.getCurrentRpm(), 2) + " / " + shooter.getTargetRpm() + " ~ Ready? " + shooter.isReady());

        joinedTelemetry.update();
    }
}
