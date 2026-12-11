//package org.firstinspires.ftc.teamcode.RobotControl.Shooting;
//
//import android.content.SharedPreferences;
//
//import com.pedropathing.follower.Follower;
//import com.pedropathing.geometry.Pose;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//
//import org.firstinspires.ftc.teamcode.Autonomous.AutonomousOptions;
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//
///**
// * ASS Task is to shot from current slot position and continue on.
// * Please do not add complicate ball color logic in here.  Make sure the 3 balls
// * are in the right color order before calling this task!
// */
//public class AimShootSpinTask implements RobotControl {
//    public enum Mode { AIM, FLYWHEEL, SHOOT, SHOOT_COMPLETE, SPIN, NO_TARGET, DONE }
//    RobotHardware robotHardware;
//    RobotProfile robotProfile;
//    Follower follower;
//    boolean isRed;
//    Mode mode;
//    Pose pose;
//    long startTime, shootTime;
//    int lostTargetCnt;
//    double turnPower = 0;
//    double tpsPerMeter;
//    double targetVelocity;
//    int numToShoot;
//    int shootCnt;
//    OpMode opMode;
//    public AimShootSpinTask(RobotHardware robotHardware, RobotProfile robotProfile, int numToShoot) {
//        this.robotHardware = robotHardware;
//        this.robotProfile = robotProfile;
//        follower = robotHardware.getMecanumDrive();
//        tpsPerMeter = (robotProfile.assParam.velocity1 - robotProfile.assParam.velocity0) /
//                (robotProfile.assParam.dist1 - robotProfile.assParam.dist0);
//        SharedPreferences prefs = AutonomousOptions.getSharedPrefs(robotHardware.getHardwareMap());
//        String startPosMode = prefs.getString(AutonomousOptions.START_POS_MODES_PREF, AutonomousOptions.START_POS_MODES[0]);
//        this.isRed = startPosMode.startsWith("RED");
//        this.numToShoot = numToShoot;
//        opMode = null;
//    }
//
//    public AimShootSpinTask(RobotHardware robotHardware, RobotProfile robotProfile, OpMode opMode) {
//        this.robotHardware = robotHardware;
//        this.robotProfile = robotProfile;
//        follower = robotHardware.getMecanumDrive();
//        tpsPerMeter = (robotProfile.assParam.velocity1 - robotProfile.assParam.velocity0) /
//                (robotProfile.assParam.dist1 - robotProfile.assParam.dist0);
//        SharedPreferences prefs = AutonomousOptions.getSharedPrefs(robotHardware.getHardwareMap());
//        String startPosMode = prefs.getString(AutonomousOptions.START_POS_MODES_PREF, AutonomousOptions.START_POS_MODES[0]);
//        this.isRed = startPosMode.startsWith("RED");
//        this.numToShoot = 3;
//        this.opMode = opMode;
//    }
//
//    public String toString() {
//        return "ASS Task - " + (isRed?"Red":"Blue");
//    }
//
//    @Override
//    public void prepare() {
////        pose = robotHardware.getShootTargetPose(isRed);
////        if (pose==null) {
////            mode = Mode.DONE;
////            Logger.logFile("ASS Task - NO TARGET");
////        }
////        else {
//        mode = Mode.AIM;
//        startTime = System.currentTimeMillis();
//        robotHardware.setMotorStopBrake(true);
//        follower.startTeleopDrive();
//        robotHardware.flywheel.setTargetVelocity(robotProfile.assParam.baseFlyWVelocity);
//        lostTargetCnt = 0;
//        turnPower = 0;
//        shootCnt = 0;
//        Logger.logFile("ASS Task - Prepare isRed:" + isRed + " DrvOp " + (opMode!=null));
////        }
//    }
//
//    private double calculateShootVelocity(double dist) {
//        // Assume linear for now
//        return Math.floor((robotProfile.assParam.velocity0 + (dist - robotProfile.assParam.dist0) * tpsPerMeter) / 10) * 10;    // round to 10
//    }
//
//    @Override
//    public void execute() {
//        // temporary logging velocity here
//        long currTime = System.currentTimeMillis();
//        double flyVelocity = robotHardware.flywheel.flywheelMotor_R.getVelocity();
//        if (opMode!=null && !opMode.gamepad1.y) {
//            mode = Mode.DONE;
//        }
//        if (mode!=Mode.DONE) {
//            follower.update();
//            pose = robotHardware.getShootTargetPose();
//            if (pose==null) {
//                // lost track of target, no good
//                Logger.logFile("ASS Lost Target " + lostTargetCnt);
//                lostTargetCnt++;
//                if (lostTargetCnt>5) {
//                    mode = Mode.DONE;
//                    return;
//                }
//                turnPower = turnPower / 2;
//            }
//            else {
//                double angle = pose.getHeading();
//                lostTargetCnt = 0;
//                turnPower = robotProfile.assParam.turnP * angle;
//                if (currTime - startTime < robotProfile.assParam.maxPowerTurnTime) {
//                    turnPower = Math.signum(turnPower) * robotProfile.assParam.maxTurnPower;
//                }
//                else if (Math.abs(turnPower)<robotProfile.assParam.minTurnPower) {
//                    turnPower = Math.signum(turnPower) * robotProfile.assParam.minTurnPower;
//                }
//                else if (Math.abs(turnPower)>robotProfile.assParam.maxTurnPower) {
//                    turnPower = Math.signum(turnPower) * robotProfile.assParam.maxTurnPower;
//                }
//                //Logger.logFile(("ASS Task - TARGET dist:" + pose.getX() + " Degree" + Math.toDegrees(angle)) + " Power:" + turnPower);
//                targetVelocity = calculateShootVelocity(pose.getX());
//                robotHardware.flywheel.setTargetVelocity(targetVelocity);
//                if (mode==Mode.AIM && Math.abs(angle)<Math.PI/180) {
//                    mode = Mode.FLYWHEEL;
//                    turnPower = 0;
//                    Logger.logFile("ASS FlyWheel mode target velocity:" + targetVelocity);
//                }
//            }
//            follower.setTeleOpDrive(0, 0, turnPower);
//        }
//        if (mode==Mode.FLYWHEEL) {
//            if (Math.abs(flyVelocity - targetVelocity)<robotProfile.assParam.veloDelta || (currTime - startTime)>5000) {
//                mode = Mode.SHOOT;
//                Logger.logFile("ASS Shooting ball " + (shootCnt+1) + " with velocity " + flyVelocity + " Indexer degree " + robotHardware.getSpindexerRotDeg());
//                robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(robotProfile.hardwareSpec.spindexerFlapUpPos));
//                shootTime = currTime;
//            }
//        }
//        else if (mode==Mode.SHOOT) {
//            if (currTime - shootTime > robotProfile.assParam.shootDelay) {
//                robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(robotProfile.hardwareSpec.spindexerFlapDownPos));
//                mode = Mode.SHOOT_COMPLETE;
//            }
//        }
//        else if (mode==Mode.SHOOT_COMPLETE) {
//            if (currTime - shootTime > robotProfile.assParam.shootDelay + 50) {
//                shootCnt++;
//                if (shootCnt==numToShoot) {
//                    Logger.logFile("ASS finished shooting " + numToShoot);
//                    mode = Mode.DONE;
//                }
//                else {
//                    // Spin to next
//                    double nextSlot = (robotHardware.spindexerRotCtl.getTargetAngleDeg() + 120) % 360;
//                    Logger.logFile("ASS Shoot complete, rotate indexer " + nextSlot);
//                    robotHardware.setSpindexerTargetAngleDegree(nextSlot);
//                    mode = Mode.SPIN;
//                }
//            }
//        }
//        else if (mode==Mode.SPIN) {
//            if ((currTime - shootTime > robotProfile.assParam.shootDelay + 70) && !robotHardware.isSpindexerRotating()
//                    || currTime - shootTime > 2000) {
//                Logger.logFile("ASS going for shoot " + (shootCnt+1));
//                startTime = currTime - robotProfile.assParam.maxPowerTurnTime - 1;  // so it won't trigger initial high power turn
//                mode = Mode.FLYWHEEL;   // skip AIM again for now, may want to do Aim again during DriverOp
//            }
//        }
//    }
//
//    @Override
//    public void cleanUp() {
//        robotHardware.flywheel.setTargetVelocity(0);
//        follower.setTeleOpDrive(0, 0, 0);
//    }
//
//    @Override
//    public boolean isDone() {
//        return mode == Mode.DONE || System.currentTimeMillis() - startTime > 5000;
//    }
//}
