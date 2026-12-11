package org.firstinspires.ftc.teamcode.TestFolder;

import static org.firstinspires.ftc.teamcode.PedroPathing.Tuning.follower;

import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.Robot.Logger;
import org.firstinspires.ftc.teamcode.Robot.RobotFactory;
import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
import org.firstinspires.ftc.teamcode.RobotControl.ParallelComboTask;
import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
import org.firstinspires.ftc.teamcode.RobotControl.SequentialComboTask;

import java.io.File;
import java.util.Arrays;


@TeleOp(name="Jonah OpMode", group="Main")
//@Disabled
public class TestOp_Jonah extends OpMode {
    RobotHardware robotHardware;
    RobotProfile robotProfile;
    RobotControl currentTask = null, newTask = null;
    long loopCnt, firstLoopTime, maxLoopTimeMsec, prevLoopTime;
    double headingCorrection = 0, turnPower;

    long lastPosUpdateTime = 0;
    double lastPosUpdateVelocity = 100;

    SequentialComboTask powerDown;
    ParallelComboTask shortDistancePatternShootCombo;
    boolean a_1_Pressed;
    boolean dtStopValue = false;
    boolean isHold;
    Pose startingPos;
    Path forwards, backwards;
    boolean jamie = false;
    double decimal;
    DcMotorEx BLmotor, BRmotor;


    @Override
    public void init() {
        try {
            robotProfile = RobotProfile.loadFromFile(new File("/sdcard/FIRST/profileA.json"));
            robotHardware = RobotFactory.getRobotHardware(hardwareMap, robotProfile);
            robotHardware.initRobotHardware(false);
            loopCnt = 0;
            BLmotor = hardwareMap.get(DcMotorEx.class, "BLmotor");
            BRmotor = hardwareMap.get(DcMotorEx.class, "BRmotor");
            robotHardware.resetDriveAndEncoders();
            robotHardware.setDrivetrainBrake(true);
            headingCorrection = 0;
            setupCombos();
            robotHardware.setPwmRangeForServos();
            robotHardware.isAuto = true;
            follower = robotHardware.getMecanumDrive();
            Logger.logFile("imu in Zolo:"+robotHardware.imu.getRobotYawPitchRollAngles().getYaw());


        }
        catch (Exception e) {
            String stackTrace = Arrays.toString(e.getStackTrace());
            Logger.logFile("Zolo init exception - " + stackTrace);
            System.out.println(stackTrace);
        }

        Logger.logFile("Zolo init sequence end");
    }
    public void start(){
        Logger.logFile("---start teleop drive - " + (robotHardware.isRedTeam?"RED":"BLUE"));
        follower = robotHardware.getMecanumDrive();
        if (robotHardware.getEndAutoPos()!=null){
            startingPos = robotHardware.getEndAutoPos();
            Logger.logFile("Auto end heading:" + Math.toDegrees(startingPos.getHeading()));
        }
        else{
            startingPos = new Pose(0,0, robotHardware.isRedTeam?Math.PI/2:-Math.PI/2);
            Logger.logFile("AUTO END POS NULL, New start heading: " + Math.toDegrees(startingPos.getHeading()));
        }
        follower.setPose(startingPos);
        follower.setMaxPower(robotProfile.pedroParam.maxPower);
        robotHardware.mecanumDrive.startTeleopDrive(true);
        robotHardware.setDrivetrainBrake(true);
        firstLoopTime = System.currentTimeMillis();
        maxLoopTimeMsec = 0;
        prevLoopTime = 0;
    }


