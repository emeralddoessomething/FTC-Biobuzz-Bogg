package org.firstinspires.ftc.teamcode.Tests;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.SubSystems.Transfer;

@TeleOp
@Configurable
public class ServoPositionalSetter extends OpMode {
    Transfer transfer;

    public static double position = 0.0;

    @Override
    public void init() {
        transfer = new Transfer(hardwareMap);
    }

    @Override
    public void loop() {
        transfer.getBlockerServo().setPosition(position);
    }
}
