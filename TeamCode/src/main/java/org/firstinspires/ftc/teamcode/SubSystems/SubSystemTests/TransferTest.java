package org.firstinspires.ftc.teamcode.SubSystems.SubSystemTests;

import com.bylazar.telemetry.JoinedTelemetry;
import com.bylazar.telemetry.PanelsTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.SubSystems.Transfer;
import org.firstinspires.ftc.teamcode.Utils.Toggle;

//@Disabled
@TeleOp(name = "Transfer Test", group = "Tests")
public class TransferTest extends OpMode {
    Transfer transfer;
    JoinedTelemetry joinedTelemetry;
    Toggle blockerToggle = new Toggle();

    @Override
    public void init() {
        transfer = new Transfer(hardwareMap);
        transfer.setBlockerState(Transfer.BlockerState.CLEAR);
        joinedTelemetry = new JoinedTelemetry(PanelsTelemetry.INSTANCE.getFtcTelemetry(), telemetry);
    }

    @Override
    public void loop() {
        blockerToggle.update(gamepad1.a);

        joinedTelemetry.addLine("(All) Up/Down/Right - Forwards/Reverse/Stop");
        joinedTelemetry.addLine("(Blocker) A - Toggle blocker");

        if(gamepad1.dpad_up) {
            transfer.setMotorState(Transfer.MotorState.FORWARD);
            transfer.setServoState(Transfer.ServoState.FORWARD);
        } else if(gamepad1.dpad_down) {
            transfer.setMotorState(Transfer.MotorState.REVERSE);
            transfer.setServoState(Transfer.ServoState.REVERSE);
        } else if(gamepad1.dpad_right) {
            transfer.setMotorState(Transfer.MotorState.STOP);
            transfer.setServoState(Transfer.ServoState.STOP);
        }

        if(blockerToggle.isEnabled()) {
            transfer.setBlockerState(Transfer.BlockerState.CLEAR);
        } else {
            transfer.setBlockerState(Transfer.BlockerState.BLOCKED);
        }

        joinedTelemetry.addLine("Transfer Motor State: " + transfer.getMotorState().toString());
        joinedTelemetry.addLine("Transfer Motor State: " + transfer.getServoState().toString());

        joinedTelemetry.update();
    }
}
