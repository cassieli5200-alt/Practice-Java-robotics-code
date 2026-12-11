package org.firstinspires.ftc.teamcode.Robot;

import android.content.SharedPreferences;
import android.graphics.Color;

import com.pedropathing.follower.FollowerConstants;
import com.pedropathing.ftc.FTCCoordinates;
import com.pedropathing.ftc.FollowerBuilder;
import com.pedropathing.ftc.drivetrains.MecanumConstants;
import com.pedropathing.ftc.localization.constants.PinpointConstants;
import com.pedropathing.ftc.localization.constants.ThreeWheelIMUConstants;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathConstraints;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.LLStatus;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.ColorSensor;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.LED;
import com.qualcomm.robotcore.hardware.PwmControl;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.AnalogInput;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.ServoImplEx;
import com.qualcomm.robotcore.hardware.TouchSensor;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AngularVelocity;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;

import java.util.ArrayList;
import java.util.List;

public class RobotHardware {
    LynxModule expansionHub1, expansionHub2, servoHub3;
    AnalogInput spindexerRotEncoder;
    public Follower mecanumDrive;
    public IMU imu;
    LynxModule.BulkData bulkData1, bulkData2;
    int flywheelVelocityLowLimit, flywheelVelocityHighLimit;
    public boolean isRedTeam;
    public boolean fieldMode;
    SharedPreferences prefs;
    public LED ledGreen, ledRed;
    //public DcMotorEx intakeMotor;
    //public Servo test;
    RobotProfile profile;
    HardwareMap hardwareMap;
    double powerExp = 1.0;
    public double imuAngleOffset = 0;
    double lastLLArea;
    List<LLResultTypes.FiducialResult> fiducialResults;
    public boolean isAutonomousCompleted, isAuto;
    Pose endAutoPos;



    public void init(HardwareMap hardwareMap, RobotProfile robotProfile) {
        Logger.logFile("org.firstinspires.ftc.teamcode.Robot.RobotHardware init()");
        this.hardwareMap = hardwareMap;
        this.profile = robotProfile;
        Logger.logFile("Creating expansionHub1");
        expansionHub1 = hardwareMap.get(LynxModule.class, "Control Hub");
//        Logger.logFile("Creating drive motor RL");
//        rlMotor = hardwareMap.get(DcMotorEx.class, "RLMotor");

        // Use manual cache mode for most efficiency, but each program
        // needs to call clearBulkCache() in the while loop
        Logger.logFile("setting cache mode");

        expansionHub1.setBulkCachingMode(LynxModule.BulkCachingMode.AUTO);
        // double check if it is in the profile, otherwise default to 1.0
//        if (profile.hardwareSpec.drvPowerExp > 0.5) {
//            powerExp = profile.hardwareSpec.drvPowerExp;
//        }

        //expansionHub1.clearBulkCache();
        try {
            Logger.logFile("Creating expansionHub2");
            expansionHub2 = hardwareMap.get(LynxModule.class, "Expansion Hub 2");
            Logger.logFile("Creating servo hub 4 ....");
//            servoHub3 = hardwareMap.get(LynxModule.class, "Servo Hub 3");
        }
        catch (Exception ex) {
            Logger.logFile("Exp hub 2 or servo hub 4 is NULL !!!!!!!!");
            expansionHub2 = null;   // test robot
//            servoHub3 = null;
        }
        if (expansionHub2 != null) {
            // This is not test robot
            Logger.logFile("Creating color sensors");

//            Logger.logFile("Creating touch sensors");
//            touchSensor = hardwareMap.get(TouchSensor.class, "TouchSensor");


            Logger.logFile("setting cache mode on exp hub 2");
            expansionHub2.setBulkCachingMode(LynxModule.BulkCachingMode.AUTO);

            //Logger.logFile("flywheelMotor veloc PIDs");
            //flywheelMotor.setVelocityPIDFCoefficients(profile.flywheelPID.coefficientsFlywheelVelocityPIDF.P, profile.flywheelPID.coefficientsFlywheelVelocityPIDF.I,profile.flywheelPID.coefficientsFlywheelVelocityPIDF.D,profile.flywheelPID.coefficientsFlywheelVelocityPIDF.F);


            //            Logger.logFile("Creating spindexer rotation servo  ....");
//            spindexerRotServo = hardwareMap.servo.get("spindexerRot");

            setPwmRangeForServos();

        }
        Logger.logFile("init Mech Drive");
        initMecanumDrive();
        Logger.logFile("Gyro...");
        initGyro();
        Logger.logFile("Imu ...");
        resetImu();
        Logger.logFile("reset drive and encoders");
        resetDriveAndEncoders();
        setDrivetrainBrake(false);
    }

