//package org.firstinspires.ftc.teamcode.Autonomous;
//
//import android.content.SharedPreferences;
//
//import com.pedropathing.follower.Follower;
//import com.pedropathing.ftc.FTCCoordinates;
//import com.pedropathing.geometry.BezierCurve;
//import com.pedropathing.geometry.BezierLine;
//import com.pedropathing.geometry.Pose;
//import com.pedropathing.paths.HeadingInterpolator;
//import com.pedropathing.paths.Path;
//import com.pedropathing.paths.PathChain;
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.util.RobotLog;
//
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.Robot.RobotFactory;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//import org.firstinspires.ftc.teamcode.RobotControl.ParallelComboTask;
//import org.firstinspires.ftc.teamcode.PedroPathing.PedroRunner;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotSleep;
//import org.firstinspires.ftc.teamcode.RobotControl.SequentialComboTask;
//import org.firstinspires.ftc.teamcode.RobotControl.TaskReporter;
//
//import java.util.ArrayList;
//import java.util.function.Supplier;
//
//@Autonomous(name="AutonomousTest", group="Test")
////@Disabled
//public class AutonomousGenericTest extends LinearOpMode {
//    RobotHardware robotHardware;
//    RobotProfile robotProfile;
//
//
//    ArrayList<RobotControl> taskList;
//    long loopCount = 0;
//    int countTasks = 0;
//
//    Follower drive;
//    RobotProfile.AutonParam param;
//    double maxPower=0.8;
//    boolean isRed;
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
//        Logger.logFile("OpMode - Autonomous Generic Test");
//
//        RobotFactory.reset();
//        robotHardware = RobotFactory.getRobotHardware(hardwareMap, robotProfile);
//        robotHardware.resetImu();
////        robotHardware.initAutoRotateOrder(RobotHardware.Pattern.PPG);
//    }
//
//    @Override
//    public void runOpMode() throws InterruptedException {
//        initRobot();
//        robotHardware.resetDriveAndEncoders();
//        robotHardware.setPwmRangeForServos();
//        drive = robotHardware.getMecanumDrive();
//        robotHardware.initRobotHardware(true);    // this should belong to individual test
//        SharedPreferences prefs = AutonomousOptions.getSharedPrefs(robotHardware.getHardwareMap());
//        String startPosMode = prefs.getString(AutonomousOptions.START_POS_MODES_PREF, AutonomousOptions.START_POS_MODES[0]);
//        isRed = startPosMode.startsWith("RED");
//
//        drive.setPose(new Pose(0,0,0));
////        Pose startingPoint = isRed ? getProfilePose("RED_NEAR_GOAL_START_POSE") : getProfilePose("BLUE_NEAR_GOAL_START_POSE");
////        drive.setPose(startingPoint);
//        Logger.logFile("set starting point, now get:"+robotHardware.getMecanumDrive().getPose());
//
//        param = robotProfile.autonParam;
//        taskList = new ArrayList<RobotControl>();
//        setupTaskList3();
//        Logger.logFile("hardcode set starting point, now get:"+robotHardware.getMecanumDrive().getPose());
//
//        int loopCnt = 0;
//        long loopStart = System.currentTimeMillis();
//        //robotHardware.setArmSlidePosition(200);
//        while (!isStopRequested() && !isStarted()) {
//            robotHardware.clearBulkCache();
//            robotHardware.getMecanumDrive().update();
//            Pose currPose = drive.getPose();
//            loopCnt++;
//            if (loopCnt % 100 == 0) {
//                telemetry.addData("LoopTPS", (loopCnt * 1000 / (System.currentTimeMillis() - loopStart)));
//                telemetry.addData("CurrPose", currPose);
//                telemetry.update();
//            }
//        }
//        TaskReporter.report(taskList);
//
//        if (taskList.size() > 0) {
//            taskList.get(0).prepare();
//        }
//
//        Pose pos = drive.getPose();
//        String status = "Main Task Loop started - Pose:" + pos + ","
//                + Math.toDegrees(pos.getHeading())
//                + " gyro:" + Math.toDegrees(robotHardware.getGyroHeading());
//        Logger.logFile(status);
//        long startTime = System.currentTimeMillis();
//        while (opModeIsActive()) {
//            robotHardware.clearBulkCache();
//            loopCount++;
////            drive.update();
////            pos = drive.getPose();
////            Logger.logFile("Pose:" + pos);
//            if (taskList.size() > 0) {
//                taskList.get(0).execute();
//                if (taskList.get(0).isDone()) {
//                    pos = drive.getPose();
//                    Logger.logFile("current pos:"+pos);
//                    status = "Main Task Loop started - Pose:" + pos + ","
//                            + Math.toDegrees(pos.getHeading());
//                    Logger.logFile(status);
//                    taskList.get(0).cleanUp();
//                    taskList.remove(0);
//                    countTasks++;
//                    telemetry.update();
//                    if (taskList.size() > 0) {
//                        taskList.get(0).prepare();
//                    }
//                }
//            }
//        }
//        try {
//            Logger.flushToFile();
//        } catch (Exception ex) {
//            ex.printStackTrace();
//        }
//    }
//
//    void setupTaskList() {
//        Pose beginPose = new Pose(0, 0, 0);
//        Follower drive = robotHardware.getMecanumDrive();
//
//        double DISTANCE = 60;
//        Path p1 = new Path(new BezierLine(new Pose(0,0), new Pose(0, DISTANCE)));
//        p1.setConstantHeadingInterpolation(0);
//        PedroRunner pr1 = new PedroRunner(drive, "Foward", p1);
//        taskList.add(pr1);
//        taskList.add(new RobotSleep(5000));
//        Path p2 = new Path(new BezierLine(new Pose(0, DISTANCE), new Pose(0,0)));
//        p2.setConstantHeadingInterpolation(0);
//        PedroRunner pr2 = new PedroRunner(drive, "Back", p2);
//        taskList.add(pr2);
//        taskList.add(new RobotSleep(1000));
//    }
//
//    void setupTaskList0() {
//        Pose beginPose = new Pose(82.5, 10.5, Math.toRadians(-110));
//        Pose pose1 = new Pose(133, 21, Math.toRadians(-75));
//        Pose pose2 = new Pose(136, 9, Math.toRadians(-75));
//        Pose pose3 = new Pose(82.5, 10.5, Math.toRadians(-110));
//
//        Follower drive = robotHardware.getMecanumDrive();
//        drive.setPose(beginPose);
//        robotHardware.setMotorStopBrake(true);
////        Pose botPose = robotHardware.getLLBotPose();
////        drive.setPose(beginPose);
////        taskList.add(new RobotSleep(1000));
//
//        Path p1 = new Path(new BezierLine(beginPose, pose1));
//        p1.setLinearHeadingInterpolation(beginPose.getHeading(), pose1.getHeading());
//        PedroRunner pr1 = new PedroRunner(drive, "Path p1", p1);
//        taskList.add(pr1);
//
//        Path p2 = new Path(new BezierLine(pose1, pose2));
//        p1.setLinearHeadingInterpolation(pose1.getHeading(), pose2.getHeading());
//        PedroRunner pr2 = new PedroRunner(drive, "Path p2", p2,0.25);
//
//        ParallelComboTask paraIntake1 = new ParallelComboTask();
//        taskList.add(paraIntake1);
//
//        Path p3 = new Path(new BezierLine(pose2, pose3));
//        p1.setLinearHeadingInterpolation(pose2.getHeading(), pose3.getHeading());
//        PedroRunner pr3 = new PedroRunner(drive, "Path p3", p3,0.25);
//
//        SequentialComboTask s = new SequentialComboTask();
//        ParallelComboTask paraShoot = new ParallelComboTask();
//        paraShoot.add(pr3);
//        s.add(paraShoot);
////        s.add(new AllPatternShootTask(robotHardware, robotProfile,  robotHardware.getRandomizationPattern(), false, 2));
//        taskList.add(s);
//    }
//    void setupTaskList1() {
//        Pose beginPose = new Pose(0, 0, 0);
//        Pose pose1 = new Pose(24,12, Math.toRadians(45));
//        Pose pose2 = new Pose(72,0, Math.toRadians(-90));
//        Follower drive = robotHardware.getMecanumDrive();
//
//        Path p1 = new Path(new BezierLine(beginPose, pose1));
//        p1.setLinearHeadingInterpolation(0, Math.toRadians(45));
//        PedroRunner pr1 = new PedroRunner(drive, "PathUp", p1);
//        taskList.add(pr1);
//        taskList.add(new RobotSleep(1000));
//        Path p2 = new Path(new BezierLine(pose1, pose2));
//        p2.setLinearHeadingInterpolation(Math.toRadians(45), Math.toRadians(-90));
//        PedroRunner pr2 = new PedroRunner(drive, "PathTurn", p2);
//        taskList.add(pr2);
//        taskList.add(new RobotSleep(1000));
//        Path p3 = new Path(new BezierLine(pose2, beginPose));
//        p3.setLinearHeadingInterpolation(Math.toRadians(-90), 0);
//        PedroRunner pr3 = new PedroRunner(drive, "PathBack", p3);
//        taskList.add(pr3);
//        taskList.add(new RobotSleep(1000));
//    }
//
//    void setupTaskList2() {
//        // Demo of Non-Stop continuous intake, just keep moving
//        Pose startPose = new Pose(0,0,0);
//        Pose endPose = new Pose(30, 0, 0);
//        robotHardware.getMecanumDrive().setPose(startPose);
//        taskList.add(new RobotSleep(1000));
//        Path p = new Path(new BezierCurve(startPose, endPose));
//        p.setConstantHeadingInterpolation(0);
//        ParallelComboTask par = new ParallelComboTask();
//        par.add(new PedroRunner(robotHardware.getMecanumDrive(), "TestPick", p, 0.2));
//        taskList.add(par);
//    }
//
//    void setupTaskList3() {
//        Pose startingPoint = isRed ? getProfilePose("RED_NEAR_GOAL_START_POSE") : getProfilePose("BLUE_NEAR_GOAL_START_POSE");
//        Pose beginPose_PP = FTCCoordinates.INSTANCE.convertToPedro(startingPoint);
//        Pose pose_score_goal_from_goal = isRed ? getProfilePose("RED_SCORE_FROM_GOAL_POSE") : getProfilePose("BLUE_SCORE_FROM_GOAL_POSE");
//        Pose pose_score_goal_from_goal_PP = FTCCoordinates.INSTANCE.convertToPedro(pose_score_goal_from_goal);
//
//        Pose pick_PGP_1 = isRed ? getProfilePose("RED_PGP_POSE_1") : getProfilePose("BLUE_PGP_POSE_1");
//        Pose pick_PGP_PP_1 = FTCCoordinates.INSTANCE.convertToPedro(pick_PGP_1);
//
//        Pose pick_PGP_1_cp= new Pose(85,75);//isRed ? getProfilePose("RED_PGP_POSE_3") : getProfilePose("BLUE_PGP_POSE_3");
//
//        Pose pick_PGP_2 = isRed ? getProfilePose("RED_PGP_POSE_2") : getProfilePose("BLUE_PGP_POSE_2");
//        Pose pick_PGP_PP_2 = FTCCoordinates.INSTANCE.convertToPedro(pick_PGP_2);
//
//        Pose pick_PGP_5 = isRed ? getProfilePose("RED_PGP_POSE_5") : getProfilePose("BLUE_PGP_POSE_5");
//        Pose pick_PGP_PP_5 = FTCCoordinates.INSTANCE.convertToPedro(pick_PGP_5);
//
//        Pose pick_PGP_3_cp= isRed ? new Pose(102,63.5): new Pose();//isRed ? getProfilePose("RED_PGP_POSE_3") : getProfilePose("BLUE_PGP_POSE_3");
//        Pose pick_PGP_3 = isRed ? getProfilePose("RED_PGP_POSE_3") : getProfilePose("BLUE_PGP_POSE_3");
//        Pose pick_PGP_PP_3 = FTCCoordinates.INSTANCE.convertToPedro(pick_PGP_3);
//        Pose pick_PGP_4 = isRed ? getProfilePose("RED_PGP_POSE_4") : getProfilePose("BLUE_PGP_POSE_4");
//        Pose pick_PGP_PP_4 = FTCCoordinates.INSTANCE.convertToPedro(pick_PGP_4);
//
//        Path pc_PGP_a = new Path(new BezierLine(beginPose_PP, pose_score_goal_from_goal_PP));
//        pc_PGP_a.setLinearHeadingInterpolation(beginPose_PP.getHeading(), pose_score_goal_from_goal_PP.getHeading());
//        PedroRunner r2_0 = new PedroRunner(drive, "Goal_Shoot_From_Goal_Path_1", pc_PGP_a,0.95);
//
//        PathChain pc_PGP_b = drive.pathBuilder()
//                .addPath(new Path(new BezierCurve(pose_score_goal_from_goal_PP, pick_PGP_1_cp, pick_PGP_PP_1)))
//                .setLinearHeadingInterpolation(pose_score_goal_from_goal_PP.getHeading(), pick_PGP_PP_1.getHeading(), 0.8)
//                .addParametricCallback(0.1, () -> {
//                    drive.setMaxPower(0.95);
//                })
//                .addPath(new Path(new BezierCurve(pick_PGP_PP_1, pick_PGP_PP_2)))
//                .setLinearHeadingInterpolation(pick_PGP_PP_1.getHeading(), pick_PGP_PP_2.getHeading(), 0.8)
//                .addParametricCallback(0.1, () -> {
//                    drive.setMaxPower(0.45);
//                })
//                .build();
//        PedroRunner r2_1 = new PedroRunner(drive, "Goal_Shoot_From_Goal_Path_1", pc_PGP_b);
//
//        Supplier<PathChain> pc_PGP_c = () -> drive.pathBuilder()
//                .addPath(new Path(new BezierCurve(drive::getPose, pick_PGP_PP_5)))
//                .setHeadingInterpolation(HeadingInterpolator.linearFromPoint(drive::getHeading, pick_PGP_PP_5.getHeading(), 0.8))
//                .build();
//        PedroRunner r2_2 = new PedroRunner(drive, "From_PGP_Path, go back to shoot", pc_PGP_c,1);
//
//        PathChain pc_PGP_d = drive.pathBuilder()
//                .addPath(new Path(new BezierCurve(pick_PGP_PP_5, pick_PGP_3_cp, pick_PGP_PP_3)))
//                .setLinearHeadingInterpolation(pick_PGP_PP_5.getHeading(), pick_PGP_PP_3.getHeading(), 0.8)
//                .addParametricCallback(0.1, () -> {
//                    drive.setMaxPower(0.95);//0.85
//                })
//                .addPath(new Path(new BezierCurve(pick_PGP_PP_3,pick_PGP_PP_4)))
//                .setLinearHeadingInterpolation(pick_PGP_PP_3.getHeading(), pick_PGP_PP_4.getHeading(), 0.8)
//                .addParametricCallback(0.1, () -> {
//                    drive.setMaxPower(0.95);
//                })
//                .build();
//        PedroRunner r2_3 = new PedroRunner(drive, "From_PGP_Path_GATE, open gate ", pc_PGP_d);
//
//        PathChain pc_PGP_e = drive.pathBuilder()
//                .addPath(new Path(new BezierCurve(pick_PGP_PP_3,pick_PGP_PP_4)))
//                .setLinearHeadingInterpolation(pick_PGP_PP_3.getHeading(), pick_PGP_PP_4.getHeading(), 0.8)
//                .addParametricCallback(0.1, () -> {
//                    drive.setMaxPower(0.95);
//                })
//                .build();
//        PedroRunner r2_4 = new PedroRunner(drive, "From_PGP_Path_GATE, gate pickup", pc_PGP_e, true, robotHardware);
//
//        taskList.add(r2_0);
//        taskList.add(r2_1);
////        taskList.add(new RobotSleep(2000));
//        taskList.add(r2_2);
//        taskList.add(r2_3);
////        taskList.add(r2_4);
////        taskList.add(new RobotSleep(1000));
////        taskList.add(new AllPatternShootTask(robotHardware, robotProfile, true));
//
////        taskList.add(new AllPatternShootTask_new(robotHardware, robotProfile));
////        taskList.add(new AllPatternShootTask(robotHardware, robotProfile, 3));
//    }
//
//    Pose getProfilePose(String name) {
//        RobotProfile.AutoPose ap = robotProfile.poses.get( name );
//        if (ap==null) {
//            Logger.logFile("Pose entry " + robotProfile.poses.get(name ) +
//                    " OR " + robotProfile.poses.get(name +  " not available"));
//            return null;
//        }
//        Logger.logFile("name:"+name + ", pose:"+ap.x +", "+ap.y + ", "+ap.heading);
//        Pose newPose = new Pose(ap.x, ap.y, Math.toRadians(ap.heading));
//        Logger.logFile("PP pose:"+FTCCoordinates.INSTANCE.convertToPedro(newPose));
//        return newPose;
////        return new Pose(ap.x, ap.y, Math.toRadians(ap.heading));
//    }
//}
