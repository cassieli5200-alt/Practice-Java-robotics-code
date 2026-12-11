//package org.firstinspires.ftc.teamcode.Autonomous_Test;
//
//import android.content.SharedPreferences;
//
//import com.bylazar.telemetry.PanelsTelemetry;
//import com.bylazar.telemetry.TelemetryManager;
//import com.pedropathing.follower.Follower;
//import com.pedropathing.geometry.Pose;
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.util.RobotLog;
//
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.Robot.RobotFactory;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//import org.firstinspires.ftc.teamcode.RobotControl.TaskReporter;
//
//import java.util.ArrayList;
//
//@Autonomous(name="H Autonomous", group="Main")
//public class H_AutonomousGeneric extends LinearOpMode {
//
//    RobotHardware robotHardware;
//    RobotProfile robotProfile;
//
//    ArrayList<RobotControl> taskList;
//
//    long loopCount = 0;
//    int countTasks = 0;
//    boolean isRedAlliance = false;
//    SharedPreferences prefs;
//    Pose startingPose;
//    Follower mecanumDrive;
//    RobotProfile.AutonParam param;
//    private TelemetryManager panelsTelemetry;
//
//    public void initRobot() {
//        try {
//            robotProfile = RobotProfile.loadFromFile();
//        }
//        catch (Exception e) {
//            RobotLog.e("RobotProfile reading exception" + e);
//        }
//
//        Logger.init();
//        Logger.logFile("OpMode - Newton Autonomous");
//
//        RobotFactory.reset();
//        robotHardware = RobotFactory.getRobotHardware(hardwareMap, robotProfile);
//        robotHardware.initRobotHardware(true);
//        robotHardware.initMecanumDrive();
//        Logger.logFile("Init completed");
//        panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();
//        panelsTelemetry.debug("Status", "Initialized");
//        panelsTelemetry.update(telemetry);
//    }
//
//    @Override
//    public void runOpMode() throws InterruptedException {
//        initRobot();
//        robotHardware.setMotorStopBrake(false); // so we can adjust the robot
//        robotHardware.enableManualCaching(false);
//        robotHardware.clearBulkCache();
//        robotHardware.resetDriveAndEncoders();
//        robotHardware.setPwmRangeForServos();
//
//        panelsTelemetry.debug("X", robotHardware.getMecanumDrive().getPose().getX());
//        panelsTelemetry.debug("Y", robotHardware.getMecanumDrive().getPose().getY());
//        panelsTelemetry.debug("Heading", robotHardware.getMecanumDrive().getPose().getHeading());
//        panelsTelemetry.update(telemetry);
//
//        prefs = H_AutonomousOptions.getSharedPrefs(robotHardware.getHardwareMap());
//        String startPosMode = prefs.getString(H_AutonomousOptions.START_POS_MODES_PREF, H_AutonomousOptions.START_POS_MODES[0]);
//        String startDelay = prefs.getString(H_AutonomousOptions.START_DELAY_PREF, H_AutonomousOptions.START_DELAY[0]);
//        long loopStart = System.currentTimeMillis();
//        long loopCnt = 0;
//        if (startPosMode.startsWith("RED"))
//            isRedAlliance = true;
//
//        //startingPose = robotProfile.getProfilePoseForAuto2(startPosMode + "_START_POSE" );
//        startingPose = new Pose(110.62068965517241,134.46734943155124,Math.toRadians(-90));
//        robotHardware.imuAngleOffset = isRedAlliance?-Math.PI/2:Math.PI/2;
//       // Pose startingPose_pp = FTCCoordinates.INSTANCE.convertToPedro(startingPose);
//        robotHardware.getMecanumDrive().setPose(startingPose);
//        robotHardware.getMecanumDrive().setStartingPose(startingPose);
//
//        while (!isStopRequested() && !isStarted()) {
//            robotHardware.getMecanumDrive().update();
//            Pose currPose = robotHardware.getMecanumDrive().getPose();
//            loopCnt++;
//            if (loopCnt % 100 == 0) {
//                telemetry.addData("Start Position", startPosMode);
//                telemetry.addData("Start Pose2d", startingPose);
//                telemetry.addData("CurrPose", currPose);
//                telemetry.addData("LoopTPS", (loopCnt * 1000 / (System.currentTimeMillis() - loopStart)));
//                telemetry.update();
//            }
//        }
//        robotHardware.isAuto = true;
//        H_AutonomousTaskBuilder builder = new H_AutonomousTaskBuilder(robotHardware, robotProfile, startingPose, this);
//        taskList = builder.buildTaskList();
//        Logger.logFile("taskList size:"+taskList);
//        TaskReporter.report(taskList);
//        Logger.logFile("Task list items: " + taskList.size());
//
//        robotHardware.resetDriveAndEncoders();
//        robotHardware.getMecanumDrive().setPose(startingPose);
//        Logger.logFile("START Autonomous " + startPosMode);
//        Pose pos = robotHardware.getMecanumDrive().getPose();
//        String statusTest1 = "Main Task Loop started - Pose:" + pos + ","
//                + Math.toDegrees(pos.getHeading())
//                + " gyro:" + Math.toDegrees(robotHardware.getGyroHeading());
//        Logger.logFile(statusTest1);
//        Logger.flushToFile();
//        System.gc();    // Garbage collection
//
//        if (!taskList.isEmpty()) {
//            taskList.get(0).prepare();
//        }
//        robotHardware.setMotorStopBrake(false);
//        robotHardware.enableManualCaching(false);
//        robotHardware.clearBulkCache();
//
//        // run until the end of the match (driver presses STOP)
//        while (opModeIsActive()) {  // && !taskList.isEmpty()
//            loopCount++;
//            robotHardware.clearBulkCache();
//            //robotHardware.getMecanumDrive().update();
//
//            if (!taskList.isEmpty()) {
//                taskList.get(0).execute();
//                if (taskList.get(0).isDone()) {
////                    String status = "MainTaskComplete: " + taskList.get(0) + " Pose:" + robotHardware.getMecanumDrive().getPose() //+ robotHardware.getMecanumDrive().getPose().getX() +
//////                            robotHardware.getMecanumDrive().getPose().getY()
////                            + ", heading in degrees:"+Math.toDegrees(robotHardware.getMecanumDrive().getPose().getHeading())
////                            + " gyro in degrees:" + Math.toDegrees(robotHardware.getGyroHeading());
//                    pos = robotHardware.getMecanumDrive().getPose();
//                    Logger.logFile("current pos:"+pos);
//                    String status = "Main Task Loop at - Pose:" + pos + ","
//                            + Math.toDegrees(pos.getHeading())
//                            + " gyro:" + Math.toDegrees(robotHardware.getGyroHeading());
//
//                    //RobotLog.ii("RobotTask", status);
//                    Logger.logFile(status);
//
//                    taskList.get(0).cleanUp();
//                    taskList.remove(0);
//
//                    countTasks++;
//                    telemetry.update();
//
//                    if (!taskList.isEmpty()) {
//                        RobotControl task = taskList.get(0);
//                        task.prepare();
//                        //RobotLog.ii("RobotTask", "TaskPrepare " + task);
//                    }
//                }
//            }
//        }
//        try {
////            robotHardware.isAutonomousCompleted(true);
//            Logger.logFile("Autonomous - Final Location:" + robotHardware.getMecanumDrive().getPose());
//            robotHardware.setEndAutoPos(robotHardware.getMecanumDrive().getPose());
//            Logger.flushToFile();
//        } catch (Exception ex) {
//            Logger.logFile("Caught exception while exiting...");
//            Logger.flushToFile();
//        }
//        robotHardware.stopAll();
////        robotHardware.getRobotVisionLegacy().stopStreaming();
////        robotHardware.getRobotVisionLegacy().close();
//        robotHardware.setMotorStopBrake(false);
//    }
//
//
//}