    public void initMecanumDrive() {
        FollowerConstants followerConstants = new FollowerConstants()
                .mass(profile.pedroParam.mass)
                .forwardZeroPowerAcceleration(profile.pedroParam.forwardZeroPowerAcceleration)
                .lateralZeroPowerAcceleration(profile.pedroParam.lateralZeroPowerAcceleration)
                .translationalPIDFCoefficients(profile.pedroParam.coefficientsTranslationalPIDF)
                .headingPIDFCoefficients(profile.pedroParam.coefficientsHeadingPIDF)
                .drivePIDFCoefficients(profile.pedroParam.coefficientsDrivePIDF)
                .centripetalScaling(profile.pedroParam.centripetalScaling);
        PathConstraints pathConstraints = new PathConstraints(0.99, 100, 2, 1);
        MecanumConstants driveConstants = new MecanumConstants()
                .maxPower(profile.pedroParam.maxPower)
                .rightFrontMotorName("FRMotor")
                .rightRearMotorName("RRMotor")
                .leftRearMotorName("RLMotor")
                .leftFrontMotorName("FLMotor")
                .useBrakeModeInTeleOp(false)
                .leftFrontMotorDirection(profile.pedroParam.leftFrontMotorDirection)
                .leftRearMotorDirection(profile.pedroParam.leftRearMotorDirection)
                .rightFrontMotorDirection(profile.pedroParam.rightFrontMotorDirection)
                .rightRearMotorDirection(profile.pedroParam.rightRearMotorDirection)
                .xVelocity(profile.pedroParam.xVelocity)
                .yVelocity(profile.pedroParam.yVelocity);
        FollowerBuilder builder = new FollowerBuilder(followerConstants, hardwareMap)
                .pathConstraints(pathConstraints)
                .mecanumDrivetrain(driveConstants);
        if (!profile.hardwareSpec.usePinPoint) {
            Logger.logFile("Uses Three Wheel Localizer");
            ThreeWheelIMUConstants localizerConstants = new ThreeWheelIMUConstants()
                    .forwardTicksToInches(profile.pedroParam.forwardTicksToInches)
                    .strafeTicksToInches(profile.pedroParam.strafeTicksToInches)
                    .turnTicksToInches(profile.pedroParam.turnTicksToInches)
                    .leftPodY(profile.pedroParam.leftPodY)
                    .rightPodY(profile.pedroParam.rightPodY)
                    .strafePodX(profile.pedroParam.strafePodX)
                    .leftEncoder_HardwareMapName("FLMotor")
                    .rightEncoder_HardwareMapName("RRMotor")
                    .strafeEncoder_HardwareMapName("FRMotor")
                    .leftEncoderDirection(profile.pedroParam.leftEncoderDirection)
                    .rightEncoderDirection(profile.pedroParam.rightEncoderDirection)
                    .strafeEncoderDirection(profile.pedroParam.strafeEncoderDirection)
                    .IMU_HardwareMapName("imu")
                    .IMU_Orientation(new RevHubOrientationOnRobot(profile.hardwareSpec.hubLogoDirection, profile.hardwareSpec.hubUsbDirection));
            builder.threeWheelIMULocalizer(localizerConstants);
        }
        else {
            // For now, we use the Right Encoder POD for forward, so we don't duplicate the profile config
            Logger.logFile("Uses PinPoint Localizer");
            PinpointConstants localizerConstants = new PinpointConstants()
                    .forwardPodY(profile.pedroParam.rightPodY)
                    .strafePodX(profile.pedroParam.strafePodX)
                    .distanceUnit(DistanceUnit.INCH)
                    .hardwareMapName("pinpoint")
                    //.encoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_SWINGARM_POD)
                    .encoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD)
                    //Still under pinpoint driver so might have to change
                    .forwardEncoderDirection((profile.pedroParam.rightEncoderDirection>0)?
                            GoBildaPinpointDriver.EncoderDirection.FORWARD:GoBildaPinpointDriver.EncoderDirection.REVERSED)
                    /**** SOMETHING IS NOT RIGHT BELOW.  FOR 3 WHEEL AND PINPOINT, THE DIRECTION IS REVERSED ****/
                    //in profileA, both 3 wheels and pinpoint share "leftEncoderDirection": 1, "rightEncoderDirection": -1,"strafeEncoderDirection": -1,
                    //3 wheels strafe: pedro pathing forward = 1, NewtonBusters forward = -1
                    // pinpoint strafe: pedtro pathing forward = forward,
                    // NewtonBusters's forward = -1(which is reversed in the profileA in the first place)
                    // we want strafeEncoderDirection < 0 to keep the wheel forward, so reversed the direction
                    .strafeEncoderDirection((profile.pedroParam.strafeEncoderDirection>0)?
                            GoBildaPinpointDriver.EncoderDirection.REVERSED:GoBildaPinpointDriver.EncoderDirection.FORWARD);
            builder.pinpointLocalizer(localizerConstants);
        }
        mecanumDrive = builder.build();
        //mecanumDrive.activateAllPIDFs();
    }

    public boolean isTestRobot() {
        return expansionHub2==null;
    }

    public void setPwmRangeForServos() {
        //spindexerFlapServo.setPwmRange(new PwmControl.PwmRange(500, 2500));
        //(ServoImplEx)spindexerFlapServo.setPwmRange(new PwmControl.PwmRange(500, 2500));
        if (expansionHub2!=null) {
//            ((ServoImplEx) spindexerFlapServo).setPwmRange(new PwmControl.PwmRange(500, 2500));
//            ((ServoImplEx) spindexerFlapServo).setPwmEnable();

        }
    }

    public void initGyro() {
        imu = hardwareMap.get(IMU.class, "imu");
    }

    public void initRobotHardware(boolean isAutoMode) {
        isAuto = isAutoMode;
        if (isAutoMode) {
            initGyro();
            resetImu();
        }
        Logger.init();
        Logger.logFile("OpMode - isAutoMode? " + isAutoMode);
        fieldMode = true; //robot starts in field orientation


        enableManualCaching(false);
        clearBulkCache();
        resetDriveAndEncoders();
        clearBulkCache();
        //setPwmRangeForServos();
//        if (isAutoMode) {
//        }
        //clearBulkCache();
    }



    public double convertToDecimalPosition(int posInt)
    {
        return (posInt - 500.0) / 2000.0;
    }
    public void getBulkData1() {
        bulkData1 = expansionHub1.getBulkData();
    }

    public void getBulkData2() {
        bulkData2 = expansionHub2.getBulkData();
    }
    public void resetDriveAndEncoders() {
//        rlMotor.setDirection(DcMotorSimple.Direction.FORWARD);
//        flMotor.setDirection(DcMotorSimple.Direction.REVERSE);
//        frMotor.setDirection(DcMotorSimple.Direction.FORWARD);
//        rrMotor.setDirection(DcMotorSimple.Direction.REVERSE);
//
//        rrMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        rlMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        frMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        flMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//
//        rrMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        rlMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        frMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        flMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        flMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        frMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        rlMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        rrMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        rrMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        rlMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        frMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        flMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        expansionHub1.clearBulkCache();

        if (expansionHub2 != null) {

            expansionHub2.clearBulkCache();
//            initialSpindexerRotPosVolts = getSpindexerRotVolt();
        }
    }

    public HardwareMap getHardwareMap() {
        return hardwareMap;
    }

    public Follower getMecanumDrive() {
        return mecanumDrive;
    }

    public void mecanumDrive2(double power, double angle, double rotation) {
        //10/28/2019, Will, Ian Athena implemented and tested the drive method
        double robotAngle =  angle - Math.PI / 4;
        double frontLeft = power * Math.cos(robotAngle) + rotation;
        double frontRight = power * Math.sin(robotAngle) - rotation;
        double rearLeft = power * Math.sin(robotAngle) + rotation;
        double rearRight = power * Math.cos(robotAngle) - rotation;

        double biggest = 0;
        if (Math.abs(frontRight) > biggest) {
            biggest = Math.abs(frontRight);
        }
        if (Math.abs(rearLeft) > biggest) {
            biggest = Math.abs(rearLeft);
        }
        if (Math.abs(rearRight) > biggest) {
            biggest = Math.abs(rearRight);
        }
        if (Math.abs(frontLeft) > biggest) {
            biggest = Math.abs(frontLeft);
        }

        power = Math.max(power, Math.abs(rotation));
        if (biggest > 0) {
            frontLeft = frontLeft / biggest * power;
            frontRight = frontRight / biggest * power;
            rearLeft = rearLeft / biggest * power;
            rearRight = rearRight / biggest * power;
        }

        setMotorPower(frontLeft, frontRight, rearLeft, rearRight);        // TO FIX!!!
    }
