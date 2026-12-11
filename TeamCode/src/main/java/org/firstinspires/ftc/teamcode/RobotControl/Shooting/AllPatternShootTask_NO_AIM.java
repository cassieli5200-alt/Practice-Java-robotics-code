//package org.firstinspires.ftc.teamcode.RobotControl.Shooting;
//
//import android.content.SharedPreferences;
//
//import org.firstinspires.ftc.teamcode.Autonomous.AutonomousOptions;
//import org.firstinspires.ftc.teamcode.Robot.SimplyPID;
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//
//public class AllPatternShootTask_NO_AIM implements RobotControl {
//    RobotHardware robotHardware;
//    RobotProfile robotProfile;
//    double shootCnt, tpsPerMeter, curFlyVelocity, targetVelocity;
//    boolean isRedTeam, isLong;
//    long startTime, shootTime;
//    enum Mode { FLYWHEEL, SHOOT, SHOOT_COMPLETE, SPIN, DONE }
//    Mode mode;
//    int numToShoot;
//    SimplyPID pid;
//
//    public AllPatternShootTask_NO_AIM(RobotHardware robotHardware, RobotProfile robotProfile) {
//        this.robotHardware = robotHardware;
//        this.robotProfile = robotProfile;
//        robotHardware.isAuto = true;
//        SharedPreferences prefs = AutonomousOptions.getSharedPrefs(robotHardware.getHardwareMap());
//        String startPosMode = prefs.getString(AutonomousOptions.START_POS_MODES_PREF, AutonomousOptions.START_POS_MODES[0]);
//        this.isRedTeam = startPosMode.startsWith("RED");
//        pid = new SimplyPID(0, robotProfile.assParam.turnP, robotProfile.assParam.turnI, robotProfile.assParam.turnD);
//        if (isLong) {
//            tpsPerMeter = (robotProfile.assParam.farVelocity1 - robotProfile.assParam.farVelocity0) /
//                    (robotProfile.assParam.farDist1 - robotProfile.assParam.farDist0);
//        } else {
//            tpsPerMeter = (robotProfile.assParam.velocity1 - robotProfile.assParam.velocity0) /
//                    (robotProfile.assParam.dist1 - robotProfile.assParam.dist0);
//        }
//    }
//
//    public AllPatternShootTask_NO_AIM(RobotHardware robotHardware, RobotProfile robotProfile, boolean isLong) {
//        this(robotHardware, robotProfile);
//        this.isLong = isLong;
//    }
//
//    @Override
//    public void prepare() {
//        robotHardware.initLimelight(9);
//        robotHardware.getMecanumDrive().startTeleopDrive(true);
//        startTime = System.currentTimeMillis();
//        robotHardware.setMotorStopBrake(true);
//        numToShoot = 3;
//        shootCnt = 0;
//        pid.reset();
//        mode = Mode.FLYWHEEL;
//        if (isLong) {
//            robotHardware.hoodDown();
//        } else {
//            robotHardware.hoodUp();
//        }
//        targetVelocity = isLong ? robotProfile.assParam.baseLongFlyVelocity + 150 + robotHardware.flywheelVelocityOffset: robotProfile.assParam.baseFlyWVelocity + robotHardware.flywheelVelocityOffset;
//        robotHardware.flywheel.setTargetVelocity(targetVelocity);
//    }
//
//    @Override
//    public void execute() {
//        long currTime = System.currentTimeMillis();
//        if (mode == Mode.FLYWHEEL) {
//            curFlyVelocity = robotHardware.flywheel.flywheelMotor_R.getVelocity();
//            if ((curFlyVelocity - targetVelocity) >= -10) {
//                double spinDeltaToTarget = robotHardware.spindexerRotCtl.getDeltaToTarget();
//                if ((Math.abs(spinDeltaToTarget) <= 15) || ((currTime - startTime) > 2000)) {
//                    Logger.logFile("Flywheel ready, shoot");
//                    robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(robotProfile.hardwareSpec.spindexerFlapUpPos));
//                    mode = Mode.SHOOT;
//                    shootTime = currTime;
//                }
//            }
//        } else if (mode == Mode.SHOOT) {
//            pid.reset();
//            robotHardware.kickstandMoveToHold();
//            if (currTime - shootTime > robotProfile.assParam.shootDelay) {
//                robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(robotProfile.hardwareSpec.spindexerFlapDownPos));
//                mode = Mode.SHOOT_COMPLETE;
//                robotHardware.flywheel.setTargetVelocity(targetVelocity);
//            }
//        } else if (mode == Mode.SHOOT_COMPLETE) {
//            if (currTime - shootTime > robotProfile.assParam.shootDelay + 20) {
//                shootCnt++;
//                Logger.logFile("Shoot completed:" + shootCnt);
//                if ((shootCnt == numToShoot) || (currTime - startTime > 2000)) {
//                    robotHardware.setSpindexerTargetAngleDegree(robotProfile.autonParam.INTAKE_FIRST_FINAL_ROTATION);
//                    robotHardware.spindexerRotCtl.engage();
//                    mode = Mode.DONE;
//                } else {
//                    double nextSlot = (robotHardware.spindexerRotCtl.getTargetAngleDeg() + 120) % 360;
//                    robotHardware.setSpindexerTargetAngleDegree(nextSlot);
//                    robotHardware.spindexerRotCtl.engage();
//                    mode = Mode.SPIN;
//                }
//            }
//        } else if (mode == Mode.SPIN) {
//            double spinDeltaToTarget = robotHardware.spindexerRotCtl.getDeltaToTarget();
//            if ((currTime - shootTime) > 150) {
//                if (Math.abs(spinDeltaToTarget) < 20) {
//                    Logger.logFile("SpinIndexer almost there:" + shootCnt);
//                    mode = Mode.FLYWHEEL;
//                }
//            }
//            if ((currTime - shootTime) > 1000) {
//                Logger.logFile("SpinIndexer timeout:" + shootCnt);
//                mode = Mode.FLYWHEEL;
//            }
//        }
//    }
//
//    @Override
//    public void cleanUp() {
////        robotHardware.flywheel.spinDown();
//        robotHardware.isAuto = true;
//        robotHardware.spindexerRotCtl.setTargetAngleDeg(robotProfile.autonParam.INTAKE_FIRST_FINAL_ROTATION);
//        robotHardware.spindexerRotCtl.engage();
//        robotHardware.hoodUp();
//        robotHardware.kickstandMoveUp();
//        robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(robotProfile.hardwareSpec.spindexerFlapDownPos));
//    }
//
//    @Override
//    public boolean isDone() {
//        return (mode == Mode.DONE || System.currentTimeMillis() - startTime > 3500);
//    }
//}