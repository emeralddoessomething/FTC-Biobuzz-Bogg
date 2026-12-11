package org.firstinspires.ftc.teamcode.SubSystems;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

@Configurable
public class Transfer {
    DcMotor transferMotor;
    MotorState motorState = MotorState.STOP;
    public static double motorForwardsSpeed = 1;
    public static double motorBackwardsSpeed = -1;
    public static double motorStoppedSpeed = 0;

    CRServo transferServo;
    ServoState servoState = ServoState.STOP;
    public static double servoForwardsSpeed = 1;
    public static double servoBackwardsSpeed = -1;
    public static double servoStoppedSpeed = 0;

    Servo blockerServo;
    BlockerState blockerState;
    public static double blockingPosition = 0.8;
    public static double clearPosition = 0.2;


    public enum MotorState {
        FORWARD,
        REVERSE,
        STOP
    }

    public enum ServoState {
        FORWARD,
        REVERSE,
        STOP
    }

    public enum BlockerState {
        BLOCKED,
        CLEAR
    }

    public Transfer(HardwareMap hardwareMap) {
        String kickerHardwareMapName = "kicker";
        DcMotorSimple.Direction kickerDirection = DcMotorSimple.Direction.REVERSE;
        transferServo = hardwareMap.get(CRServo.class, kickerHardwareMapName);
        transferServo.setDirection(kickerDirection);

        String motorHardwareMapName = "transfer";
        DcMotorSimple.Direction motorDirection = DcMotorSimple.Direction.REVERSE;
        DcMotorEx.ZeroPowerBehavior motorZeroPowerBehaviour = DcMotor.ZeroPowerBehavior.BRAKE;
        transferMotor = hardwareMap.get(DcMotor.class, motorHardwareMapName);
        transferMotor.setDirection(motorDirection);
        transferMotor.setZeroPowerBehavior(motorZeroPowerBehaviour);

        String blockerHardwareMapName = "blocker";
        Servo.Direction blockerDirection = Servo.Direction.FORWARD;
        blockerServo = hardwareMap.get(Servo.class, blockerHardwareMapName);
        blockerServo.setDirection(blockerDirection);
    }

    public void setMotorState(MotorState motorState) {
        this.motorState = motorState;

        switch(motorState) {
            case FORWARD:
                transferMotor.setPower(motorForwardsSpeed);
                break;
            case REVERSE:
                transferMotor.setPower(motorBackwardsSpeed);
                break;
            case STOP:
                transferMotor.setPower(motorStoppedSpeed);
                break;
        }
    }

    public void setServoState(ServoState servoState) {
        this.servoState = servoState;

        switch(servoState) {
            case FORWARD:
                transferServo.setPower(servoForwardsSpeed);
                break;
            case REVERSE:
                transferServo.setPower(servoBackwardsSpeed);
                break;
            case STOP:
                transferServo.setPower(servoStoppedSpeed);
                break;
        }
    }

    public void setBlockerState(BlockerState blockerState) {
        this.blockerState = blockerState;

        switch(blockerState) {
            case CLEAR:
                blockerServo.setPosition(clearPosition);
                break;
            case BLOCKED:
                blockerServo.setPosition(blockingPosition);
                break;
        }
    }

    public MotorState getMotorState() {
        return motorState;
    }

    public ServoState getServoState() {
        return servoState;
    }

    public BlockerState getBlockerState() {
        return blockerState;
    }

    public Servo getBlockerServo() {
        return blockerServo;
    }
}