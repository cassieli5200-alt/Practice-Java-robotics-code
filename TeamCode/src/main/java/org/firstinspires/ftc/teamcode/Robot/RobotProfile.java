package org.firstinspires.ftc.teamcode.Robot;

import com.pedropathing.control.FilteredPIDFCoefficients;
import com.pedropathing.control.PIDFCoefficients;
import com.pedropathing.geometry.Pose;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.opencv.core.Point;
import org.opencv.core.Scalar;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.HashMap;

public class RobotProfile {
    public HardwareSpec hardwareSpec;
    public PedroConstants pedroParam;
    public CVParam cvParam;
    public PerspectiveTransform gripTransform, fieldTransform;
    public AutonParam autonParam;
    public FlywheelPID flywheelPID;
    public AssParam assParam;       // -:)
    public int flywheelMaxRPM;

    public HashMap<String, AutoPose> poses;
    public HashMap<String, AutoPoseForAuto2> posesForAuto2;
    public Auto2Param auto2Param;
    String fileDateStr;

    public static RobotProfile loadFromFile(File f) throws FileNotFoundException {
        SimpleDateFormat sdf = new SimpleDateFormat("MM/DD HH:mm:ss");

        Gson gson = new Gson();
        RobotProfile profile = gson.fromJson(new FileReader(f), RobotProfile.class);
        profile.fileDateStr = sdf.format(new java.util.Date(f.lastModified()));
        return profile;
    }

    public static RobotProfile loadFromFile() throws FileNotFoundException {
        SimpleDateFormat sdf = new SimpleDateFormat("MM/DD HH:mm:ss");

        File file1 = new File("/sdcard/FIRST/profileA.json");
        if (!file1.exists()) {
            file1 = new File("/sdcard/FIRST/profileB.json");
        }
        Gson gson = new Gson();
        RobotProfile profile = gson.fromJson(new FileReader(file1), RobotProfile.class);
        profile.fileDateStr = sdf.format(new java.util.Date(file1.lastModified()));
        return profile;
    }

    public Pose getProfilePose(String name) {
        AutoPose ap = poses.get(name);
        if (ap==null) {
            return null;
        }
        else {
            return new Pose(ap.x, ap.y, Math.toRadians(ap.heading));
        }
    }

    public Pose getProfilePoseForAuto2(String name) {
        AutoPoseForAuto2 ap = posesForAuto2.get(name);
        if (ap==null) {
            return null;
        }
        else {
            return new Pose(ap.x, ap.y, Math.toRadians(ap.heading));
        }
    }

    public void saveToFile(File file) throws FileNotFoundException {
        PrintWriter out = new PrintWriter(file);
        GsonBuilder builder = new GsonBuilder();
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String json = gson.toJson(this);
        out.println(json);
        out.close();
    }

    public String toString() {
        GsonBuilder builder = new GsonBuilder();
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        return gson.toJson(this);
    }

    public class HardwareSpec {
        public RevHubOrientationOnRobot.LogoFacingDirection hubLogoDirection;
        public RevHubOrientationOnRobot.UsbFacingDirection hubUsbDirection;
        public boolean usePinPoint;
        public int flywheelVelocityRotPerSec, mecanumDrivePowerScaling, flywheelMaxRPM;
        public int intakeMotorRPM;
        public double spindexerRotMaxVolt, spindexerRotPidKp, spindexerRotPower, spindexerRotTolerance, spindexerRotDegOffset;
        public long spindexerTaskTimeout, spindexerFlapTaskTimeout;
        public int spindexerFlapUpPos, spindexerFlapDownPos;
        public double proximityValueNoBallThreshold;
        public int intakeColorCheckNumber;
        public int flywheelMediumVelocity;
        public double initialSpindexerRotPosVolts;
        public double spindexerRotPowerMin;
        public double greenPurpleHueThresholdS1, greenPurpleHueThresholdS2, greenPurpleHueThresholdS3;
        public double flywheelMotorPPR;
        public double intakeMotorPPR;
        public int kickstandServo1UpPos, kickstandServo1DownPos, kickstandServo2UpPos, kickstandServo2DownPos, hoodUpPos, hoodDownPos, kickstandServo2HoldPos, kickstandServo1HoldPos;
        public long continuousTimeout;
        public double continuousPower, continuousDiff, continuousFlyBoost, continuous1stBallTune, continuousPowerLong, continuousLongOffset;
    }
    public class FlywheelPID {
        public PIDFCoefficients coefficientsFlywheelVelocityPIDF;
    }
    public class PedroConstants {
        // Mecanum drive parameters
        double mass;    // KG
        public double maxPower;
        DcMotorSimple.Direction leftFrontMotorDirection, leftRearMotorDirection, rightFrontMotorDirection, rightRearMotorDirection;
        // Three wheel localizer parameters
        double forwardTicksToInches, strafeTicksToInches, turnTicksToInches;
        double leftPodY, rightPodY, strafePodX;
        int leftEncoderDirection, rightEncoderDirection, strafeEncoderDirection;
        // Tuning parameters
        double xVelocity, yVelocity, centripetalScaling;
        double forwardZeroPowerAcceleration, lateralZeroPowerAcceleration;
        PIDFCoefficients coefficientsTranslationalPIDF, coefficientsHeadingPIDF;
        FilteredPIDFCoefficients coefficientsDrivePIDF;
    }