    /**
     * Main loop for the code
     */
    @Override
    public void loop() {
        loopCnt++;
        DcMotorEx BLmotor, BRmotor;

        long currentLoopTime = System.currentTimeMillis();
        if (loopCnt > 5) {
            long loopTime = currentLoopTime - prevLoopTime;
            if (loopTime > maxLoopTimeMsec) {
                maxLoopTimeMsec = loopTime;
            }
        }
        prevLoopTime = currentLoopTime;
        robotHardware.clearBulkCache();

        if (currentTask != null) {
            if (gamepad1.options && gamepad1.dpad_up) {
                currentTask.cleanUp();
                currentTask = null;
            }
            else {
                currentTask.execute();
                if (currentTask.isDone()) {
                    currentTask.cleanUp();
                    Logger.logFile("TaskComplete: " + currentTask);
                    currentTask = null;
                }
            }
        }
        if (!jamie){
            BRmotor.setPower(.1);
            BLmotor.setPower(.1);
            jamie = true;
        }

//           handleMovement();

        telemetry.addData("Current Task ", currentTask);
        telemetry.addLine();
        telemetry.addData("Time Per Loop (ms) ",  (currentLoopTime - firstLoopTime) / loopCnt);
        telemetry.addData("loops per second ",  (double) loopCnt / (currentLoopTime - firstLoopTime) * 1000);
        telemetry.addData(" MAX Loop Time (ms) ", maxLoopTimeMsec);
        ///  comment it out for faster cycle times !!!!!!!!!!!!
//        float[] hsv = robotHardware.getColorSensorHSVValue();
//        telemetry.addData("HSV ", hsv[0] + " - " + hsv[1] + " - " + hsv[2] );
//        double[] rgba = robotHardware.getBallColorRgboNorm();
//        telemetry.addData("RGBO ", rgba[0] + " - " + rgba[1] + " - " + rgba[2] );
//        telemetry.addData("Proximity value (IR light detected) [0, 1]: ", robotHardware.getColorSensorProximityValue());
//        telemetry.addData("Ball color (Barbara's): ", robotHardware.getBallColor());
//        telemetry.addData("Ball color (Proximity + Hue): ", robotHardware.getBallColorByProximityAndHsv());
//         ////////////////////////////////////////
//        telemetry.addData("position", follower.getPose());
//        telemetry.addData("x:", follower.getPose().getX());
//        telemetry.addData("y:", follower.getPose().getY());
//        telemetry.addData("heading", follower.getPose().getHeading());

//        telemetry.addData("Follower start pos", startingPos.toString());
//        telemetry.addData("Follower start heading", startingPos.getHeading());
//        telemetry.addData("Follower current pos", follower.getPose().toString());
//        telemetry.addData("Follower current heading", follower.getPose().getHeading());
//        telemetry.addData("spindexer volt ", robotHardware.getSpindexerRotVolt());
//        telemetry.addData("spindexer deg ", robotHardware.getSpindexerRotDeg());
//        telemetry.addData("initial pos ", robotHardware.initialSpindexerRotPosVolts);
//        telemetry.addLine();
//        telemetry.addData("Flywheel target ", robotHardware.getFlywheelTargetRPM());
//        telemetry.addData("flywheel rpm ", robotHardware.getFlywheelRPM());
//        telemetry.addData("Shooting Distance", robotHardware.getShootDistance());

//        telemetry.addLine().addData("Ball intake is detected:", robotHardware.spindexer.isBallIntakeDetected());
//        telemetry.addLine().addData("Closest intake slot: ", robotHardware.spindexer.spindexerInfo.getClosestIntakeSlotInfo());
//        telemetry.addData("Slot1 Color", robotHardware.getBallColorByProximityAndHsv(0));
        telemetry.update();
    }



    /**
     * Joystick Driving Controls
     * Left bumper for slow motion
     * Left trigger to enable field mode, right trigger to enable robot-oriented mode
     */
    private void handleMovement() {
        // Always use field-centric mode (false = field-centric in Pedro Pathing - parameter is "headingLock")
        float leftStickY = gamepad1.left_stick_y;
        float leftStickX = gamepad1.left_stick_x;
        float rightStickX = gamepad1.right_stick_x;
        if (gamepad1.left_trigger > 0.2) {
            leftStickY *= 0.4;
            leftStickX *= 0.4;
            rightStickX *= 0.4;
        }
       if (Math.abs(leftStickX)<0.1 &&
                Math.abs(leftStickY)<0.1 && Math.abs(rightStickX)<0.1) {
            leftStickX = rightStickX = leftStickY = 0;
        }

        follower.setTeleOpDrive(
                -leftStickY * (robotHardware.isRedTeam?1:-1),
                -leftStickX* (robotHardware.isRedTeam?1:-1),
                -rightStickX,
                false // Field Centric (false means use heading from localizer)
        );

        follower.update();

        if (gamepad1.options && gamepad1.dpad_right) {
                //robotHardware.resetImu();
                follower.setPose(new Pose(0,0,Math.PI/2));
                headingCorrection = 0;
                robotHardware.imuAngleOffset = -Math.PI / 2;
                robotHardware.fieldMode = true;
        }
    }


    @Override
    public void stop() {
        robotHardware.stopAll();
        try {
            Logger.logFile("DriverOpMode stop() called");
            //robotVision.deactivateNavigationTarget();
            Logger.flushToFile();
        }
        catch (Exception e) {
            System.out.println(Arrays.toString(e.getStackTrace()));
        }
    }


    /**
     * Define combo task for driver op mode
     */
    void setupCombos() {
//        shortDistancePatternShootCombo = new ParallelComboTask();
////        shortDistancePatternShootCombo.add(new FlywheelTask(robotHardware,robotProfile,3000, false, false,0, true));//3000-12.8V_goal, 3050-12.6V_goal
//        shortDistancePatternShootCombo.add(new RotationBeforeShootTask(robotHardware,  RotationBeforeShootTask.Mode.DRIVER_2P1G_SHOOT));
//        shortDistancePatternShootCombo.add(new AllPatternShootTask_new(robotHardware, robotProfile));
//        shortDistancePatternShootCombo.setTaskName("shortDistancePatternShootCombo");


    }
}

