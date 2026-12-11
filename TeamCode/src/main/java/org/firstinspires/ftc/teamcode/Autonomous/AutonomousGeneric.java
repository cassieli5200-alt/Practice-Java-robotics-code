//package org.firstinspires.ftc.teamcode.Autonomous;
//
//import android.content.SharedPreferences;
//
//import com.pedropathing.follower.Follower;
//import com.pedropathing.ftc.FTCCoordinates;
//import com.pedropathing.geometry.Pose;
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
////import com.qualcomm.robotcore.hardware.VoltageSensor;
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
//@Autonomous(name="Newton Autonomous", group="Main")
//public class AutonomousGeneric extends LinearOpMode {
//
//    RobotHardware robotHardware;
//    RobotProfile robotProfile;
//
//    ArrayList<RobotControl> taskList;
//
//    long loopCount = 0;
//    int countTasks = 0;
//    boolean isRedAlliance = false, isLeftYellow;
//    SharedPreferences prefs;
//    Pose startingPose;
//    Follower mecanumDrive;
//    RobotProfile.AutonParam param;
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
//        prefs = AutonomousOptions.getSharedPrefs(robotHardware.getHardwareMap());
//        String startPosMode = prefs.getString(AutonomousOptions.START_POS_MODES_PREF, AutonomousOptions.START_POS_MODES[0]);
//        String startDelay = prefs.getString(AutonomousOptions.START_DELAY_PREF, AutonomousOptions.START_DELAY[0]);
//        long loopStart = System.currentTimeMillis();
//        boolean isLongShoot = startPosMode.contains("LONG");
//        long loopCnt = 0;
//        if (startPosMode.startsWith("RED"))
//            isRedAlliance = true;
//        startingPose = robotProfile.getProfilePose(startPosMode + "_START_POSE");
//        robotHardware.imuAngleOffset = isRedAlliance ? -Math.PI / 2 : Math.PI / 2;
//        Pose startingPose_pp = FTCCoordinates.INSTANCE.convertToPedro(startingPose);
//        robotHardware.getMecanumDrive().setPose(startingPose_pp);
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
//
//
//        AutonomousTaskBuilder builder = new AutonomousTaskBuilder(robotHardware, robotProfile, startingPose, this);
//        taskList = builder.buildTaskList();
//        Logger.logFile("taskList size:"+taskList);
//        TaskReporter.report(taskList);
//        Logger.logFile("Task list items: " + taskList.size());
//
//        robotHardware.resetDriveAndEncoders();
////        robotHardware.getMecanumDrive().setPose(startingPose);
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
//        // Regardless, open the clamp to save the servo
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