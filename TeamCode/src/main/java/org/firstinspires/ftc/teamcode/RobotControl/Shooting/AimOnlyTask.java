//package org.firstinspires.ftc.teamcode.RobotControl.Shooting;
//
//import android.content.SharedPreferences;
//
//import com.pedropathing.follower.Follower;
//import com.pedropathing.geometry.Pose;
//
//import org.firstinspires.ftc.teamcode.Autonomous_Test.H_AutonomousOptions;
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//
//
//public class AimOnlyTask implements RobotControl {
//    RobotHardware robotHardware;
//    RobotProfile robotProfile;
//    Follower follower;
//    long startTime;
//    double turnPower;
//    boolean isDone;
//    boolean isRed;
//    double doneTolerance; // in RAD!!
//
//    public AimOnlyTask(RobotHardware robotHardware, RobotProfile robotProfile, boolean isRed) {
//        this(robotHardware, robotProfile, isRed, 1.0);
//    }
//
//    public AimOnlyTask(RobotHardware robotHardware, RobotProfile robotProfile, boolean isRed, double doneToleranceDegrees) {
//        this.robotHardware = robotHardware;
//        this.robotProfile = robotProfile;
//        this.follower = robotHardware.getMecanumDrive();
//        this.isRed = isRed;
//        this.doneTolerance = Math.toRadians(doneToleranceDegrees);
//        SharedPreferences prefs = H_AutonomousOptions.getSharedPrefs(robotHardware.getHardwareMap());
//        String startPosMode = prefs.getString(H_AutonomousOptions.START_POS_MODES_PREF, H_AutonomousOptions.START_POS_MODES[0]);
//    }
//
//    @Override
//    public void prepare() {
//        isDone = false;
//        turnPower = 0;
//        startTime = System.currentTimeMillis();
//        robotHardware.setMotorStopBrake(true);
//        follower.startTeleopDrive();
//        Logger.logFile("AimOnlyTask prepare");
//    }
//
//    @Override
//    public void execute() {
//        follower.update();
//        Pose targetPose = robotHardware.getShootTargetPose();
//        if (targetPose == null) {
//            Logger.logFile("AimOnlyTask: no target pose");
//            follower.setTeleOpDrive(0, 0, 0);
//            if (System.currentTimeMillis() - startTime > robotProfile.auto2Param.aimTaskTimeout) {
//                isDone = true;
//            }
//            return;
//        }
//        double angle = targetPose.getHeading();
//        if ((Math.abs(angle) < Math.PI/180) || (System.currentTimeMillis() - startTime > robotProfile.auto2Param.aimTaskTimeout)) {
//            Logger.logFile("AimOnlyTask DONE angle=" + Math.toDegrees(angle) + " turnPower=" + turnPower);
//            turnPower = 0;
//            follower.setTeleOpDrive(0, 0, 0);
//            robotHardware.setDrivetrainBrake(true);
//            isDone = true;
//            return;
//        }
//        turnPower = robotProfile.assParam.turnP * angle;
//        if (Math.abs(turnPower) < robotProfile.assParam.minTurnPower) {
//            turnPower = Math.signum(turnPower) * robotProfile.assParam.minTurnPower;
//        } else if (Math.abs(turnPower) > robotProfile.assParam.maxTurnPower) {
//            turnPower = Math.signum(turnPower) * robotProfile.assParam.maxTurnPower;
//        }
//        follower.setTeleOpDrive(0, 0, turnPower, false);
//        Logger.logFile("AimOnlyTask angle=" + Math.toDegrees(angle) + " turnPower=" + turnPower);
//    }
//
//    @Override
//    public void cleanUp() {
//        follower.setTeleOpDrive(0, 0, 0);
//        Logger.logFile("AimOnlyTask done");
//    }
//
//    @Override
//    public boolean isDone() {
//        return isDone;
//    }
//}