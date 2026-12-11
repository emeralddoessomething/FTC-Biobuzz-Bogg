package org.firstinspires.ftc.teamcode.Pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {
//    public static Follower create(HardwareMap h) {
////         return new Follower(Drivetrain, Localizer, Foresight);
//        return null;
//    }

    public static Follower create(HardwareMap h) {
        return new Follower(
            new PinpointLocalizer(h, localizerConfig),
            new Mecanum(h, drivetrainConfig),
            new Foresight(foresightConfig)
        );
    }

    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("fl");
        c.frontRightName.set("fr");
        c.backLeftName.set("bl");
        c.backRightName.set("br");
        c.frontLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.frontRightDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backRightDirection.set(DcMotorSimple.Direction.REVERSE);
    });

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(2.9752415934885583);
        c.yPodOffset.set(1.2914767227773591);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.3534611038655294);
                Controller secondaryTranslationalForward = Controller.proportional(0.13059443322367317);
                Controller primaryTranslationalLateral = Controller.proportional(0.5656184128118665);
                Controller secondaryTranslationalLateral = Controller.proportional(0.2089808899316431);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.01306782968384484));
                c.brake.set(Controller.proportionalFeedforward(0.011107655231268113));

                c.headingFeedback.set(Controller.proportional(5.712206000771677));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.041429469082294446, 0.008998367512351453));

                c.linearBrakeCoefficients.set(Matrix.diag(0.06511465565405185, 0.04435559695584144));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0024226328263281835, 0.0024265055959155784));

                c.maxAchievableForwardVelocity.set(74.5027218980663);
                c.maxAchievableStrafeVelocity.set(55.40416490661719);
                c.naturalForwardDeceleration.set(35.56443275270686);
                c.naturalStrafeDeceleration.set(77.08844775362422);
            }
    );
}