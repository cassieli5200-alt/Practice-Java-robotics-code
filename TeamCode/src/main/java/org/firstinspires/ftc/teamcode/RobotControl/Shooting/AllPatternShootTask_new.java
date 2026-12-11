//package org.firstinspires.ftc.teamcode.RobotControl.Shooting;
//
//import android.content.SharedPreferences;
//
//import com.pedropathing.geometry.Pose;
//
//import org.firstinspires.ftc.teamcode.Autonomous.AutonomousOptions;
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//
//public class AllPatternShootTask_new implements RobotControl {
//    RobotHardware robotHardware;
//    RobotProfile robotProfile;
//    double heading, shootCnt, tpsPerMeter, curFlyVelocity, targetVelocity, rowNum=-1, turnPower,
//            curAngle,prevAngle, prevVelocity,prevTargetAngle;
//    boolean isRedTeam, isStuck, isResetVelocity;
//    long startTime, shootTime;
//    enum Mode { AUTO_AIM, FLYWHEEL, SHOOT_COMPLETE, SPIN, DONE }
//    Mode mode;
//    int numToShoot, lostTargetCnt,timeout,loopCnt, angleCnt;
//
//    public AllPatternShootTask_new(RobotHardware robotHardware, RobotProfile robotProfile) {
//        this.robotHardware =robotHardware;
//        this.robotProfile =robotProfile;
//        robotHardware.isAuto = true;
//        SharedPreferences prefs = AutonomousOptions.getSharedPrefs(robotHardware.getHardwareMap());
//        String startPosMode = prefs.getString(AutonomousOptions.START_POS_MODES_PREF, AutonomousOptions.START_POS_MODES[0]);
//        this.isRedTeam = startPosMode.startsWith("RED");
//        tpsPerMeter = (robotProfile.assParam.velocity1 - robotProfile.assParam.velocity0) /
//                (robotProfile.assParam.dist1 - robotProfile.assParam.dist0);
//    }
//
//    public AllPatternShootTask_new(RobotHardware robotHardware, RobotProfile robotProfile, double rowNum){
//        this(robotHardware, robotProfile);
//        this.rowNum = rowNum;
//    }
//
//    @Override
//    public void prepare() {
//        robotHardware.initLimelight(9);
//        robotHardware.getMecanumDrive().startTeleopDrive(true);
//        startTime = System.currentTimeMillis();
//        robotHardware.setMotorStopBrake(true);
//        turnPower = 0;
//        numToShoot = 3;
//        timeout = rowNum == 0 ? 1100:930;//1150:950
//        robotHardware.disengageSpindexerRotation();
//        robotHardware.spindexerRotServo.setPower(0);
//        robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(robotProfile.hardwareSpec.spindexerFlapDownPos));
//        robotHardware.flywheel.setTargetVelocity(robotProfile.assParam.baseFlyWVelocity);
//        mode = Mode.AUTO_AIM;
//    }
//
//    @Override
//    public void execute() {
//        long currTime = System.currentTimeMillis();
//        if(targetVelocity == 0){
//            robotHardware.getLastAutonomousFlyWheelTargetVelocity();
//        }
//        if (mode==Mode.AUTO_AIM ) {//|| mode== Mode.FLYWHEEL
//            robotHardware.getMecanumDrive().update();
//            Pose pose = robotHardware.getShootTargetPose();
//            if (pose==null) {
//                // lost track of target, no good
//                Logger.logFile("ASS Lost Target " + lostTargetCnt);
//                lostTargetCnt++;
//                if (lostTargetCnt>15) {
//                    turnPower = 0;
//                    startTime = System.currentTimeMillis();
//                    return;
//                }
//                turnPower = turnPower / 2;
//            }else {
//                heading = pose.getHeading();
//                lostTargetCnt = 0;
//                Logger.logFile("heading:"+Math.toDegrees(heading));
//                turnPower = robotProfile.assParam.turnP * heading;
//                if (currTime - startTime < robotProfile.assParam.maxPowerTurnTime) {
//                    turnPower = Math.signum(turnPower) * robotProfile.assParam.maxTurnPower;
//                }
//                else if (Math.abs(turnPower)<robotProfile.assParam.minTurnPower) {
//                    turnPower = Math.signum(turnPower) * robotProfile.assParam.minTurnPower;
//                }
//                else if (Math.abs(turnPower)>robotProfile.assParam.maxTurnPower) {
//                    turnPower = Math.signum(turnPower) * robotProfile.assParam.maxTurnPower;
//                }
//                targetVelocity = calculateShootVelocity(pose.getX());//+(isRedTeam?0.3:0.2)...+0.2(blue_base),-0.1
//                robotHardware.flywheel.setTargetVelocity(targetVelocity);
//                if (mode== Mode.AUTO_AIM && Math.abs(heading)<Math.PI/180*4) {
//                    Logger.logFile("ASS FlyWheel mode target velocity/cur velocity/heading/dist:" + targetVelocity + "/" + robotHardware.flywheel.flywheelMotor_R.getVelocity() +"/"+ Math.toDegrees(heading)+"/"+pose.getX());
//                    mode = Mode.FLYWHEEL;
//                    turnPower = 0;
//                    robotHardware.setMotorPower(0,0,0,0);
//                    Logger.logFile("currposition:"+robotHardware.getMecanumDrive().getPose());
//                }
//            }
//            robotHardware.getMecanumDrive().setTeleOpDrive(0, 0, turnPower);
//        }
//        if (mode == Mode.FLYWHEEL) {
//            curFlyVelocity = robotHardware.flywheel.flywheelMotor_R.getVelocity();
//            if (Math.abs(curFlyVelocity - targetVelocity)<= robotProfile.assParam.veloDelta){//(curFlyVelocity - targetVelocity)<=20 && !isStuck
//                shootTime = System.currentTimeMillis();
//                robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(robotProfile.hardwareSpec.spindexerFlapUpPos));
//                Logger.logFile("flapperup with cur velocity:"+curFlyVelocity );
//                robotHardware.spindexerRotServo.setPower(0.95);
//                robotHardware.flywheel.setTargetVelocity(targetVelocity+20);
//                mode = Mode.SHOOT_COMPLETE;
//            }
//        }else if (mode == Mode.SHOOT_COMPLETE) {
//            Logger.logFile("curVelocity:"+robotHardware.flywheel.flywheelMotor_R.getVelocity());
////            robotHardware.spindexerRotServo.setPower(0.9);
////            robotHardware.flywheel.setTargetVelocity(targetVelocity+40);
//            if((currTime - shootTime)>timeout){
//                Logger.logFile("shooting over " + timeout + " ms");
//                mode = Mode.DONE;
//            }
//        }
//    }
//    @Override
//    public void cleanUp() {
//        robotHardware.flywheel.setTargetVelocity(0);
//        robotHardware.isAuto = true;
//        robotHardware.spindexerRotCtl.setTargetAngleDeg(robotProfile.autonParam.INTAKE_FIRST_FINAL_ROTATION);
//        robotHardware.spindexerRotCtl.engage();
//        robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(robotProfile.hardwareSpec.spindexerFlapDownPos));
//    }
//
//    @Override
//    public boolean isDone() {
//        return  (mode == Mode.DONE|| System.currentTimeMillis() - startTime > 2000) ? true : false;
//    }
//    private double calculateShootVelocity(double dist) {
//        double velocity = Math.floor((robotProfile.assParam.velocity0 + (dist - robotProfile.assParam.dist0) * tpsPerMeter) / 10) * 10 ;    // round to 10
//        if((velocity/10) % 2 > 0){
//            velocity = velocity + 10;
//        }
//        Logger.logFile("original velocity:"+velocity);
//        targetVelocity = velocity+60;
//        Logger.logFile("new velocity:"+targetVelocity);
//        robotHardware.setLastAutonomousFlyWheelTargetVelocity(targetVelocity);
//        return targetVelocity;
//    }
//}