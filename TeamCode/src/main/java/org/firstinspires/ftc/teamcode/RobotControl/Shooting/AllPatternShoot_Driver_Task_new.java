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
//public class AllPatternShoot_Driver_Task_new implements RobotControl {
//    RobotHardware robotHardware;
//    RobotProfile robotProfile;
//    double shootCnt, tpsPerMeter, flyVelocity, targetVelocity, rowNum, turnPower, curAngle, targetAngle;
//    boolean isRedTeam, isFlapUp, isResetVelocity;
//    long startTime, shootTime;
//    enum Mode { AIM, FLYWHEEL, SHOOT, SHOOT_COMPLETE, SPIN, DONE }
//    Mode mode;
//    int numToShoot, lostTargetCnt;
//    OpMode opMode;
//    Follower follower;
//
//    public AllPatternShoot_Driver_Task_new(RobotHardware robotHardware, RobotProfile robotProfile, OpMode opMode) {
//        this.robotHardware =robotHardware;
//        this.robotProfile =robotProfile;
//        tpsPerMeter = (robotProfile.assParam.velocity1 - robotProfile.assParam.velocity0) /
//                (robotProfile.assParam.dist1 - robotProfile.assParam.dist0);
//        SharedPreferences prefs = AutonomousOptions.getSharedPrefs(robotHardware.getHardwareMap());
//        String startPosMode = prefs.getString(AutonomousOptions.START_POS_MODES_PREF, AutonomousOptions.START_POS_MODES[0]);
//        this.isRedTeam = startPosMode.startsWith("RED");
//        this.follower = robotHardware.getMecanumDrive();
//        this.numToShoot = numToShoot;
//        this.opMode = opMode;
//    }
//
//    public AllPatternShoot_Driver_Task_new(RobotHardware robotHardware, RobotProfile robotProfile, OpMode opMode, double rowNum){
//        this(robotHardware, robotProfile, opMode);
//        this.rowNum = rowNum;
//    }
//
//    @Override
//    public void prepare() {
//        robotHardware.isAuto = true;
//        robotHardware.initLimelight(9);
//        follower.startTeleopDrive();
//        startTime = System.currentTimeMillis();
//        robotHardware.setMotorStopBrake(true);
//        turnPower = 0;
//        shootCnt = 0;
//        mode= Mode.AIM;
//        numToShoot = 3;
//        targetAngle = robotHardware.spindexerRotCtl.getTargetAngleDeg();
//    }
//
//    @Override
//    public void execute() {
//        long currTime = System.currentTimeMillis();
//        if(targetVelocity == 0)
//            targetVelocity = robotHardware.getLastAutonomousFlyWheelTargetVelocity();
////        flyVelocity = robotHardware.flywheel.flywheelMotor_R.getVelocity();
//        if (mode == Mode.AIM) {
//            follower.update();
//            Pose pose = robotHardware.getShootTargetPose();
//            if (pose==null) {
//                // lost track of target, no good
//                Logger.logFile("ASS Lost Target " + lostTargetCnt);
//                lostTargetCnt++;
//                if (lostTargetCnt>10) {
////                    turnPower = 0;
////                    startTime = System.currentTimeMillis();
//                    mode = Mode.DONE;
//                    return;
//                }
//                turnPower = turnPower / 2;
//            }else {
//                double angle = pose.getHeading();
//                Logger.logFile("angle/dist="+Math.toDegrees(angle)+pose.getX());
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
//                targetVelocity = calculateShootVelocity(pose.getX());
//                robotHardware.flywheel.setTargetVelocity(targetVelocity);
//                if (Math.abs(angle)<(Math.PI/180)*4) {
//                    Logger.logFile("cur angle/turnPower="+Math.toDegrees(angle)+"/"+turnPower);
//                    mode = Mode.FLYWHEEL;
//                    robotHardware.setMotorPower(0,0,0,0);
//                    turnPower = 0;
//                    follower.setTeleOpDrive(0, 0, 0);
//                    return;
//                }
//            }
//            follower.setTeleOpDrive(0, 0, turnPower*3/2);
//        }
//        if (mode== Mode.FLYWHEEL) {
//            flyVelocity = robotHardware.flywheel.flywheelMotor_R.getVelocity();
//            curAngle = robotHardware.spindexerRotCtl.getRotationDegree();
//            Logger.logFile("****flyVelocity/targetVelocity/curAngle/targetAngle/dist=" +"/" + flyVelocity + "/"+targetVelocity+"/"+curAngle+"/"+targetAngle);
//            if(Math.abs(curAngle - targetAngle) <= 30){
//
//            }
//            if ((flyVelocity - targetVelocity)<=20 && (flyVelocity - targetVelocity)>=20 //
//                    || (currTime - startTime) > 5000) {//Math.abs(flyVelocity - targetVelocity)<=30
//                Logger.logFile("velocity reached, waiting for spin angle");
//
////                robotHardware.flywheel.spinUp(targetVelocity);
//                if(targetAngle==0){
//                    curAngle = curAngle >= 180 ? 360 - curAngle : curAngle;
//                }
//                if(Math.abs(curAngle - targetAngle) <= 15 ){
//                    Logger.logFile("suppose shoot at this moment");
//                    if(!isFlapUp) {
//                        robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(robotProfile.hardwareSpec.spindexerFlapUpPos));
//                        isFlapUp=true;
//                        Logger.logFile("flapperup:");
//                    }
//                    mode = Mode.SHOOT_COMPLETE;
////                    startTime = System.currentTimeMillis();
//                    robotHardware.flywheel.setTargetVelocity(targetVelocity);
//                    Logger.logFile("1)spinup:"+targetVelocity);
//                }
//            }
//        }  else if (mode== Mode.SHOOT_COMPLETE) {
//            Logger.logFile("SHOOT_COMPLETE mode ");
////            if (currTime - shootTime > 0 ) {//robotProfile.assParam.shootDelay + 80
//                shootCnt++;
//                Logger.logFile("shoot:"+shootCnt);
//                if (shootCnt == numToShoot && (currTime - startTime)>200) {
//                    Logger.logFile("ASS finished shooting " + numToShoot);
//                    isFlapUp = false;
//                    mode = Mode.DONE;
//                    return;
//                } else {
//                    double nextSlot = (Math.round(robotHardware.spindexerRotCtl.getTargetAngleDeg()/120)*120 + 120) % 360;
//
//                    robotHardware.setSpindexerTargetAngleDegree(nextSlot);
//                    robotHardware.spindexerRotCtl.engage();
////                    robotHardware.flywheel.spinUp(targetVelocity);
////                    if(!isResetVelocity && shootCnt == 2) {
////                        targetVelocity +=20;
////                        robotHardware.flywheel.spinUp(targetVelocity);
////                        Logger.logFile("2) spinup:"+targetVelocity);
////                    }
//                    mode = Mode.SPIN;
//                }
////            }
//        } else if (mode == Mode.SPIN) {
//            double curDeg = robotHardware.spindexerRotCtl.getRotationDegree();
//            targetAngle = robotHardware.spindexerRotCtl.getTargetAngleDeg();
//            Logger.logFile("spin mode curDeg/targetAngle="+curDeg + "/" + targetAngle);
////            if ((currTime - shootTime) > 0){//robotProfile.assParam.shootDelay + 140
//                if((Math.abs(curDeg-targetAngle)<50) ){
//                    robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(robotProfile.hardwareSpec.spindexerFlapDownPos));
//                    isFlapUp = false;
////                    robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(robotProfile.hardwareSpec.spindexerFlapUpPos));
//                    startTime = currTime - robotProfile.assParam.maxPowerTurnTime - 1;  // so it won't trigger initial high power turn
//                    mode = Mode.FLYWHEEL;
//                }
////            }
//            if((currTime - shootTime) > 1000){
//                startTime = currTime - robotProfile.assParam.maxPowerTurnTime - 1;  // so it won't trigger initial high power turn
//                mode = Mode.FLYWHEEL;
//            }
//       }
//    }
//    @Override
//    public void cleanUp() {
//        robotHardware.flywheel.setTargetVelocity(600);
//        robotHardware.setSpindexerTargetAngleDegree(robotProfile.autonParam.INTAKE_FIRST_FINAL_ROTATION);
//        robotHardware.spindexerRotCtl.engage();
//        robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(robotProfile.hardwareSpec.spindexerFlapDownPos));
//    }
//
//    @Override
//    public boolean isDone() {
//        return  (mode == Mode.DONE || System.currentTimeMillis() - startTime > 5000) ? true : false;
//    }
//    private double calculateShootVelocity(double dist) {
//        double velocity = Math.floor((robotProfile.assParam.velocity0 + (dist - robotProfile.assParam.dist0) * tpsPerMeter) / 10) * 10 ;    // round to 10
//        if((velocity/10) % 2 > 0){
//            velocity = velocity + 10;
//        }
//        targetVelocity = velocity;
//        robotHardware.setLastAutonomousFlyWheelTargetVelocity(targetVelocity);
//        Logger.logFile("dist/targetvelocity="+dist + "/"+ targetVelocity);
//        return velocity;
//    }
//}
