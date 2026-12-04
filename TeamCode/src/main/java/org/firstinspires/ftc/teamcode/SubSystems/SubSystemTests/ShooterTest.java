package org.firstinspires.ftc.teamcode.SubSystems.SubSystemTests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.SubSystems.Shooter;

@TeleOp(name = "Simple Shooter Test", group = "Tests")
public class ShooterTest extends OpMode {
    Shooter shooter;

    @Override
    public void init() {
        shooter = new Shooter(hardwareMap);

        shooter.setTargetRpm(1000);
    }

    @Override
    public void loop() {
        shooter.update();

        if(gamepad1.rightBumperWasPressed()) {
            shooter.bumpRpm(100);
        }

        if(gamepad1.leftBumperWasPressed()) {
            shooter.bumpRpm(-100);
        }

        if(shooter.isReady()) {
            telemetry.addLine("Shooter ready");
        } else {
            telemetry.addLine("Shooter not ready");
        }
    }
}
