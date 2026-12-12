package org.firstinspires.ftc.teamcode.SubSystems;

import static com.pedropathing.utils.Utils.clamp;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.util.InterpLUT;
import com.seattlesolvers.solverslib.util.LUT;

import org.firstinspires.ftc.teamcode.SubSystems.AutoTeleOpTransfer.TransferClass;
import org.firstinspires.ftc.teamcode.Utils.HeadingLock;
import org.firstinspires.ftc.teamcode.Utils.PIDFController;

import dev.frozenmilk.dairy.cachinghardware.CachingDcMotorEx;

@Configurable
public class Shooter {
    private InterpLUT rampLut = new InterpLUT();
    private DcMotorEx upperFlywheel;
    private DcMotorEx lowerFlywheel;
    private PIDFController controller;
    private double targetRpm;
    private double currentRpm;
    private double pprAtOutputShaft;

    private Servo rampServo;
    public static double rampBottomPositionalLimit = 0;
    public static double rampTopPositionalLimit = 0.55;
    private double rampPosition = 0.0;

    public static double p = 0.001;
    public static double i = 0.0;
    public static double d = 0.0;
    public static double f = 0.00019;

    private double rpmAdjustment = 0.0;
    private double rampPositionAdjustment = 0.0;

    public Shooter(HardwareMap hardwareMap) {
        String upperHardwareMapName = "upperFlywheel";
        DcMotorEx.Direction upperDirection = DcMotorSimple.Direction.REVERSE;

        String lowerHardwareMapName = "lowerFlywheel";
        DcMotorEx.Direction lowerDirection = DcMotorSimple.Direction.FORWARD;

        DcMotorEx.ZeroPowerBehavior zeroPowerBehavior = DcMotor.ZeroPowerBehavior.FLOAT;
        pprAtOutputShaft = 28; // 6k rpm

        String rampHardwareMapName = "ramp";
        rampServo = hardwareMap.get(Servo.class, rampHardwareMapName);
        rampServo.scaleRange(rampBottomPositionalLimit, rampTopPositionalLimit);

        upperFlywheel = hardwareMap.get(DcMotorEx.class, upperHardwareMapName);
//        upperFlywheel = new CachingDcMotorEx(hardwareMap.get(DcMotorEx.class, upperHardwareMapName));
        upperFlywheel.setDirection(upperDirection);
        upperFlywheel.setZeroPowerBehavior(zeroPowerBehavior);

        lowerFlywheel = hardwareMap.get(DcMotorEx.class, lowerHardwareMapName);
//        lowerFlywheel = new CachingDcMotorEx(hardwareMap.get(DcMotorEx.class, lowerHardwareMapName));
        lowerFlywheel.setDirection(lowerDirection);
        lowerFlywheel.setZeroPowerBehavior(zeroPowerBehavior);

        controller = new PIDFController(p, i, d, f);

        // todo - lut
        rampLut.add(13.63, 0.47);
        rampLut.add(18.59, 0.37);
        rampLut.add(25.31, 0.17);
        rampLut.add(33.72, 0);
        rampLut.add(39.6, 0);
        rampLut.add(46, 0);
//        rampLut.add();
//        rampLut.add();
//        rampLut.add();
//        rampLut.add();
//
        rampLut.createLUT();
    }

    public void setTargetRpm(double targetRpm) {
        this.targetRpm = targetRpm;
    }

    public double getCurrentRpm() {
        calculateRpm();
        return currentRpm;
    }

    public double getTargetRpm() {
        return targetRpm;
    }

    public void bumpRpm(double bumpAmount) {
        targetRpm += bumpAmount;
    }

    public void adjustRampPosition(double adjustmentAmount) {
        rampPositionAdjustment += adjustmentAmount;
    }

    public boolean isReady() {
        return (Math.abs(getCurrentRpm() - targetRpm) <= 20) && targetRpm != 0;
    }

    public void update() {
        calculateRpm();
        double controllerOutput = clamp(controller.update(currentRpm, targetRpm), -1, 1);
        upperFlywheel.setPower(controllerOutput);
        lowerFlywheel.setPower(controllerOutput);
    }

    private void calculateRpm() {
        double upperRpm = (upperFlywheel.getVelocity() / pprAtOutputShaft) * 60;
        double lowerRpm = (lowerFlywheel.getVelocity() / pprAtOutputShaft) * 60;

        currentRpm = (upperRpm + lowerRpm)/2;
    }

    public void updateControllerConstants() {
        controller.setPIDF(p, i, d, f);
    }

    public void setRampPosition(double position) {
        rampPosition = position;
        rampServo.setPosition(rampPosition);
    }

    @Deprecated
    public void bumpRampPosition(double bumpAmount) { // todo - test, make sure these limits are correct for keeping the rampPosition double correct
        if(!((rampPosition + bumpAmount) < rampBottomPositionalLimit || (rampPosition + bumpAmount) > rampTopPositionalLimit)) {
            rampPosition += bumpAmount;
            rampServo.setPosition(rampPosition);
        }
    }

    public void setRampPosition() {
        rampServo.setPosition(rampPosition);
    }

    public double getRampPosition() {
        return rampPosition;
    }

    public void automaticRampUpdate(Pose currentPose) {
        Pose closestHive = HeadingLock.findNearestPose(TransferClass.alliance, currentPose);

        double distanceInchesToHive = currentPose.distance(closestHive);
        double rampPosition = rampLut.get(distanceInchesToHive);

        this.rampPosition = rampPosition;
        double adjustedRampPosition = clamp(this.rampPosition + rampPositionAdjustment, 0, 1);
        rampServo.setPosition(adjustedRampPosition);
    }

    public double getRampAdjustment() {
        return rampPositionAdjustment;
    }

    public void setRampAdjustment(double adjustment) {
        this.rampPositionAdjustment = adjustment;
    }

    public Servo getRampServo() {
        return rampServo;
    }

    public DcMotorEx getMotorObject(int index) {
        switch(index) {
            case 0:
                return upperFlywheel;
            case 1:
                return lowerFlywheel;
        }

        return null;
    }
    public PIDFController getControllerObject() {return controller;}
}
