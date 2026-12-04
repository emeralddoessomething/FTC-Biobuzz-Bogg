package org.firstinspires.ftc.teamcode.Utils;

import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.skeletonarmy.marrow.weaver.HeadingPolicy;
import com.skeletonarmy.marrow.weaver.PathConfig;
import com.skeletonarmy.marrow.weaver.PedroPathingConverter;
import com.skeletonarmy.marrow.weaver.Weaver;
import com.skeletonarmy.marrow.zones.Point;
import com.skeletonarmy.marrow.zones.PolygonZone;

public class WeaverUtil {
    private PolygonZone hiveRedSide = new PolygonZone(new Point(46.5, 92), new Point(46.5, 52), new Point(49, 52), new Point(49, 92));
    private PolygonZone hiveBlueSide = new PolygonZone(new Point(95, 92), new Point(95, 52), new Point(97.5, 52), new Point(97.5, 92));

    public WeaverUtil(double robotWidth, double robotLength) {
        double clearance = 2; // Inches

        Weaver.setConfig(new PathConfig()
            .robotWidth(robotWidth)
            .robotHeight(robotLength)
            .clearance(clearance));
    }

    public Path returnPathAvoidingHiveBase(Pose startPose, Pose endPose, HeadingPolicy headingPolicy) {
        return PedroPathingConverter.toPath(Weaver.builder()
            .start(new Point(startPose.x(), startPose.y(), startPose.heading()))
            .addTarget(new Point(endPose.x(), endPose.y(), endPose.heading()), headingPolicy)
            .addObstacle(hiveRedSide)
            .addObstacle(hiveBlueSide)
            .build()
        );
    }

    public Path returnPathAvoidingHiveBase(Pose startPose, Pose endPose, double endPoseHeadingDegrees, HeadingPolicy headingPolicy) {
        return PedroPathingConverter.toPath(Weaver.builder()
            .start(new Point(startPose.x(), startPose.y(), startPose.heading()))
            .addTarget(new Point(endPose.x(), endPose.y(), Math.toRadians(endPoseHeadingDegrees)), headingPolicy)
            .addObstacle(hiveRedSide)
            .addObstacle(hiveBlueSide)
            .build()
        );
    }
}