//    public void mecanumDrive2(double power, double angle, double rotation) {
//        //10/28/2019, Will, Ian Athena implemented and tested the drive method
//        double robotAngle =  angle - Math.PI / 4;
//        double frontLeft = power * Math.cos(robotAngle) + rotation;
//        double frontRight = power * Math.sin(robotAngle) - rotation;
//        double rearLeft = power * Math.sin(robotAngle) + rotation;
//        double rearRight = power * Math.cos(robotAngle) - rotation;
//
//        double biggest = 0;
//        if (Math.abs(frontRight) > biggest) {
//            biggest = Math.abs(frontRight);
//        }
//        if (Math.abs(rearLeft) > biggest) {
//            biggest = Math.abs(rearLeft);
//        }
//        if (Math.abs(rearRight) > biggest) {
//            biggest = Math.abs(rearRight);
//        }
//        if (Math.abs(frontLeft) > biggest) {
//            biggest = Math.abs(frontLeft);
//        }
//
//        power = Math.max(power, Math.abs(rotation));
//        if (biggest > 0) {
//            frontLeft = frontLeft / biggest * power;
//            frontRight = frontRight / biggest * power;
//            rearLeft = rearLeft / biggest * power;
//            rearRight = rearRight / biggest * power;
//        }
    ////        Logger.logFile("frontLeft:" + frontLeft);
    ////        Logger.logFile("frontRight:" + frontRight);
    ////        Logger.logFile("rearLeft:" + rearLeft);
    ////        Logger.logFile("rearRight:" + rearRight);
