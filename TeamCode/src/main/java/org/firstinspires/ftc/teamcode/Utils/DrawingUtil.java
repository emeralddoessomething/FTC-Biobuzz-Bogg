package org.firstinspires.ftc.teamcode.Utils;

import com.bylazar.field.FieldManager;
import com.bylazar.field.PanelsField;
import com.pedropathing.math.Pose;

/**
 * Util to draw stuff on panels field. Yes, this was in fact all vibecoded ;/
 */
public final class DrawingUtil {

    public static final double DEFAULT_ROBOT_RADIUS = 9.0;

    private static final FieldManager FIELD = PanelsField.INSTANCE.getField();

    private static final String ROBOT_OUTLINE_COLOR = "white";
    private static final double ROBOT_OUTLINE_WIDTH = 1.5;
    private static final double INDICATOR_WIDTH = 2.0;
    private static final double CIRCLE_OUTLINE_WIDTH = 1.5;

    private DrawingUtil() {
        // Utility class - do not instantiate
    }

    /**
     * Configures Panels to use Pedro Pathing's field coordinate preset.
     * Call once during OpMode initialization, before drawing.
     */
    public static void init() {
        FIELD.setOffsets(PanelsField.INSTANCE.getPresets().getPEDRO_PATHING());
    }

    /**
     * Draws the robot as an outlined circle with a heading indicator.
     * The indicator runs from halfway between the robot's center and edge out to the edge.
     *
     * @param robotPose Pedro 3 pose (x/y in inches, heading in radians)
     * @param radius robot circle radius in inches
     * @param indicatorColor color used for the heading indicator
     */
    public static void drawRobot(Pose robotPose, double radius, String indicatorColor) {
        if (!isValidPose(robotPose)) {
            return;
        }
        validateRadius(radius);
        validateColor(indicatorColor);

        double x = robotPose.x();
        double y = robotPose.y();
        double heading = robotPose.heading();
        double headingX = Math.cos(heading);
        double headingY = Math.sin(heading);

        // Robot body outline.
        FIELD.setStyle("none", ROBOT_OUTLINE_COLOR, ROBOT_OUTLINE_WIDTH);
        FIELD.moveCursor(x, y);
        FIELD.circle(radius);

        // Pedro 3 heading is in radians. Zero points along +X; positive is counterclockwise.
        // Start at half-radius to keep the indicator from crossing the entire robot body.
        FIELD.setStyle("none", indicatorColor, INDICATOR_WIDTH);
        FIELD.moveCursor(
                x + (radius * 0.5) * headingX,
                y + (radius * 0.5) * headingY
        );
        FIELD.line(
                x + radius * headingX,
                y + radius * headingY
        );
    }

    /**
     * Draws an unfilled circle centered at (x, y).
     *
     * @param x center X coordinate in Pedro field coordinates
     * @param y center Y coordinate in Pedro field coordinates
     * @param radius circle radius in inches
     * @param color circle outline color
     */
    public static void drawCircle(double x, double y, double radius, String color) {
        if (!isFinite(x) || !isFinite(y)) {
            return;
        }
        validateRadius(radius);
        validateColor(color);

        FIELD.setStyle("none", color, CIRCLE_OUTLINE_WIDTH);
        FIELD.moveCursor(x, y);
        FIELD.circle(radius);
    }

    /**
     * Draws an unfilled circle centered at the position in the supplied Pose.
     * The Pose heading is ignored; only its x and y coordinates are used.
     *
     * @param center Pose whose x/y coordinates define the circle center
     * @param radius circle radius in inches
     * @param color circle outline color
     */
    public static void drawCircle(Pose center, double radius, String color) {
        if (center == null) {
            return;
        }
        // Heading is not relevant when a Pose is used only as a circle center.
        drawCircle(center.x(), center.y(), radius, color);
    }

    /**
     * Sends all drawing commands since the previous update to the Panels field.
     * Call once after all drawing calls in a loop iteration.
     */
    public static void update() {
        FIELD.update();
    }

    private static boolean isValidPose(Pose pose) {
        return pose != null
                && isFinite(pose.x())
                && isFinite(pose.y())
                && isFinite(pose.heading());
    }

    private static boolean isFinite(double value) {
        return !Double.isNaN(value) && !Double.isInfinite(value);
    }

    private static void validateRadius(double radius) {
        if (!isFinite(radius) || radius <= 0.0) {
            throw new IllegalArgumentException("radius must be finite and greater than zero");
        }
    }

    private static void validateColor(String color) {
        if (color == null || color.trim().isEmpty()) {
            throw new IllegalArgumentException("color cannot be null or empty");
        }
    }
}