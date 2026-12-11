//package org.firstinspires.ftc.teamcode.Autonomous_Test;
//
//
//import android.content.SharedPreferences;
//
//import com.pedropathing.follower.Follower;
//import com.pedropathing.geometry.BezierCurve;
//import com.pedropathing.geometry.BezierLine;
//import com.pedropathing.geometry.Pose;
//import com.pedropathing.paths.PathChain;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.util.RobotLog;
//
//import org.firstinspires.ftc.teamcode.RobotControl.Intake.CheckIncomingBallTask;
//import org.firstinspires.ftc.teamcode.RobotControl.Intake.SimpleIntakeTask;
//import org.firstinspires.ftc.teamcode.RobotControl.ParallelComboTask;
//import org.firstinspires.ftc.teamcode.PedroPathing.PedroRunner;
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotSleep;
//import org.firstinspires.ftc.teamcode.RobotControl.SequentialComboTask;
//import org.firstinspires.ftc.teamcode.RobotControl.Shooting.AimOnlyTask;
//import org.firstinspires.ftc.teamcode.RobotControl.Shooting.AllPatternShootTask;
//import org.firstinspires.ftc.teamcode.RobotControl.Shooting.ContinuousSpindexerShootTask;
//import org.firstinspires.ftc.teamcode.RobotControl.Shooting.ContinuousSpindexerShootTask_Auto;
//import org.firstinspires.ftc.teamcode.RobotControl.Shooting.FlywheelTask;
//import org.firstinspires.ftc.teamcode.RobotControl.Shooting.RotationBeforeShootTask;
//
//import java.util.ArrayList;
//import java.util.function.Supplier;
//
//
//public class H_AutonomousTaskBuilder {
//    RobotProfile robotProfile;
//    RobotHardware robotHardware;
//    ArrayList<RobotControl> taskList = new ArrayList<>();
//    Follower mecanumDrive;
//    String startDelayString = "", startPosMode, parkingPosition;
//    boolean isRed, isGoalSide, openGate, isRow2StartFirst, isPickup_PPG, isPickup_PGP, isPickup_GPP, isPickup_ALL, isPickup_CORNER,
//            isLongShoot, isOpenGate, isOpenGateRow2, isPickup_RANDOMLY_BASE_WALL;
//    Pose startingPose;
//    int startDelay, defaultPathTimeout, gatePathTimeout;
//    Supplier<PathChain> pc_RED_GOAL_startToShoot, pc_RED_GOAL_toRow1, pc_RED_GOAL_toShoot2, pc_RED_GOAL_toRow2, pc_RED_GOAL_toGate, pc_RED_GOAL_gateToShoot, pc_RED_GOAL_row1ToRow1In, pc_RED_GOAL_row2ToRow2In, pc_RED_GOAL_toGateIntake;
//    PedroRunner runner_RED_GOAL_startToShoot, runner_RED_GOAL_toRow1, runner_RED_GOAL_toShoot2, runner_RED_GOAL_toRow2, runner_RED_GOAL_toGate, runner_RED_GOAL_gateToShoot, runner_RED_GOAL_row1ToRow1In, runner_RED_GOAL_row2ToRow2In, runner_RED_GOAL_toGateIntake;
//    RobotProfile.Auto2Param param;
//    PathChain pc_PPG;
//    OpMode opMode;
//    double pathSpeed, gatePathSpeed;
//
//    public H_AutonomousTaskBuilder(RobotHardware robotHardware, RobotProfile robotProfile, Pose startingPose, OpMode opMode) {
//        this.robotHardware = robotHardware;
//        this.robotProfile = robotProfile;
//        mecanumDrive = robotHardware.getMecanumDrive();
//        this.startingPose = startingPose;
//        param = robotProfile.auto2Param;
//        this.opMode = opMode;
//        pathSpeed = robotProfile.auto2Param.pathSpeed;
//        gatePathSpeed = robotProfile.auto2Param.gatePathSpeed;
//        defaultPathTimeout = robotProfile.auto2Param.defaultPathTimeout;
//        gatePathTimeout = robotProfile.auto2Param.gatePathTimeout;
//    }
//
//    public ArrayList<RobotControl> buildTaskList() {
//        try {
//            SharedPreferences prefs = H_AutonomousOptions.getSharedPrefs(robotHardware.getHardwareMap());
//            startDelayString = prefs.getString(H_AutonomousOptions.START_DELAY_PREF, H_AutonomousOptions.START_DELAY[0]).substring(0, 1);
//            startDelay = Integer.parseInt(startDelayString);
//            startPosMode = prefs.getString(H_AutonomousOptions.START_POS_MODES_PREF, H_AutonomousOptions.START_POS_MODES[0]);
////            isPickup_PPG = prefs.getString(H_AutonomousOptions.PICKUP_PPG_PREF, H_AutonomousOptions.PICKUP_PPG[0]).equals("TRUE");
////            isPickup_PGP = prefs.getString(H_AutonomousOptions.PICKUP_PGP_PREF, H_AutonomousOptions.PICKUP_PGP[0]).equals("TRUE");
////            isPickup_GPP = prefs.getString(H_AutonomousOptions.PICKUP_GPP_PREF, H_AutonomousOptions.PICKUP_GPP[0]).equals("TRUE");
////            isPickup_CORNER = prefs.getString(H_AutonomousOptions.PICKUP_CORNER_PREF, H_AutonomousOptions.PICKUP_CORNER[0]).equals("TRUE");
////            parkingPosition = prefs.getString(H_AutonomousOptions.PARKING_POS_PREF, H_AutonomousOptions.PARKING_POS[0]);
//            openGate = prefs.getString(H_AutonomousOptions.GATE_OPEN_PREF, H_AutonomousOptions.GATE_OPEN[0]).equals("TRUE");
////            isRow2StartFirst = prefs.getString(H_AutonomousOptions.BASE_PICKUPALL_ROW2_FIRST_PREF, H_AutonomousOptions.BASE_PICKUPALL_ROW2_FIRST[0]).equals("TRUE");
////            isPickup_RANDOMLY_BASE_WALL = prefs.getString(H_AutonomousOptions.PICKUP_RANDOMLY_BASE_WALL_PREF, H_AutonomousOptions.PICKUP_RANDOMLY_BASE_WALL[0]).equals("TRUE");
//        } catch (Exception e) {
//            RobotLog.e("SharedPref exception " + e);
//            this.startDelay = 0;
//        }
//
//        if (startDelay != 0) {
//            taskList.add(new RobotSleep(startDelay * 1000));
//        }
//        if (startPosMode.startsWith("RED")) {
//            isRed = true;
//        }
//
////        if(openGateRowNum.equals("ROW 1")){
////            isOpenGateRow1 = true;
////            isOpenGate = true;
////        }else
////        voltage =robotHardware.hardwareMap.voltageSensor.get("Control Hub").getVoltage();
////        robotHardware.isAuto = true;
//        //pose_start = new Pose(110.62068965517241,134.46734943155124,Math.toRadians(-90));
//
//
//
////ADD START POSE FROM PROFILE
//        Pose RED_GOAL_SHOOT = getProfilePoseForAuto2("RED_GOAL_SHOOT");
//        Pose RED_GOAL_SHOOT_2 = getProfilePoseForAuto2("RED_GOAL_SHOOT_2");
//        Pose RED_PPG_LINEUP = getProfilePoseForAuto2("RED_PPG_LINEUP");
//        Pose RED_PPG_PICKUP = getProfilePoseForAuto2("RED_PPG_PICKUP");
//        Pose RED_PGP_LINEUP = getProfilePoseForAuto2("RED_PGP_LINEUP");
//        Pose RED_PGP_CP = getProfilePoseForAuto2("RED_PGP_CP");
//        Pose RED_PGP_PICKUP = getProfilePoseForAuto2("RED_PGP_PICKUP");
//        Pose RED_GATE = getProfilePoseForAuto2("RED_GATE");
//        Pose RED_GATE_CP = getProfilePoseForAuto2("RED_GATE_CP");
//        Pose RED_GATE_CP_2 = getProfilePoseForAuto2("RED_GATE_CP_2");
//        Pose RED_GATE_INTAKE = getProfilePoseForAuto2("RED_GATE_INTAKE");
//
//
//
//        mecanumDrive.setStartingPose(startingPose);
//
//
//        pc_RED_GOAL_startToShoot = () -> mecanumDrive.pathBuilder()
//                .addPath(
//                        new BezierLine(
//                                startingPose,
//                                RED_GOAL_SHOOT
//                        )
//                )
//                .setLinearHeadingInterpolation(Math.toRadians(-90), RED_GOAL_SHOOT.getHeading())
//                .build();
//
//        pc_RED_GOAL_toRow1 = () -> mecanumDrive.pathBuilder()
////                .addPath(
////                        new BezierCurve(
////                                mecanumDrive.getPose(),
////                                RED_PPG_LINEUP
////                        )
////                )
////                .setTangentHeadingInterpolation()
//
//                .addPath(
//                        new BezierLine(
//                                mecanumDrive.getPose(),
//                                RED_PPG_PICKUP
//                        )
//                )
//                .addParametricCallback(0.9, () -> {
//                    mecanumDrive.setMaxPower(gatePathSpeed);
//                })
//                .setLinearHeadingInterpolation(Math.toRadians(0), Math.toRadians(0))
//                .build();
//
//        pc_RED_GOAL_row1ToRow1In = () -> mecanumDrive.pathBuilder()
//
//                .build();
//
//        pc_RED_GOAL_toShoot2 = () -> mecanumDrive.pathBuilder()
//                .addPath(
//                        new BezierLine(
//                                mecanumDrive.getPose(),
//                                RED_GOAL_SHOOT_2
//                        )
//                )
//                .addParametricCallback(0.8, () -> {
//                    mecanumDrive.setMaxPower(gatePathSpeed- 0.2);
//                })
//                .setLinearHeadingInterpolation(Math.toRadians(0), RED_GOAL_SHOOT_2.getHeading())
//                .build();
//
//        pc_RED_GOAL_toRow2 = () -> mecanumDrive.pathBuilder()
//                .addPath(
//                        new BezierCurve(
//                                mecanumDrive.getPose(),
//                                RED_PGP_LINEUP
//                        )
//                )
//                .setLinearHeadingInterpolation(mecanumDrive.getHeading(), Math.toRadians(0), 0.4)
//                .build();
//
//        pc_RED_GOAL_row2ToRow2In = () -> mecanumDrive.pathBuilder()
//                .addPath(
//                        new BezierLine(
//                                RED_PGP_LINEUP,
//                                RED_PGP_PICKUP
//                        )
//                )
//                .addParametricCallback(0.2, () -> {
//                    mecanumDrive.setMaxPower(gatePathSpeed);
//                })
//                .setLinearHeadingInterpolation(mecanumDrive.getHeading(), Math.toRadians(0))
//                .build();
//
//        pc_RED_GOAL_toGate = () -> mecanumDrive.pathBuilder()
//                .addPath(
//                        new BezierCurve(
//                                RED_GOAL_SHOOT_2,
//                                RED_GATE_CP,
//                                RED_GATE
//                        )
//                )
//                .addParametricCallback(0.65, () -> {
//                    mecanumDrive.setMaxPower(gatePathSpeed);
//                })
//                .setConstantHeadingInterpolation(RED_GATE.getHeading())
//                .setLinearHeadingInterpolation(mecanumDrive.getHeading(), RED_GATE.getHeading(), 0.6)
//                .build();
//
//        pc_RED_GOAL_toGateIntake = () -> mecanumDrive.pathBuilder()
//                .addPath(
//                        new BezierLine(
//                                mecanumDrive.getPose(),
//                                RED_GATE_INTAKE
//                        )
//                )
//                .setConstantHeadingInterpolation(RED_GATE_INTAKE.getHeading())
//                .setLinearHeadingInterpolation(mecanumDrive.getHeading(), RED_GATE_INTAKE.getHeading(), 0.6)
//                .build();
//
//
//
//        pc_RED_GOAL_gateToShoot = () -> mecanumDrive.pathBuilder()
//                .addPath(
//                        new BezierCurve(
//                                RED_GATE_INTAKE,
//                                RED_GATE_CP_2,
//                                RED_GOAL_SHOOT_2
//                        )
//                )
//                .addParametricCallback(0.8, () -> {
//                    mecanumDrive.setMaxPower(gatePathSpeed- 0.2);
//                })
//                .setLinearHeadingInterpolation(Math.toRadians(0), RED_GOAL_SHOOT_2.getHeading())
//                .build();
//
//        runner_RED_GOAL_startToShoot = new PedroRunner(mecanumDrive, "pathChain_startToShoot", pc_RED_GOAL_startToShoot, pathSpeed, defaultPathTimeout,robotHardware);
//        runner_RED_GOAL_toRow1 = new PedroRunner(mecanumDrive, "pathChain_shoot1ToRow1", pc_RED_GOAL_toRow1, pathSpeed, defaultPathTimeout, robotHardware);
//        runner_RED_GOAL_row1ToRow1In = new PedroRunner(mecanumDrive, "pathChain_row1ToRow1In", pc_RED_GOAL_row1ToRow1In, pathSpeed, defaultPathTimeout,robotHardware);
//        runner_RED_GOAL_toShoot2 = new PedroRunner(mecanumDrive, "pathChain_row1ToShoot", pc_RED_GOAL_toShoot2, pathSpeed, defaultPathTimeout, robotHardware);
//        runner_RED_GOAL_toRow2 = new PedroRunner(mecanumDrive, "pathChain_shoot1ToRow1", pc_RED_GOAL_toRow2, pathSpeed, gatePathTimeout, robotHardware);
//        runner_RED_GOAL_row2ToRow2In = new PedroRunner(mecanumDrive, "pathChain_row2ToRow2In", pc_RED_GOAL_row2ToRow2In, pathSpeed, defaultPathTimeout, robotHardware);
//        runner_RED_GOAL_toGate = new PedroRunner(mecanumDrive, "pathChain_toGate", pc_RED_GOAL_toGate, pathSpeed, gatePathTimeout, robotHardware);
//        runner_RED_GOAL_toGateIntake = new PedroRunner(mecanumDrive, "pc_RED_GOAL_toGateIntake", pc_RED_GOAL_toGateIntake, gatePathSpeed, gatePathTimeout, robotHardware);
//        runner_RED_GOAL_gateToShoot = new PedroRunner(mecanumDrive, "pathChain_gateToShoot", pc_RED_GOAL_gateToShoot, pathSpeed, defaultPathTimeout, robotHardware);
//
//        SequentialComboTask intakeTask = new SequentialComboTask();
//        //intakeTask.add(new CheckIncomingBallTask(robotHardware, robotProfile, robotProfile.auto2Param.intakeTimeout));
//        intakeTask.add(new SimpleIntakeTask(robotHardware, robotProfile, 3,  robotProfile.auto2Param.intakeTimeout));
////        intakeTask.add(new RobotSleep(1000));
////        intakeTask.add(new IntakeTask(robotHardware, robotProfile, IntakeTask.Mode.OUTTAKE, false));
//        //intakeTask.add(new FlywheelTask(robotHardware, robotProfile, robotProfile.auto2Param.closeShootVel));  ???
//        SequentialComboTask intakeTaskGate = new SequentialComboTask();
//        //intaketaskgate.add(new CheckIncomingBallTask(robotHardware, robotProfile, robotProfile.auto2Param.intakeTimeout));
//        intakeTaskGate.add(new SimpleIntakeTask(robotHardware, robotProfile, 3,  robotProfile.auto2Param.intakeTimeoutGate));
//
//
//        SequentialComboTask shootFromStartRGSeq = new SequentialComboTask();
//        ParallelComboTask shootFromStartRGPar = new ParallelComboTask();
//        ParallelComboTask shootFromStartRGPar2 = new ParallelComboTask();
//        shootFromStartRGPar.add(new FlywheelTask(robotHardware, robotProfile,robotProfile.auto2Param.closeShootVel));
//        shootFromStartRGPar.add(runner_RED_GOAL_startToShoot);
//        //shootFromStartRGPar.add(new RotationBeforeShootTask(robotHardware, RotationBeforeShootTask.Mode.DRIVER_2P1G_SHOOT));
//        shootFromStartRGPar2.add(new AimOnlyTask(robotHardware, robotProfile, isRed));
//        shootFromStartRGPar2.add(new ContinuousSpindexerShootTask_Auto(robotHardware, robotProfile, false));
//        shootFromStartRGSeq.add(shootFromStartRGPar);
//        shootFromStartRGSeq.add(shootFromStartRGPar2);
//        //shootFromStartRGSeq.add(new AllPatternShootTask(robotHardware, robotProfile));
//
//        ParallelComboTask intakeFromGateRGPar = new ParallelComboTask();
//        intakeFromGateRGPar.add(runner_RED_GOAL_toGateIntake);
//        intakeFromGateRGPar.add(intakeTaskGate);
//
//        ParallelComboTask toGateintakeRGPar = new ParallelComboTask();
//        toGateintakeRGPar.add(runner_RED_GOAL_toGate);
//        toGateintakeRGPar.add(intakeTaskGate);
//
//        SequentialComboTask gateToShootRGSeq = new SequentialComboTask();
//        ParallelComboTask gateToShootRGPar = new ParallelComboTask();
//        ParallelComboTask gateToShootRGPar2 = new ParallelComboTask();
//        gateToShootRGPar.add(new FlywheelTask(robotHardware, robotProfile,robotProfile.auto2Param.closeShootVel));
//        gateToShootRGPar.add(runner_RED_GOAL_gateToShoot);
//        gateToShootRGPar.add(new RotationBeforeShootTask(robotHardware, RotationBeforeShootTask.Mode.DRIVER_2P1G_SHOOT));
//        gateToShootRGPar2.add(new AimOnlyTask(robotHardware, robotProfile, isRed));
//        gateToShootRGPar2.add(new ContinuousSpindexerShootTask_Auto(robotHardware, robotProfile, false));
//        gateToShootRGSeq.add(gateToShootRGPar);
//        gateToShootRGSeq.add(gateToShootRGPar2);
////        gateToShootRGSeq.add(new AllPatternShootTask(robotHardware, robotProfile));
//
//        ParallelComboTask intakeFromRow1RGPar = new ParallelComboTask();
//        intakeFromRow1RGPar.add(runner_RED_GOAL_toRow1);
//        intakeFromRow1RGPar.add(intakeTask);
//
//        SequentialComboTask row1ToShootSeq = new SequentialComboTask();
//        ParallelComboTask row1ToShootPar = new ParallelComboTask();
//        ParallelComboTask row1ToShootPar2 = new ParallelComboTask();
//        row1ToShootPar.add(new FlywheelTask(robotHardware, robotProfile,robotProfile.auto2Param.closeShootVel));
//        row1ToShootPar.add(runner_RED_GOAL_toShoot2);
//        row1ToShootPar.add(new RotationBeforeShootTask(robotHardware, 1));
//        row1ToShootPar2.add(new AimOnlyTask(robotHardware, robotProfile, isRed));
//        row1ToShootPar2.add(new ContinuousSpindexerShootTask_Auto(robotHardware, robotProfile, false));
//        row1ToShootSeq.add(row1ToShootPar);
//        row1ToShootSeq.add(row1ToShootPar2);
////        row1ToShootSeq.add(new AllPatternShootTask(robotHardware, robotProfile));
//
//        ParallelComboTask intakeFromRow2RGPar = new ParallelComboTask();
//        intakeFromRow2RGPar.add(runner_RED_GOAL_row2ToRow2In);
//        intakeFromRow2RGPar.add(intakeTask);
//
//        SequentialComboTask row2ToShootSeq = new SequentialComboTask();
//        ParallelComboTask row2ToShootPar = new ParallelComboTask();
//        ParallelComboTask row2ToShootPar2 = new ParallelComboTask();
//        row2ToShootPar.add(new FlywheelTask(robotHardware, robotProfile,robotProfile.auto2Param.closeShootVel));
//        row2ToShootPar.add(runner_RED_GOAL_toShoot2);
//        row2ToShootPar.add(new RotationBeforeShootTask(robotHardware, 2));
//        row2ToShootPar2.add(new AimOnlyTask(robotHardware, robotProfile, isRed));
//        row2ToShootPar2.add(new ContinuousSpindexerShootTask_Auto(robotHardware, robotProfile, false));
//        row2ToShootSeq.add(row2ToShootPar);
//        row2ToShootSeq.add(row2ToShootPar2);
//
//
//
//
////        taskList.add(runner_RED_GOAL_startToShoot);
////        taskList.add(runner_RED_GOAL_shoot1ToRow1);
////        //taskList.add(runner_RED_GOAL_row1ToRow1In);
////        taskList.add(runner_RED_GOAL_row1ToShoot);
////        taskList.add(runner_RED_GOAL_shoot2ToRow2);
////        taskList.add(runner_RED_GOAL_row2ToRow2In);
////        taskList.add(runner_RED_GOAL_gateToShoot);
////        taskList.add(runner_RED_GOAL_toGate);
////        taskList.add(intakeFromGate);
//
//
//        //CHANGED ROW 2 to ONE CHAIN
//        //START POSE CHANGE
//        taskList.add(shootFromStartRGSeq);
//        taskList.add(runner_RED_GOAL_toRow2);
//        taskList.add(intakeFromRow2RGPar);
//        taskList.add(row2ToShootSeq);
//        taskList.add(runner_RED_GOAL_toGate);
//        taskList.add(intakeFromGateRGPar);
//        taskList.add(gateToShootRGSeq);
//        taskList.add(toGateintakeRGPar);
//        taskList.add(runner_RED_GOAL_toGateIntake);
//        taskList.add(gateToShootRGSeq);
//        taskList.add(intakeFromRow1RGPar);
//        taskList.add(row1ToShootSeq);
//        return taskList;
//
//    }
//
//    Pose getProfilePoseForAuto2 (String name){
//        RobotProfile.AutoPoseForAuto2 ap = robotProfile.posesForAuto2.get(name);
//        if (ap == null) {
//            Logger.logFile("Pose entry \"" + name + "\" not available in posesForAuto2");
//            return new Pose(0, 0, 0);
//        }
//        return new Pose(ap.x, ap.y, Math.toRadians(ap.heading));
//    }
//}