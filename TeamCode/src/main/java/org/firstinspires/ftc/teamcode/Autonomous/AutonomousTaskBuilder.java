//package org.firstinspires.ftc.teamcode.Autonomous;
//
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
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.util.RobotLog;
//
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//import org.firstinspires.ftc.teamcode.RobotControl.CancelTask;
//import org.firstinspires.ftc.teamcode.RobotControl.Intake.CheckIncomingBallTask;
//import org.firstinspires.ftc.teamcode.RobotControl.Intake.SimpleIntakeTask;
//import org.firstinspires.ftc.teamcode.RobotControl.Shooting.AllPatternShootTask;
//import org.firstinspires.ftc.teamcode.RobotControl.Shooting.AllPatternShootTask_new;
//import org.firstinspires.ftc.teamcode.RobotControl.Shooting.ContinuousSpindexerShootTask;
//import org.firstinspires.ftc.teamcode.RobotControl.Shooting.FlywheelTask;
//import org.firstinspires.ftc.teamcode.RobotControl.Intake.IntakeTask;
//import org.firstinspires.ftc.teamcode.RobotControl.ParallelComboTask;
//import org.firstinspires.ftc.teamcode.RobotControl.PatternReaderTask;
//import org.firstinspires.ftc.teamcode.PedroPathing.PedroRunner;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotSleep;
//import org.firstinspires.ftc.teamcode.RobotControl.SequentialComboTask;
//import org.firstinspires.ftc.teamcode.RobotControl.Shooting.RotationBeforeShootTask;
//import org.firstinspires.ftc.teamcode.RobotControl.Spindexer.SpindexerRotationTaskNew;
//
//import java.util.ArrayList;
//import java.util.function.Supplier;
//
//
//public class AutonomousTaskBuilder {
//    RobotProfile robotProfile;    RobotHardware robotHardware;
//    ArrayList<RobotControl> taskList = new ArrayList<>();
//    Follower mecanumDrive;
//    String startDelayString="", startPosMode;
//    boolean isRed, isGoalSide, isPickup_PPG, isPickup_PGP, isPickup_GPP, isPickup_ALL,
//            isPickup_CORNER, isLongShoot, isPickup_RANDOMLY_BASE_WALL;
//    Pose pick_PPG_PP_1,pick_PPG_PP_5, pick_PPG_PP_2, pick_PPG_PP_3, startingPose, pose_score_goal_long_from_base_PP,
//            pose_start, pose_score_goal_long_from_base,pose_read_goal_from_goal,
//            pose_read_goal_from_goal_PP, pose_score_goal_from_goal_PP, pose_score_goal_from_base2_PP,
//            pose_score_goal_from_goal, pose_score_goal_from_base2,beginPose_PP,
//            parking_from_goal,parking_from_goal_pp,parking_from_base,parking_from_base_pp,
//            parking_from_base_longshoot, parking_from_base_longshoot_pp,
//            pick_PGP_PP_1, pick_PGP_1_cp,pick_PGP_PP_2, pick_PGP_PP_3, pick_PGP_3_cp,pick_PGP_PP_4,
//            pick_PGP_PP_4_cp,pick_PGP_PP_5, pick_GPP_PP_5,
//            pick_CORNER_PP_1, pick_CORNER_PP_2, pick_GPP_PP_1,pick_GPP_PP_2;
//    int startDelay, intakeRow1Timeout=1700, intakeRow2Timeout=1750, intakeRow25Timeout=3200,
//            intakeRow3Timeout=2100, intakeRow4aTimeout=3500,intakeRow5Timeout=3500,
//            intakeRow6Timeout=3000, pickup_GATE;
//    Supplier<PathChain>  pathChain_pickPGP_5, pathChain_pickPPG_5,pathChain_pickGPP_5,
//            pathChain_longShoot_5,pathChain_pickCORNERa,pathChain_pickCORNERb_wall,
//            pathChain_near_goal_parking, pathChain_near_base_parking, pathChain_near_base_longshoot_parking;
//    PedroRunner r1_1, r1_5, r2_1, r2_2, r2_5, r3_1, r3_5, r5_1_corner, r5_5_corner,r4a_1, r4a_5,r6_1, r6_5;
//    RobotProfile.AutonParam param;
//    PathChain pc_PPG, pc_PGP, pc_PGP_a, pc_GPP, pathChain_pickGPP_AFTER_CORNER;
//    OpMode opMode;
//
//    public AutonomousTaskBuilder(RobotHardware robotHardware, RobotProfile robotProfile, Pose startingPose, OpMode opMode) {
//        this.robotHardware = robotHardware;
//        this.robotProfile = robotProfile;
//        mecanumDrive = robotHardware.getMecanumDrive();
//        this.startingPose = startingPose;
//        param = robotProfile.autonParam;
//        this.opMode = opMode;
//    }
//    public ArrayList<RobotControl> buildTaskList() {
//        try {
//            SharedPreferences prefs = AutonomousOptions.getSharedPrefs(robotHardware.getHardwareMap());
//            startDelayString = prefs.getString(AutonomousOptions.START_DELAY_PREF, AutonomousOptions.START_DELAY[0]).substring(0, 1);
//            startDelay = Integer.parseInt(startDelayString);
//            startPosMode = prefs.getString(AutonomousOptions.START_POS_MODES_PREF, AutonomousOptions.START_POS_MODES[0]);
//            isPickup_PPG = prefs.getString(AutonomousOptions.PICKUP_PPG_PREF, AutonomousOptions.PICKUP_PPG[0]).equals("TRUE");
//            isPickup_PGP = prefs.getString(AutonomousOptions.PICKUP_PGP_PREF, AutonomousOptions.PICKUP_PGP[0]).equals("TRUE");
//            isPickup_GPP = prefs.getString(AutonomousOptions.PICKUP_GPP_PREF, AutonomousOptions.PICKUP_GPP[0]).equals("TRUE");
//            isPickup_CORNER = prefs.getString(AutonomousOptions.PICKUP_CORNER_PREF, AutonomousOptions.PICKUP_CORNER[0]).equals("TRUE");
//            pickup_GATE = Integer.parseInt(prefs.getString(AutonomousOptions.PICKUP_GATE_PREF, AutonomousOptions.PICKUP_GATE[0]));
//            isPickup_RANDOMLY_BASE_WALL = prefs.getString(AutonomousOptions.PICKUP_RANDOMLY_BASE_WALL_PREF,AutonomousOptions.PICKUP_RANDOMLY_BASE_WALL[0]).equals("TRUE");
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
//        isLongShoot = startPosMode.contains("LONG");
//        if(isLongShoot){
//            taskList.add(new FlywheelTask(robotHardware,robotProfile,robotProfile.assParam.baseLongFlyVelocity));
//        }
//        isGoalSide = (startPosMode.contains("GOAL"));
//
//        pose_start = getProfilePose(startPosMode + "_START_POSE");
//        beginPose_PP = FTCCoordinates.INSTANCE.convertToPedro(pose_start);
//
//        if (isGoalSide) {
//            pose_read_goal_from_goal = isRed ? getProfilePose("RED_READ_FROM_GOAL_POSE") : getProfilePose("BLUE_READ_FROM_GOAL_POSE");
//            pose_read_goal_from_goal_PP = FTCCoordinates.INSTANCE.convertToPedro(pose_read_goal_from_goal);
//            pose_score_goal_from_goal = isRed ? getProfilePose("RED_SCORE_FROM_GOAL_POSE") : getProfilePose("BLUE_SCORE_FROM_GOAL_POSE");
//            pose_score_goal_from_goal_PP = FTCCoordinates.INSTANCE.convertToPedro(pose_score_goal_from_goal);
//            Pose pick_PGP_5 = isRed ? getProfilePose("RED_PGP_POSE_5") : getProfilePose("BLUE_PGP_POSE_5");
//            pick_PGP_PP_5 = FTCCoordinates.INSTANCE.convertToPedro(pick_PGP_5);
//            parking_from_goal = isRed? getProfilePose("RED_PARKING_AFTER_GOAL_PPG_POSE") : getProfilePose("BLUE_PARKING_AFTER_GOAL_PPG_POSE");
//            parking_from_goal_pp = FTCCoordinates.INSTANCE.convertToPedro(parking_from_goal);
//        } else {
//            if(!isLongShoot){
//                pose_score_goal_from_base2 = isRed ? getProfilePose("RED_SCORE_FROM_BASE2_POSE") : getProfilePose("BLUE_SCORE_FROM_BASE2_POSE");
//                pose_score_goal_from_base2_PP = FTCCoordinates.INSTANCE.convertToPedro(pose_score_goal_from_base2);
//                parking_from_base = isRed? getProfilePose("RED_PARKING_AFTER_BASE_POSE") : getProfilePose("BLUE_PARKING_AFTER_BASE_POSE");
//                parking_from_base_pp = FTCCoordinates.INSTANCE.convertToPedro(parking_from_base);
//                Pose pick_PGP_5 = isRed ? getProfilePose("RED_PGP_BASE_POSE_5") : getProfilePose("BLUE_PGP_BASE_POSE_5");
//                pick_PGP_PP_5 = FTCCoordinates.INSTANCE.convertToPedro(pick_PGP_5);
//            }else{
//                pose_score_goal_long_from_base = isRed ? getProfilePose("RED_SCORE_NEAR_BASE_LONG_POSE") : getProfilePose("BLUE_SCORE_NEAR_BASE_LONG_POSE");
//                pose_score_goal_long_from_base_PP = FTCCoordinates.INSTANCE.convertToPedro(pose_score_goal_long_from_base);
//                parking_from_base_longshoot = isRed ? getProfilePose("RED_PARKING_LONGSHOOT_BASE_POSE") : getProfilePose("BLUE_PARKING_LONGSHOOT_BASE_POSE");
//                parking_from_base_longshoot_pp = FTCCoordinates.INSTANCE.convertToPedro(parking_from_base_longshoot);
//            }
//        }
//
//        if(isPickup_PPG) {
//            if(isGoalSide) {
//                Pose pick_PPG_1 = isRed ? getProfilePose("RED_PPG_POSE_1") : getProfilePose("BLUE_PPG_POSE_1");
//                pick_PPG_PP_1 = FTCCoordinates.INSTANCE.convertToPedro(pick_PPG_1);
//
//                Pose pick_PPG_2 = isRed ? getProfilePose("RED_PPG_POSE_2") : getProfilePose("BLUE_PPG_POSE_2");
//                pick_PPG_PP_2 = FTCCoordinates.INSTANCE.convertToPedro(pick_PPG_2);
//
//                Pose pick_PPG_3 = isRed ? getProfilePose("RED_PPG_POSE_3") : getProfilePose("BLUE_PPG_POSE_3");
//                pick_PPG_PP_3 = FTCCoordinates.INSTANCE.convertToPedro(pick_PPG_3);
//
//                Pose pick_PPG_5 = isRed ? getProfilePose("RED_PPG_POSE_5") : getProfilePose("BLUE_PPG_POSE_5");
//                pick_PPG_PP_5 = FTCCoordinates.INSTANCE.convertToPedro(pick_PPG_5);
//
//                Pose pick_GPP_5 = isRed ? getProfilePose("RED_GPP_POSE_5") : getProfilePose("BLUE_GPP_POSE_5");
//                pick_GPP_PP_5 = FTCCoordinates.INSTANCE.convertToPedro(pick_GPP_5);
//            }else {
//                Pose pick_PPG_1 = isRed ? getProfilePose("RED_PPG_BASE_POSE_1") : getProfilePose("BLUE_PPG_BASE_POSE_1");
//                pick_PPG_PP_1 = FTCCoordinates.INSTANCE.convertToPedro(pick_PPG_1);
//
//                Pose pick_PPG_2 = isRed ? getProfilePose("RED_PPG_BASE_POSE_2") : getProfilePose("BLUE_PPG_BASE_POSE_2");
//                pick_PPG_PP_2 = FTCCoordinates.INSTANCE.convertToPedro(pick_PPG_2);
//
//                Pose pick_PPG_3 = isRed ? getProfilePose("RED_PPG_BASE_POSE_3") : getProfilePose("BLUE_PPG_BASE_POSE_3");
//                pick_PPG_PP_3 = FTCCoordinates.INSTANCE.convertToPedro(pick_PPG_3);
//
//                Pose pick_PPG_5 = isRed ? getProfilePose("RED_PPG_BASE_POSE_5") : getProfilePose("BLUE_PPG_BASE_POSE_5");
//                pick_PPG_PP_5 = FTCCoordinates.INSTANCE.convertToPedro(pick_PPG_5);
//            }
////            if(isRow2StartFirst) {
//                pc_PPG = mecanumDrive.pathBuilder()
//                        .addPath(new Path(new BezierLine(pick_PGP_PP_5, pick_PPG_PP_1)))
//                        .setLinearHeadingInterpolation(pick_PGP_PP_5.getHeading() ,pick_PPG_PP_1.getHeading())
//                        .addParametricCallback(0.1, () -> {
//                            mecanumDrive.setMaxPower(0.95);
//                        })
//                        .addPath(new Path(new BezierCurve(pick_PPG_PP_1, pick_PPG_PP_2)))
//                        .setConstantHeadingInterpolation(pick_PPG_PP_1.getHeading())
//                        .addParametricCallback(0.1, () -> {
//                            mecanumDrive.setMaxPower(0.35);
//                        })
//                        .build();
////            }else{
////                pc_PPG = mecanumDrive.pathBuilder()
////                        .addPath(new Path(new BezierLine(isGoalSide ? pose_score_goal_from_goal_PP : pose_score_goal_from_base2_PP, pick_PPG_PP_1)))
////                        .setLinearHeadingInterpolation(isGoalSide ? pose_score_goal_from_goal_PP.getHeading() : pose_score_goal_from_base2_PP.getHeading(), pick_PPG_PP_1.getHeading())
////                        .addParametricCallback(0.1, () -> {
////                            mecanumDrive.setMaxPower(0.95);
////                        })
////                        .addPath(new Path(new BezierCurve(pick_PPG_PP_1, pick_PPG_PP_2)))
////                        .setConstantHeadingInterpolation(pick_PPG_PP_1.getHeading())
////                        .addParametricCallback(0.1, () -> {
////                            mecanumDrive.setMaxPower(0.35);
////                        })
////                        .build();
////            }
//            if(pickup_GATE<2) {
//                pathChain_pickPPG_5 = () -> mecanumDrive.pathBuilder()
//                        .addPath(new Path(new BezierCurve(mecanumDrive::getPose, pick_PPG_PP_5)))
//                        .setHeadingInterpolation(HeadingInterpolator.linearFromPoint(mecanumDrive::getHeading, pick_PPG_PP_5.getHeading(), 0.8))
//                        .build();
//            }else if(pickup_GATE==2){
//                pathChain_pickPPG_5 = () -> mecanumDrive.pathBuilder()
//                        .addPath(new Path(new BezierCurve(mecanumDrive::getPose, pick_GPP_PP_5)))
//                        .setHeadingInterpolation(HeadingInterpolator.linearFromPoint(mecanumDrive::getHeading, pick_GPP_PP_5.getHeading(), 0.8))
//                        .build();
//            }
//            r1_1 = new PedroRunner(mecanumDrive, "From_PPG_Path, intake balls", pc_PPG);
//            r1_5 = new PedroRunner(mecanumDrive, "From_PPG_Path, go back to shoot", pathChain_pickPPG_5,0.95);
//        }
//        if(isPickup_PGP) {
//            if(isGoalSide) {
//                Pose pick_PPG_5 = isRed ? getProfilePose("RED_PPG_POSE_5") : getProfilePose("BLUE_PPG_POSE_5");
//                pick_PPG_PP_5 = FTCCoordinates.INSTANCE.convertToPedro(pick_PPG_5);
//
//                Pose pick_PGP_1 = isRed ? getProfilePose("RED_PGP_POSE_1") : getProfilePose("BLUE_PGP_POSE_1");
//                pick_PGP_PP_1 = FTCCoordinates.INSTANCE.convertToPedro(pick_PGP_1);
//
//                pick_PGP_1_cp= isRed ? new Pose(85,75): new Pose(59,75);
//                Pose pick_PGP_2 = isRed ? getProfilePose("RED_PGP_POSE_2") : getProfilePose("BLUE_PGP_POSE_2");
//                pick_PGP_PP_2 = FTCCoordinates.INSTANCE.convertToPedro(pick_PGP_2);
//
//                Pose pick_PGP_3 = isRed ? getProfilePose("RED_PGP_POSE_3") : getProfilePose("BLUE_PGP_POSE_3");
//                pick_PGP_PP_3 = FTCCoordinates.INSTANCE.convertToPedro(pick_PGP_3);
//
//                pick_PGP_3_cp= isRed ?new Pose(102,63.5) : new Pose(42,63.5);
//                Pose pick_PGP_4 = isRed ? getProfilePose("RED_PGP_POSE_4") : getProfilePose("BLUE_PGP_POSE_4");
//                pick_PGP_PP_4 = FTCCoordinates.INSTANCE.convertToPedro(pick_PGP_4);
//                pick_PGP_PP_4_cp = new Pose(56,70);
//
//            }else{
//                Pose pick_PPG_5 = isRed ? getProfilePose("RED_PPG_BASE_POSE_5") : getProfilePose("BLUE_PPG_BASE_POSE_5");
//                pick_PPG_PP_5 = FTCCoordinates.INSTANCE.convertToPedro(pick_PPG_5);
//
//                Pose pick_PGP_1 = isRed ? getProfilePose("RED_PGP_BASE_POSE_1") : getProfilePose("BLUE_PGP_BASE_POSE_1");
//                pick_PGP_PP_1 = FTCCoordinates.INSTANCE.convertToPedro(pick_PGP_1);
//
//                Pose pick_PGP_2 = isRed ? getProfilePose("RED_PGP_BASE_POSE_2") : getProfilePose("BLUE_PGP_BASE_POSE_2");
//                pick_PGP_PP_2 = FTCCoordinates.INSTANCE.convertToPedro(pick_PGP_2);
//
//                Pose pick_PGP_3 = isRed ? getProfilePose("RED_PGP_BASE_POSE_3") : getProfilePose("BLUE_PGP_BASE_POSE_3");
//                pick_PGP_PP_3 = FTCCoordinates.INSTANCE.convertToPedro(pick_PGP_3);
//
//                Pose pick_PGP_4 = isRed ? getProfilePose("RED_PGP_BASE_POSE_4") : getProfilePose("BLUE_PGP_BASE_POSE_4");
//                pick_PGP_PP_4 = FTCCoordinates.INSTANCE.convertToPedro(pick_PGP_4);
//            }
//            if(pickup_GATE>0){
////                if(isRow2StartFirst) {
//                    pc_PGP = mecanumDrive.pathBuilder()
//                            .addPath(new Path(new BezierCurve((isGoalSide ? pose_score_goal_from_goal_PP : pose_score_goal_from_base2_PP), pick_PGP_1_cp, pick_PGP_PP_1)))
//                            .setLinearHeadingInterpolation(isGoalSide ? pose_score_goal_from_goal_PP.getHeading() : pose_score_goal_from_base2_PP.getHeading(), pick_PGP_PP_1.getHeading(), 0.8)
//                            .addParametricCallback(0.1, () -> {
//                                mecanumDrive.setMaxPower(0.85);
//                            })
//                            .addPath(new Path(new BezierCurve(pick_PGP_PP_1, pick_PGP_PP_2)))
//                            .setLinearHeadingInterpolation(pick_PGP_PP_1.getHeading(), pick_PGP_PP_2.getHeading(), 0.8)
//                            .addParametricCallback(0.1, () -> {
//                                mecanumDrive.setMaxPower(0.35);
//                            })
//                            .build();
//
//                    pc_PGP_a = mecanumDrive.pathBuilder()
//                                .addPath(new Path(new BezierCurve(pick_PGP_PP_5, pick_PGP_3_cp, pick_PGP_PP_3)))
//                                .setLinearHeadingInterpolation(pick_PGP_PP_5.getHeading(), pick_PGP_PP_3.getHeading(), 0.8)
//                                .addParametricCallback(0.1, () -> {
//                                    mecanumDrive.setMaxPower(0.8);
//                                })
//                                .addPath(new Path(new BezierCurve(pick_PGP_PP_3,pick_PGP_PP_4)))
//                                .setLinearHeadingInterpolation(pick_PGP_PP_3.getHeading(), pick_PGP_PP_4.getHeading(), 0.8)
//                                .addParametricCallback(0.1, () -> {
//                                    mecanumDrive.setMaxPower(0.95);
//                                })
//                                .build();
//
////                } else{
////                   pc_PGP = mecanumDrive.pathBuilder()
////                                .addPath(new Path(new BezierLine(pick_PPG_PP_5, pick_PGP_PP_1)))
////                                .setLinearHeadingInterpolation(pick_PPG_PP_5.getHeading(), pick_PGP_PP_1.getHeading(), 0.8)
////                                .addParametricCallback(0.1, () -> {
////                                    mecanumDrive.setMaxPower(0.95);//0.85
////                                })
////                                .addPath(new Path(new BezierCurve(pick_PGP_PP_1, pick_PGP_PP_2)))
////                                .setLinearHeadingInterpolation(pick_PGP_PP_1.getHeading(), pick_PGP_PP_2.getHeading(), 0.8)
////                                .addParametricCallback(0.1, () -> {
////                                    mecanumDrive.setMaxPower(0.45);
////                                })
////                                .build();
////                }
//            }else {
////                if(isRow2StartFirst){
////                    pc_PGP = mecanumDrive.pathBuilder()
////                            .addPath(new Path(new BezierLine(isGoalSide ? pose_score_goal_from_goal_PP : pose_score_goal_from_base2_PP, pick_PGP_PP_1)))
////                            .setLinearHeadingInterpolation(isGoalSide ? pose_score_goal_from_goal_PP.getHeading() : pose_score_goal_from_base2_PP.getHeading(), pick_PGP_PP_1.getHeading(), 0.8)
////                            .addParametricCallback(0.1, () -> {
////                                mecanumDrive.setMaxPower(0.95);
////                            })
////                            .addPath(new Path(new BezierCurve(pick_PGP_PP_1, pick_PGP_PP_2)))
////                            .setLinearHeadingInterpolation(pick_PGP_PP_1.getHeading(), pick_PGP_PP_2.getHeading(), 0.8)
////                            .addParametricCallback(0.1, () -> {
////                                mecanumDrive.setMaxPower(0.5);
////                            })
////                            .build();
////                }else {
//                    pc_PGP = mecanumDrive.pathBuilder()
//                            .addPath(new Path(new BezierLine(pick_PPG_PP_5, pick_PGP_PP_1)))
//                            .setLinearHeadingInterpolation(pick_PPG_PP_5.getHeading(), pick_PGP_PP_1.getHeading(), 0.8)
//                            .addParametricCallback(0.1, () -> {
//                                mecanumDrive.setMaxPower(0.95);
//                            })
//                            .addPath(new Path(new BezierCurve(pick_PGP_PP_1, pick_PGP_PP_2)))
//                            .setLinearHeadingInterpolation(pick_PGP_PP_1.getHeading(), pick_PGP_PP_2.getHeading(), 0.8)
//                            .addParametricCallback(0.1, () -> {
//                                mecanumDrive.setMaxPower(0.5);
//                            })
//                            .build();
////                }
//            }
//            if(isRed) {
//                pathChain_pickPGP_5 = () -> mecanumDrive.pathBuilder()
//                        .addPath(new Path(new BezierCurve(mecanumDrive::getPose, pick_PGP_PP_5)))
//                        .setHeadingInterpolation(HeadingInterpolator.linearFromPoint(mecanumDrive::getHeading, pick_PGP_PP_5.getHeading(), 0.8))
//                        .build();
//            }else{
//                pathChain_pickPGP_5 = () -> mecanumDrive.pathBuilder()
//                        .addPath(new Path(new BezierCurve(mecanumDrive::getPose,pick_PGP_PP_4_cp, pick_PGP_PP_5)))
//                        .setHeadingInterpolation(HeadingInterpolator.linearFromPoint(mecanumDrive::getHeading, pick_PGP_PP_5.getHeading(), 0.8))
//                        .build();
//            }
//            r2_1 = new PedroRunner(mecanumDrive, "From_PGP_Path, intake balls", pc_PGP);
//            r2_2 = new PedroRunner(mecanumDrive, "From_PGP_Path_GATE, gate pickup", pc_PGP_a);
//            r2_5 = new PedroRunner(mecanumDrive, "From_PGP_Path, go back to shoot", pathChain_pickPGP_5,0.9);
//        }
//        if(isPickup_GPP && !isPickup_CORNER) {
//            Pose pick_GPP_1 = isRed ? getProfilePose("RED_GPP_POSE_1") : getProfilePose("BLUE_GPP_POSE_1");
//            pick_GPP_PP_1 = FTCCoordinates.INSTANCE.convertToPedro(pick_GPP_1);
//
//            Pose pickGPP_PP_1_cp = isRed ? new Pose(86,55) : new Pose(58,55);
//            Pose pick_GPP_2 = isRed ? getProfilePose("RED_GPP_POSE_2") : getProfilePose("BLUE_GPP_POSE_2");
//            pick_GPP_PP_2 = FTCCoordinates.INSTANCE.convertToPedro(pick_GPP_2);
//
//            if(isGoalSide) {
//                Pose pick_PGP_5 = isRed ? getProfilePose("RED_PGP_POSE_5" ) : getProfilePose("BLUE_PGP_POSE_5" );
//                pick_PGP_PP_5 = FTCCoordinates.INSTANCE.convertToPedro(pick_PGP_5);
//
//                Pose pick_GPP_5 = isRed ? getProfilePose("RED_GPP_POSE_5") : getProfilePose("BLUE_GPP_POSE_5");
//                pick_GPP_PP_5 = FTCCoordinates.INSTANCE.convertToPedro(pick_GPP_5);
//
//                pc_GPP = mecanumDrive.pathBuilder()
//                        .addPath(new Path(new BezierCurve(pick_PGP_PP_5,pickGPP_PP_1_cp, pick_GPP_PP_1)))
//                        .setLinearHeadingInterpolation(pick_PGP_PP_5.getHeading(), pick_GPP_PP_1.getHeading())
//                        .addParametricCallback(0.1, () -> {
//                            mecanumDrive.setMaxPower(0.95);
//                        })
//                        .addPath(new Path(new BezierCurve(pick_GPP_PP_1, pick_GPP_PP_2)))
//                        .setConstantHeadingInterpolation(pick_GPP_PP_1.getHeading())
//                        .addParametricCallback(0.1, () -> {
//                            mecanumDrive.setMaxPower(0.35);
//                        })
//                        .build();
//            }else {
//                Pose pick_GPP_5 = isRed ? getProfilePose("RED_GPP_BASE_POSE_5") : getProfilePose("BLUE_GPP_BASE_POSE_5");
//                pick_GPP_PP_5 = FTCCoordinates.INSTANCE.convertToPedro(pick_GPP_5);
//
//                pc_GPP = mecanumDrive.pathBuilder()
//                        .addPath(new Path(new BezierLine(pick_PGP_PP_5, pick_GPP_PP_1)))
//                        .setLinearHeadingInterpolation(pick_PGP_PP_5.getHeading(), pick_GPP_PP_1.getHeading())
//                        .addParametricCallback(0.1, () -> {
//                            mecanumDrive.setMaxPower(0.95);
//                        })
//                        .addPath(new Path(new BezierCurve(pick_GPP_PP_1, pick_GPP_PP_2)))
//                        .setConstantHeadingInterpolation(pick_GPP_PP_1.getHeading())
//                        .addParametricCallback(0.1, () -> {
//                            mecanumDrive.setMaxPower(0.45);
//                        })
//                        .build();
//            }
//            pathChain_pickGPP_5 = () -> mecanumDrive.pathBuilder()
//                    .addPath(new Path(new BezierCurve(mecanumDrive::getPose,pick_GPP_PP_5)))
//                    .setHeadingInterpolation(HeadingInterpolator.linearFromPoint(mecanumDrive::getHeading, pick_GPP_PP_5.getHeading(), 0.8))
//                    .build();
//            r3_1 = new PedroRunner(mecanumDrive, "From_GPP_Path, ready to intake ball", pc_GPP);
//            r3_5 = new PedroRunner(mecanumDrive, "From_GPP_Path, go back to shoot", pathChain_pickGPP_5,1);
//        }
//        if(isPickup_CORNER){
//            Pose pick_CORNER_1 = isRed ? getProfilePose("RED_CORNER_BASE_POSE_1") : getProfilePose("BLUE_CORNER_BASE_POSE_1");
//            pick_CORNER_PP_1 = FTCCoordinates.INSTANCE.convertToPedro(pick_CORNER_1);
//
//            Pose pick_CORNER_2 = isRed ? getProfilePose("RED_CORNER_BASE_POSE_2") : getProfilePose("BLUE_CORNER_BASE_POSE_2");
//            pick_CORNER_PP_2 = FTCCoordinates.INSTANCE.convertToPedro(pick_CORNER_2);
//
//            Pose pick_CORNER_3 = isRed ? getProfilePose("RED_CORNER_BASE_POSE_3") : getProfilePose("BLUE_CORNER_BASE_POSE_3");
//            Pose pick_CORNER_PP_3 = FTCCoordinates.INSTANCE.convertToPedro(pick_CORNER_3);
//
//            Pose pick_CORNER_4 = isRed ? getProfilePose("RED_CORNER_BASE_POSE_4") : getProfilePose("BLUE_CORNER_BASE_POSE_4");
//            Pose pick_CORNER_PP_4 = FTCCoordinates.INSTANCE.convertToPedro(pick_CORNER_4);
//
//            pathChain_pickCORNERa = () -> mecanumDrive.pathBuilder()
//                    .addPath(new Path(new BezierCurve(mecanumDrive::getPose, pick_CORNER_PP_1)))
//                    .setLinearHeadingInterpolation(pose_score_goal_long_from_base_PP.getHeading(), pick_CORNER_PP_1.getHeading(), 0.8)
//                    .addParametricCallback(0.1, () -> {
//                        mecanumDrive.setMaxPower(0.8);
//                    })
//                    .addPath(new Path(new BezierLine(pick_CORNER_PP_1, pick_CORNER_PP_2)))
//                    .setLinearHeadingInterpolation(pick_CORNER_PP_1.getHeading(), pick_CORNER_PP_2.getHeading())
//                    .addParametricCallback(0.1, () -> {
//                        mecanumDrive.setMaxPower(0.85);//0.35
//                    })
//                    .addPath(new Path(new BezierLine(pick_CORNER_PP_2, pick_CORNER_PP_3)))
//                    .setLinearHeadingInterpolation(pick_CORNER_PP_2.getHeading(), pick_CORNER_PP_3.getHeading())
//                    .addParametricCallback(0.1, () -> {
//                        mecanumDrive.setMaxPower(isRed? 0.5:0.5);//0.8,0.35, 0.9
//                    })
//                    .addPath(new Path(new BezierLine(pick_CORNER_PP_3, pick_CORNER_PP_4)))
//                    .setLinearHeadingInterpolation(pick_CORNER_PP_3.getHeading(), pick_CORNER_PP_4.getHeading())
//                    .addParametricCallback(0.1, () -> {
//                        mecanumDrive.setMaxPower(0.5);
//                    })
//                    .build();
//            pathChain_longShoot_5 = () -> mecanumDrive.pathBuilder()
//                    .addPath(new Path(new BezierCurve(mecanumDrive::getPose, pose_score_goal_long_from_base_PP)))
//                    .setHeadingInterpolation(HeadingInterpolator.linearFromPoint(mecanumDrive::getHeading, pose_score_goal_long_from_base_PP.getHeading()+Math.toRadians(3), 0.8))
//                    .addParametricCallback(0.1, () -> {
//                        new RobotSleep(1000);
//                    })
//                    .build();
//            r4a_1 = new PedroRunner(mecanumDrive, "From_Base_CORNER_Path, ready to intake ball", pathChain_pickCORNERa, 0.8, intakeRow4aTimeout,robotHardware);
//            r4a_5 = new PedroRunner(mecanumDrive, "From_Base_CORNER_Path, go back to shoot", pathChain_longShoot_5,isRed? 0.85 :0.65);
//        }
//        if((isPickup_CORNER && isPickup_GPP)){
//            Pose pick_GPP_1 = isRed ? getProfilePose("RED_GPP_POSE_1") : getProfilePose("BLUE_GPP_POSE_1");
//            pick_GPP_PP_1 = FTCCoordinates.INSTANCE.convertToPedro(pick_GPP_1);
//
//            Pose pick_GPP_2 = isRed ? getProfilePose("RED_GPP_CORNER_POSE_2") : getProfilePose("BLUE_GPP_CORNER_POSE_2");
//            pick_GPP_PP_2 = FTCCoordinates.INSTANCE.convertToPedro(pick_GPP_2);
//
//            pathChain_pickGPP_AFTER_CORNER = mecanumDrive.pathBuilder()
//                    .addPath(new Path(new BezierCurve(pose_score_goal_long_from_base_PP, pick_GPP_PP_1)))
//                    .setHeadingInterpolation(HeadingInterpolator.linearFromPoint(mecanumDrive::getHeading, pick_GPP_PP_1.getHeading(), 0.8))
//                    .addParametricCallback(0.1, () -> {
//                        mecanumDrive.setMaxPower(0.95);
//                    })
//                    .addPath(new Path(new BezierCurve(pick_GPP_PP_1, pick_GPP_PP_2)))
//                    .setConstantHeadingInterpolation(pick_GPP_PP_1.getHeading())
//                    .addParametricCallback(0.1, () -> {
//                        mecanumDrive.setMaxPower(0.5);
//                    })
//                    .build();
//            pathChain_longShoot_5 = () -> mecanumDrive.pathBuilder()
//                    .addPath(new Path(new BezierCurve(mecanumDrive::getPose, pose_score_goal_long_from_base_PP)))
//                    .setHeadingInterpolation(HeadingInterpolator.linearFromPoint(mecanumDrive::getHeading, pose_score_goal_long_from_base_PP.getHeading()+Math.toRadians(3), 0.8))
//                    .build();
//            r5_1_corner = new PedroRunner(mecanumDrive, "From_Base_CORNER_Path, ready to intake GPP ball", pathChain_pickGPP_AFTER_CORNER);
//            r5_5_corner = new PedroRunner(mecanumDrive, "From_Base_CORNER_Path, go back to long shoot", pathChain_longShoot_5,0.85); //same shooting location as after pickup corner balls
//        }
//        if((isPickup_CORNER && isPickup_RANDOMLY_BASE_WALL)){
//            Pose pick_CORNERb_1 = isRed ? getProfilePose("RED_CORNER2_BASE_POSE_1") : getProfilePose("BLUE_CORNER2_BASE_POSE_1");
//            Pose pick_CORNERb_PP_1 = FTCCoordinates.INSTANCE.convertToPedro(pick_CORNERb_1);
//
//            Pose pick_CORNERb_2 = isRed ? getProfilePose("RED_CORNER2_BASE_POSE_2") : getProfilePose("BLUE_CORNER2_BASE_POSE_2");
//            Pose pick_CORNERb_PP_2 = FTCCoordinates.INSTANCE.convertToPedro(pick_CORNERb_2);
//
//            Pose pick_CORNERb_3 = isRed ? getProfilePose("RED_CORNER2_BASE_POSE_3") : getProfilePose("BLUE_CORNER2_BASE_POSE_3");
//            Pose pick_CORNERb_PP_3 = FTCCoordinates.INSTANCE.convertToPedro(pick_CORNERb_3);
//
//            Pose pick_CORNERb_4 = isRed ? getProfilePose("RED_CORNER2_BASE_POSE_4") : getProfilePose("BLUE_CORNER2_BASE_POSE_4");
//            Pose pick_CORNERb_PP_4 = FTCCoordinates.INSTANCE.convertToPedro(pick_CORNERb_4);
//
//            pathChain_pickCORNERb_wall = () -> mecanumDrive.pathBuilder()
//                    .addPath(new Path(new BezierCurve(mecanumDrive::getPose, pick_CORNERb_PP_1)))
//                    .setLinearHeadingInterpolation(pose_score_goal_long_from_base_PP.getHeading(), pick_CORNERb_PP_1.getHeading(), 0.8)
//                    .addParametricCallback(0.1, () -> {
//                        mecanumDrive.setMaxPower(0.8);
//                    })
//                    .addPath(new Path(new BezierLine(pick_CORNERb_PP_1, pick_CORNERb_PP_2)))
//                    .setLinearHeadingInterpolation(pick_CORNERb_PP_1.getHeading(), pick_CORNERb_PP_2.getHeading())
//                    .addParametricCallback(0.1, () -> {
//                        mecanumDrive.setMaxPower(0.5);//0.3
//                    })
//                    .addPath(new Path(new BezierLine(pick_CORNERb_PP_2, pick_CORNERb_PP_3)))
//                    .setLinearHeadingInterpolation(pick_CORNERb_PP_2.getHeading(), pick_CORNERb_PP_3.getHeading())
//                    .addParametricCallback(0.1, () -> {
//                        mecanumDrive.setMaxPower(0.5);//0.35, 0.9
//                    })
//                    .addPath(new Path(new BezierLine(pick_CORNERb_PP_3, pick_CORNERb_PP_4)))
//                    .setLinearHeadingInterpolation(pick_CORNERb_PP_3.getHeading(), pick_CORNERb_PP_4.getHeading())
//                    .addParametricCallback(0.1, () -> {
//                        mecanumDrive.setMaxPower(0.8);
//                    })
////                    .addParametricCallback(0.5, () -> {
////                        new IntakeTask(robotHardware,robotProfile, IntakeTask.Mode.OUTTAKE,false);
////                    })
//                    .build();
//            pathChain_longShoot_5 = () -> mecanumDrive.pathBuilder()
//                    .addPath(new Path(new BezierCurve(mecanumDrive::getPose, pose_score_goal_long_from_base_PP)))
//                    .setHeadingInterpolation(HeadingInterpolator.linearFromPoint(mecanumDrive::getHeading, pose_score_goal_long_from_base_PP.getHeading()+Math.toRadians(3), 0.8))
//                    .build();
//            r6_1 = new PedroRunner(mecanumDrive, "From_Base_Cornerb_Wall_Path, ready to intake wall ball", pathChain_pickCORNERb_wall, 0.8,intakeRow6Timeout,robotHardware);
//            r6_5 = new PedroRunner(mecanumDrive, "From_Base_Cornerb_Wall_Path, go back to long shoot", pathChain_longShoot_5,0.85); //same shooting location as after pickup corner balls
//        }
//
//        if (isGoalSide) {
////            taskList.add(new PatternReaderTask(robotHardware, 3000));
//            ParallelComboTask par0 = new ParallelComboTask();
//            par0.add(new FlywheelTask(robotHardware,robotProfile,robotProfile.assParam.baseFlyWVelocity));//3000-12.8V_goal, 3050-12.6V_goal
////            Path p0 = new Path(new BezierLine(beginPose_PP, pose_read_goal_from_goal_PP));
////            p0.setConstantHeadingInterpolation(beginPose_PP.getHeading());
//            Path p0 = new Path(new BezierLine(beginPose_PP, pose_score_goal_from_goal_PP));
//            p0.setLinearHeadingInterpolation(beginPose_PP.getHeading(), pose_score_goal_from_goal_PP.getHeading());
//            PedroRunner pr0 = new PedroRunner(mecanumDrive, "Goal_Shoot_From_Goal_Path_1", p0,0.9);
//            par0.add(pr0);
//            par0.add(new SpindexerRotationTaskNew(robotHardware, robotProfile, robotProfile.autonParam.SHOOT_FIRST_OR_FINAL_ROTATE));
////            par0.add(new PatternReaderTask(robotHardware, 3000));
//            taskList.add(par0);
//
////            Path p1 = new Path(new BezierLine(pose_read_goal_from_goal_PP, pose_score_goal_from_goal_PP));
////            p1.setLinearHeadingInterpolation(pose_read_goal_from_goal_PP.getHeading(), pose_score_goal_from_goal_PP.getHeading(), 0.8);
////            PedroRunner pr1 = new PedroRunner(mecanumDrive, "Goal_Shoot_From_Goal_Path_1", p1,0.85);
////            taskList.add(pr1);
//
////            ParallelComboTask par1 = new ParallelComboTask();
////            SequentialComboTask seq = new SequentialComboTask();
////            par1.add(pr1);
////            par1.add(new RotationBeforeShootTask(robotHardware,RotationBeforeShootTask.Mode.AUTO_FIRST_SHOOT));
////            seq.add(par1);
//            taskList.add(new AllPatternShootTask(robotHardware, robotProfile,false));//0
////            taskList.add(seq);
//        } else {
//            if(!isLongShoot){
//                Path p1 = new Path(new BezierCurve(beginPose_PP, pose_score_goal_from_base2_PP));
//                p1.setLinearHeadingInterpolation(beginPose_PP.getHeading(), pose_score_goal_from_base2_PP.getHeading(), 1);
//                PedroRunner pr1 = new PedroRunner(mecanumDrive, "Goal_Shoot_From_Base_Path", p1,1);
//
//                ParallelComboTask par = new ParallelComboTask();
//                SequentialComboTask seq = new SequentialComboTask();
//                par.add(pr1);
//                par.add(new RotationBeforeShootTask(robotHardware,  RotationBeforeShootTask.Mode.AUTO_FIRST_SHOOT));
//                par.add(new FlywheelTask(robotHardware,robotProfile,robotProfile.assParam.baseFlyWVelocity));//3000-12.8V_goal, 3050-12.6V_goal
//                taskList.add(par);
//                taskList.add(new AllPatternShootTask(robotHardware, robotProfile, false));
//            }else{
//                Path p1 = new Path(new BezierCurve(beginPose_PP, pose_score_goal_long_from_base_PP));
//                p1.setLinearHeadingInterpolation(beginPose_PP.getHeading(), pose_score_goal_long_from_base_PP.getHeading(), 1);
//                PedroRunner pr1 = new PedroRunner(mecanumDrive, "Long_Shoot_From_Base_Path", p1,1);
//                ParallelComboTask par0 = new ParallelComboTask();
//                par0.add(pr1);
//                par0.add(new RotationBeforeShootTask(robotHardware,  RotationBeforeShootTask.Mode.AUTO_FIRST_SHOOT));
//                taskList.add(par0);
//                taskList.add(new AllPatternShootTask(robotHardware, robotProfile, true));
//            }
//        }
//
//        if(isPickup_CORNER){
//            setPathsNTasks(r4a_1, r4a_5,4);
//            if (isPickup_GPP && !isPickup_RANDOMLY_BASE_WALL){
//                setPathsNTasks(r5_1_corner, r5_5_corner,5);
//            }else if(isPickup_GPP && isPickup_RANDOMLY_BASE_WALL){
//                setPathsNTasks(r5_1_corner, r5_5_corner,5);
//                setPathsNTasks(r6_1,r6_5,6);
//                setPathsNTasks(r6_1,r6_5,7);
//            }else if(!isPickup_GPP && isPickup_RANDOMLY_BASE_WALL){
//                setPathsNTasks(r6_1,r6_5,6);
//                setPathsNTasks(r6_1,r6_5,6);
//                setPathsNTasks(r6_1,r6_5,7);
//
//            }
//        }else if(!isPickup_PPG && !isPickup_PGP && !isPickup_GPP && !isLongShoot) {
//            return taskList;
//        }else if(!isPickup_PGP && !isLongShoot) {
//            if (!isPickup_PPG)
//                setPathsNTasks(r3_1,  r3_5,3);
//            else if (isPickup_PPG)
//                setPathsNTasks(r1_1, r1_5,1);
//        }else if(!isLongShoot){
//            if (!isPickup_PPG && isPickup_GPP) {
//                setPathsNTasks(r2_1, r2_5,2);
//                if(pickup_GATE>0) {
//                    if(pickup_GATE>1){
//                        setPathsNTasks(r2_2, r2_5, 2.5);
//                    }
//                    setPathsNTasks(r2_2, r2_5, 2.5);
//                }
//                setPathsNTasks(r3_1, r3_5,3);
//            } else if (!isPickup_GPP && isPickup_PPG) {
//                setPathsNTasks(r2_1, r2_5,2);
//                if(pickup_GATE>0) {
//                    if(pickup_GATE>1){
//                        setPathsNTasks(r2_2, r2_5, 2.5);
//                    }
//                    setPathsNTasks(r2_2, r2_5, 2.5);
//                    setPathsNTasks(r1_1, r1_5,1);
//                }
//            } else if (!isPickup_PPG && !isPickup_GPP) {
//                setPathsNTasks(r2_1, r2_5,2);
//                if(pickup_GATE>0) {
//                    if(pickup_GATE>1){
//                        setPathsNTasks(r2_2, r2_5, 2.5);
//                    }
//                    setPathsNTasks(r2_2, r2_5, 2.5);
//                }
//            } else if(isPickup_ALL){
////                if(isRow2StartFirst){
//                    setPathsNTasks(r2_1, r2_5, 2);
//                    if(pickup_GATE>0) {
//                        setPathsNTasks(r2_2, r2_5, 2.5);
//                    }
//                    setPathsNTasks(r1_1, r1_5, 1);
////                }else{
////                    setPathsNTasks(r1_1, r1_5, 1);
////                    setPathsNTasks(r2_1, r2_5, 2);
////                    if(isPickup_GATE) {
////                        setPathsNTasks(r2_2, r2_5, 2.5);
////                    }
////                }
//                setPathsNTasks(r3_1, r3_5,3);
//            }
//        }
//
//        if(!isGoalSide){
//            if(!isLongShoot) {
//                pathChain_near_base_parking = () -> mecanumDrive.pathBuilder()
//                        .addPath(new Path(new BezierCurve(mecanumDrive::getPose, parking_from_base_pp)))
//                        .setHeadingInterpolation(HeadingInterpolator.linearFromPoint(mecanumDrive::getHeading, parking_from_base_pp.getHeading(), 0.8))
//                        .build();
//                PedroRunner rParking = new PedroRunner(mecanumDrive, "Ending_Base_Parking_Path", pathChain_near_base_parking, 1);
//                taskList.add(rParking);
//            }else {
////                pathChain_near_base_longshoot_parking = () -> mecanumDrive.pathBuilder()
////                        .addPath(new Path(new BezierCurve(mecanumDrive::getPose, parking_from_base_longshoot_pp)))
////                        .setHeadingInterpolation(HeadingInterpolator.linearFromPoint(mecanumDrive::getHeading, parking_from_base_longshoot_pp.getHeading(), 0.8))
////                        .build();
////                PedroRunner rParking = new PedroRunner(mecanumDrive, "Ending_Base_longshoot_Parking_Path", pathChain_near_base_longshoot_parking, 1);
////                taskList.add(rParking);
//            }
//            taskList.add(new FlywheelTask(robotHardware, robotProfile, 0));
//        }else if(!isPickup_ALL && pickup_GATE==0){
//            pathChain_near_goal_parking = () -> mecanumDrive.pathBuilder()
//                    .addPath(new Path(new BezierCurve(mecanumDrive::getPose,parking_from_goal_pp)))
//                    .setHeadingInterpolation(HeadingInterpolator.linearFromPoint(mecanumDrive::getHeading, parking_from_goal_pp.getHeading(), 0.8))
//                    .build();
//            PedroRunner rParking = new PedroRunner(mecanumDrive, "Ending_Goal_Parking_Path", pathChain_near_goal_parking,1);
//            taskList.add(rParking);
//            taskList.add(new FlywheelTask(robotHardware, robotProfile, 0));
//        }
//        return taskList;
//    }
//
//    void setPathsNTasks(PedroRunner rX_1, PedroRunner rX_5, double rowNum){
//        ParallelComboTask paraIntake1 = new ParallelComboTask();
//        SequentialComboTask s1 = new SequentialComboTask();
//        paraIntake1.add(rX_1);
//        s1.add(new RobotSleep(1000));
//        s1.add(new CheckIncomingBallTask(robotHardware, robotProfile, rowNum==1 ? intakeRow1Timeout
//                : rowNum==2 ? intakeRow2Timeout :rowNum==2.5 ? intakeRow25Timeout: rowNum==3? intakeRow3Timeout:rowNum==4 ? intakeRow4aTimeout
//                :  rowNum==5? intakeRow5Timeout : intakeRow6Timeout ));
//        paraIntake1.add(s1);
//        taskList.add(paraIntake1);
//        SequentialComboTask s2 = new SequentialComboTask();
//        if(rowNum !=7) {
//            ParallelComboTask paraShoot1 = new ParallelComboTask();
//            paraShoot1.add(new SpindexerRotationTaskNew(robotHardware, robotProfile, robotProfile.autonParam.SHOOT_FIRST_OR_FINAL_ROTATE));
//            paraShoot1.add(new FlywheelTask(robotHardware, robotProfile, (isGoalSide && !isLongShoot) ? robotProfile.assParam.baseFlyWVelocity : robotProfile.assParam.baseLongFlyVelocity));
//            paraShoot1.add(new IntakeTask(robotHardware, robotProfile, IntakeTask.Mode.INTAKE, -1));
//            paraShoot1.add(rX_5);
//            if(rowNum == 1 || rowNum == 3) {
//                paraShoot1.add(new RotationBeforeShootTask(robotHardware, rowNum));
//            }
//            s2.add(paraShoot1);
//        }
//        ParallelComboTask paraShoot2 = new ParallelComboTask();
//        paraShoot2.add(new IntakeTask(robotHardware, robotProfile, IntakeTask.Mode.STOP, false));
//        if(rowNum == 1 || rowNum == 2 || rowNum == 2.5 || rowNum == 3) {
//            paraShoot2.add(new AllPatternShootTask(robotHardware, robotProfile,false));
//        }else {
////            if(isRed && rowNum=4){
////
////            }
//            paraShoot2.add(new AllPatternShootTask(robotHardware, robotProfile, true));
//        }
//        s2.add(paraShoot2);
//        taskList.add(s2);
//    }
//
//    Pose getProfilePose (String name){
//        RobotProfile.AutoPose ap = robotProfile.poses.get(name);
//        if (ap == null) {
//            Logger.logFile("Pose entry " + robotProfile.poses.get(name) +
//                    " OR " + robotProfile.poses.get(name + " not available"));
//        }
//        Pose newPose = new Pose(ap.x, ap.y, Math.toRadians(ap.heading));
//        return newPose;
//    }
//}