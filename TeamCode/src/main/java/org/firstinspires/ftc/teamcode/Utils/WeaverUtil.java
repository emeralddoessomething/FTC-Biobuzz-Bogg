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
    private final PolygonZone hiveRedSide = new PolygonZone(new Point(46.5, 92), new Point(46.5, 52), new Point(49, 52), new Point(49, 92));
    private final PolygonZone hiveBlueSide = new PolygonZone(new Point(95, 92), new Point(95, 52), new Point(97.5, 52), new Point(97.5, 92));
    private final PolygonZone underHive = new PolygonZone(new Point(49, 52), new Point(49, 92), new Point(95, 92), new Point(95, 52));

    private final PolygonZone bottomWall = new PolygonZone(new Point(-10, 0), new Point(-10, -10), new Point(154, -10), new Point(154, 0));
    private final PolygonZone topWall = new PolygonZone(new Point(-10, 154), new Point(-10, 144), new Point(154, 144), new Point(154, 154));
    private final PolygonZone leftWall = new PolygonZone(new Point(-10, -10), new Point(0, -10), new Point(0, 154), new Point(-10, 154));
    private final PolygonZone rightWall = new PolygonZone(new Point(144, -10), new Point(154, -10), new Point(154, 154), new Point(144, 154));

    public WeaverUtil(double robotWidth, double robotLength) {
        double clearance = 1; // Inches

        Weaver.setConfig(new PathConfig()
            .robotWidth(robotWidth)
            .robotHeight(robotLength)
            .clearance(clearance));
    }

    public Path returnPath(Pose startPose, Pose endPose, HeadingPolicy headingPolicy) {
        return PedroPathingConverter.toPath(Weaver.builder()
            .start(new Point(startPose.x(), startPose.y(), startPose.heading()))
            .addTarget(new Point(endPose.x(), endPose.y(), endPose.heading()), headingPolicy)
            .addObstacle(leftWall)
            .addObstacle(rightWall)
            .addObstacle(topWall)
            .addObstacle(bottomWall)
            .build()
        );
    }

    public Path returnPath(Pose startPose, Pose endPose, double endPoseHeadingDegrees, HeadingPolicy headingPolicy) {
        return PedroPathingConverter.toPath(Weaver.builder()
            .start(new Point(startPose.x(), startPose.y(), startPose.heading()))
            .addTarget(new Point(endPose.x(), endPose.y(), Math.toRadians(endPoseHeadingDegrees)), headingPolicy)
            .addObstacle(leftWall)
            .addObstacle(rightWall)
            .addObstacle(topWall)
            .addObstacle(bottomWall)
            .build()
        );
    }

    public Path returnPathAvoidingHiveBase(Pose startPose, Pose endPose, HeadingPolicy headingPolicy) {
        return PedroPathingConverter.toPath(Weaver.builder()
            .start(new Point(startPose.x(), startPose.y(), startPose.heading()))
            .addTarget(new Point(endPose.x(), endPose.y(), endPose.heading()), headingPolicy)
            .addObstacle(hiveRedSide)
            .addObstacle(hiveBlueSide)
            .addObstacle(leftWall)
            .addObstacle(rightWall)
            .addObstacle(topWall)
            .addObstacle(bottomWall)
            .build()
        );
    }

    public Path returnPathAvoidingHiveBase(Pose startPose, Pose endPose, double endPoseHeadingDegrees, HeadingPolicy headingPolicy) {
        return PedroPathingConverter.toPath(Weaver.builder()
            .start(new Point(startPose.x(), startPose.y(), startPose.heading()))
            .addTarget(new Point(endPose.x(), endPose.y(), Math.toRadians(endPoseHeadingDegrees)), headingPolicy)
            .addObstacle(hiveRedSide)
            .addObstacle(hiveBlueSide)
            .addObstacle(leftWall)
            .addObstacle(rightWall)
            .addObstacle(topWall)
            .addObstacle(bottomWall)
            .build()
        );
    }

    public Path returnPathAvoidingHive(Pose startPose, Pose endPose, HeadingPolicy headingPolicy) {
        return PedroPathingConverter.toPath(Weaver.builder()
            .start(new Point(startPose.x(), startPose.y(), startPose.heading()))
            .addTarget(new Point(endPose.x(), endPose.y(), endPose.heading()), headingPolicy)
            .addObstacle(hiveRedSide)
            .addObstacle(hiveBlueSide)
            .addObstacle(underHive)
            .addObstacle(leftWall)
            .addObstacle(rightWall)
            .addObstacle(topWall)
            .addObstacle(bottomWall)
            .build()
        );
    }

    public Path returnPathAvoidingHive(Pose startPose, Pose endPose, double endPoseHeadingDegrees, HeadingPolicy headingPolicy) {
        return PedroPathingConverter.toPath(Weaver.builder()
            .start(new Point(startPose.x(), startPose.y(), startPose.heading()))
            .addTarget(new Point(endPose.x(), endPose.y(), Math.toRadians(endPoseHeadingDegrees)), headingPolicy)
            .addObstacle(hiveRedSide)
            .addObstacle(hiveBlueSide)
            .addObstacle(underHive)
            .addObstacle(leftWall)
            .addObstacle(rightWall)
            .addObstacle(topWall)
            .addObstacle(bottomWall)
            .build()
        );
    }
}