    public class AssParam {
        public double baseFlyWVelocity,baseLongFlyVelocity;
        public double minTurnPower, maxTurnPower,minTurnPowerAuto;
        public double turnP, turnI, turnD;
        public double dist0, velocity0;
        public double dist1, velocity1;
        public double veloDelta;
        public long maxPowerTurnTime;
        public long shootDelay;
        public double farVelocity0, farVelocity1;
        public double farDist0, farDist1;
        public AutoPose blueTarget, redTarget;
    }

    public class AutoPose {
        public double x;
        public double y;
        public double heading;

        AutoPose(double x, double y, double heading) {
            this.x = x;
            this.y = y;
            this.heading = heading;
        }
    }

    public class AutoPoseForAuto2 {
        public double x;
        public double y;
        public double heading;

        AutoPoseForAuto2(double x, double y, double heading) {
            this.x = x;
            this.y = y;
            this.heading = heading;
        }
    }

    public class Auto2Param {
        public double    gatePathSpeed, pathSpeed, closeShootVel, maxTurnPower;
        public int intakeTimeout, defaultPathTimeout, gatePathTimeout, intakeTimeoutGate, aimTaskTimeout;
    }

    public class CVParam {
        Scalar redLowerBound;
        Scalar redUpperBound;
        Scalar blueLowerBound;
        Scalar blueUpperBound;
        Scalar blackLowerBound;
        Scalar blackUpperBound;
        Scalar yellowLowerBound;
        Scalar yellowUpperBound;
        Scalar whiteLowerBound;
        Scalar whiteUpperBound;
    }

    public class PerspectiveTransform {
        public Point imagePoints[];
        public Point fieldPoints[];
        Point imageCenter;
    }

    public class AutonParam {
        public int    SHOOT_FIRST_OR_FINAL_ROTATE,INTAKE_FIRST_FINAL_ROTATION, META_DELAY_SECOND_PICKUP;
    }
    public void createSampleProfile() {
        hardwareSpec = new HardwareSpec();
        hardwareSpec.hubLogoDirection = RevHubOrientationOnRobot.LogoFacingDirection.UP;
        hardwareSpec.hubUsbDirection = RevHubOrientationOnRobot.UsbFacingDirection.RIGHT;
        gripTransform= new PerspectiveTransform();
        gripTransform.fieldPoints = new Point[4];
        gripTransform.fieldPoints[0] = new Point(10, 20);
        gripTransform.fieldPoints[1] = new Point(12, 25);
        gripTransform.fieldPoints[2] = new Point(13, 26);
        gripTransform.fieldPoints[3] = new Point(14, 27);
        gripTransform.imagePoints = new Point[4];
        gripTransform.imagePoints[0] = new Point(110, 120);
        gripTransform.imagePoints[1] = new Point(112, 125);
        gripTransform.imagePoints[2] = new Point(113, 126);
        gripTransform.imagePoints[3] = new Point(114, 127);
        pedroParam = new PedroConstants();
        pedroParam.coefficientsHeadingPIDF = new PIDFCoefficients(1.0,0,0,0);
//        flywheelPID = new FlywheelPID();
//        flywheelPID.coefficientsFlywheelVelocityPIDF = new PIDFCoefficients(0.7,0,0,0);
    }
}