//        setMotorPower(frontLeft, frontRight, rearLeft, rearRight);        // TO FIX!!!
//    }

    public void setMotorPower(double flPower, double frPower, double rlPower, double rrPower) {
        try {
//            flMotor.setPower(flPower);
//            frMotor.setPower(frPower);
//            rlMotor.setPower(rlPower);
//            rrMotor.setPower(rrPower);
        } catch (Exception ex) {
            Logger.logFile("setMotorPower exception: " + ex);
            ex.printStackTrace();
        }
    }

    public void setMotorStopBrake(boolean brake) {
//        flMotor.setZeroPowerBehavior(brake ? DcMotor.ZeroPowerBehavior.BRAKE : DcMotor.ZeroPowerBehavior.FLOAT);
//        frMotor.setZeroPowerBehavior(brake ? DcMotor.ZeroPowerBehavior.BRAKE : DcMotor.ZeroPowerBehavior.FLOAT);
//        rlMotor.setZeroPowerBehavior(brake ? DcMotor.ZeroPowerBehavior.BRAKE : DcMotor.ZeroPowerBehavior.FLOAT);
//        rrMotor.setZeroPowerBehavior(brake ? DcMotor.ZeroPowerBehavior.BRAKE : DcMotor.ZeroPowerBehavior.FLOAT);
    }

    public void enableManualCaching(boolean enable) {
        expansionHub1.setBulkCachingMode((enable)?LynxModule.BulkCachingMode.MANUAL:LynxModule.BulkCachingMode.AUTO);
        if (expansionHub2!=null) {
            expansionHub2.setBulkCachingMode((enable)?LynxModule.BulkCachingMode.MANUAL:LynxModule.BulkCachingMode.AUTO);
        }
    }

    public void clearBulkCache() {  // we should rename this to LOOP later
        expansionHub1.clearBulkCache();
        if (expansionHub2!=null) {
            expansionHub2.clearBulkCache();
        }
        /*
        if (spindexer != null && !isAuto)
        {
            spindexer.updateSpindexerInfo(); // updates slot positions
            spindexer.updateSpindexerBallColors(); // reads colors
        }
        */
    }


    public void stopAll() {
        setMotorPower(0, 0, 0, 0);
        if (expansionHub2 != null) {
        }
    }

    public enum EncoderType {LEFT, RIGHT, HORIZONTAL}

    public int getEncoderCount(EncoderType encoderType) {
//        if (encoderType==EncoderType.LEFT) {
//            return flMotor.getCurrentPosition() * profile.pedroParam.leftEncoderDirection;
//        }
//        else if (encoderType==EncoderType.HORIZONTAL) {
//            return frMotor.getCurrentPosition() * profile.pedroParam.strafeEncoderDirection;
//        }
//        else if (encoderType==EncoderType.RIGHT) {
//            return rrMotor.getCurrentPosition() * profile.pedroParam.rightEncoderDirection;
//        }
        return -99999;
    }

    public double getGyroHeading() {
        YawPitchRollAngles orientation = imu.getRobotYawPitchRollAngles();
        return orientation.getYaw(AngleUnit.RADIANS);
    }

    public double getGyroVelocity() {
        AngularVelocity angularVelocity = imu.getRobotAngularVelocity(AngleUnit.RADIANS);
        return angularVelocity.zRotationRate;
    }

    public void resetImu() {
        Logger.logFile("org.firstinspires.ftc.teamcode.Robot.RobotHardware resetImu");
        RevHubOrientationOnRobot.LogoFacingDirection logoDirection = getRobotProfile().hardwareSpec.hubLogoDirection; // RevHubOrientationOnRobot.LogoFacingDirection.UP;
        RevHubOrientationOnRobot.UsbFacingDirection usbDirection = getRobotProfile().hardwareSpec.hubUsbDirection; // RevHubOrientationOnRobot.UsbFacingDirection.RIGHT;

        RevHubOrientationOnRobot orientationOnRobot = new RevHubOrientationOnRobot(logoDirection, usbDirection);

        // Now initialize the IMU with this mounting orientation
        // Note: if you choose two conflicting directions, this initialization will cause a code exception.
        imu.initialize(new IMU.Parameters(orientationOnRobot));
        imu.resetYaw();
    }

    RobotProfile getRobotProfile() {
        return profile;
    }

//    public int getFLMotorEncoderCnt() {
//        return this.flMotor.getCurrentPosition();
//    }
//
//    public int getFRMotorEncoderCnt() {
//        return this.frMotor.getCurrentPosition();
//    }
//
//    public int getRlMotorEncoderCnt() {
//        return this.rlMotor.getCurrentPosition();
//    }
//
//    public int getRRMotorEncoderCnt() {
//        return this.rrMotor.getCurrentPosition();
//    }

    public void isAutonomousCompleted(boolean isComplete){
        isAutonomousCompleted = isComplete;
    }

    public boolean getAutonomousJustRan(){
        return isAutonomousCompleted;
    }
    public void setEndAutoPos(Pose pos) {
        endAutoPos = pos;
    }

    public Pose getEndAutoPos() {
        return endAutoPos;
    }


    public void setDrivetrainBrake(boolean brake){
//        flMotor.setZeroPowerBehavior(brake ? DcMotor.ZeroPowerBehavior.BRAKE : DcMotor.ZeroPowerBehavior.FLOAT);
//        frMotor.setZeroPowerBehavior(brake ? DcMotor.ZeroPowerBehavior.BRAKE : DcMotor.ZeroPowerBehavior.FLOAT);
//        rrMotor.setZeroPowerBehavior(brake ? DcMotor.ZeroPowerBehavior.BRAKE : DcMotor.ZeroPowerBehavior.FLOAT);
//        rlMotor.setZeroPowerBehavior(brake ? DcMotor.ZeroPowerBehavior.BRAKE : DcMotor.ZeroPowerBehavior.FLOAT);

    }

}

