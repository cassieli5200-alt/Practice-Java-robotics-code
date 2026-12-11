//package org.firstinspires.ftc.teamcode.RobotControl.Shooting;
//
//import android.content.SharedPreferences;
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
//public class AllPatternShoot_Driver_Task implements RobotControl {
//    RobotHardware robotHardware;
//    RobotProfile robotProfile;
//    double shootCnt, tpsPerMeter, curFlyVelocity, targetVelocity, rowNum, turnPower, curAngle, targetAngle;
//    boolean isRedTeam;
//    long startTime, shootTime;
//    enum Mode { AIM, FLYWHEEL, SHOOT, SHOOT_COMPLETE, SPIN, DONE }
//    Mode mode;
//    int numToShoot, lostTargetCnt;
//    OpMode opMode;
//    Follower follower;
//
//    public AllPatternShoot_Driver_Task(RobotHardware robotHardware, RobotProfile robotProfile, OpMode opMode) {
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
//    public AllPatternShoot_Driver_Task(RobotHardware robotHardware, RobotProfile robotProfile, OpMode opMode, double rowNum){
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
//        mode=Mode.AIM;
//        numToShoot = 3;
//        targetAngle = robotHardware.spindexerRotCtl.getTargetAngleDeg();
//    }
//
//    @Override
//    public void execute() {
//        long currTime = System.currentTimeMillis();
//        if(targetVelocity == 0)
//            targetVelocity = robotHardware.getLastAutonomousFlyWheelTargetVelocity();
//        double flyVelocity = robotHardware.flywheel.flywheelMotor_R.getVelocity();
//
////        if (opMode!=null ){
////            if(opMode.gamepad1.dpad_up )
////                isButton1Hold = true;
////            else if(opMode.gamepad1.right_trigger > 0.2){
////                isButton2Hold = true;
////                Logger.logFile("am I here?");
////            }else if (opMode.gamepad2.x) {
////                isButton3Hold = true;
////            }else if(opMode.gamepad2.a)
////                isButton4Hold = true;
////            else if(opMode.gamepad2.b)
////                isButton5Hold = true;
////            if(!isButton1Hold && !isButton2Hold && !isButton3Hold  && !isButton4Hold && !isButton5Hold)
////                mode = Mode.DONE;
////            Logger.logFile("mode="+mode);
////        }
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
//                targetVelocity = calculateShootVelocity(pose.getX());//0.2
//                robotHardware.flywheel.setTargetVelocity(targetVelocity);
//                if (Math.abs(angle)<(Math.PI/180)*3.5) {
//                    Logger.logFile("cur angle/targetVelocity/dist="+Math.toDegrees(angle)+"/"+targetVelocity+"/"+(pose.getX()));
//                    mode = Mode.FLYWHEEL;
//                    robotHardware.setMotorPower(0,0,0,0);
//                    turnPower = 0;
//                    follower.setTeleOpDrive(0, 0, turnPower);
//                    return;
//                }
//            }
//            follower.setTeleOpDrive(0, 0, turnPower);
//        }
//        if (mode==Mode.FLYWHEEL) {
//            flyVelocity = robotHardware.flywheel.flywheelMotor_R.getVelocity();
//            if((flyVelocity-targetVelocity)>50){
//                robotHardware.flywheel.setTargetVelocity(targetVelocity);
//            }
//            curAngle = robotHardware.spindexerRotCtl.getRotationDegree();
//            if ((flyVelocity - targetVelocity)<=20 && (flyVelocity - targetVelocity)>=-10 //
//                    || (currTime - startTime) > 2000) {//Math.abs(flyVelocity - targetVelocity)<=30
//
//                if(targetAngle==0){
//                    curAngle = curAngle >= 180 ? 360 - curAngle : curAngle;
//                }
//                if(Math.abs(curAngle - targetAngle) <= 15 ){
//                    robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(robotProfile.hardwareSpec.spindexerFlapUpPos));
//                    mode = Mode.SHOOT;
//                    shootTime = currTime;
//                    robotHardware.flywheel.setTargetVelocity(0);
//                }
//            }
//        } else if (mode==Mode.SHOOT) {
//            if ((currTime - shootTime) > 130 ) {//(robotProfile.assParam.shootDelay+30)
//                robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(robotProfile.hardwareSpec.spindexerFlapDownPos));
//                mode = Mode.SHOOT_COMPLETE;
//                robotHardware.flywheel.setTargetVelocity(targetVelocity);
//            }
//        } else if (mode==Mode.SHOOT_COMPLETE) {
//            if (currTime - shootTime > 150 ) {//robotProfile.assParam.shootDelay + 80
//                shootCnt++;
//                Logger.logFile("shoot:"+shootCnt);
//                if (shootCnt == numToShoot) {
//                    Logger.logFile("ASS finished shooting " + numToShoot);
//                    mode = Mode.DONE;
//                    return;
//                } else {
//                    double nextSlot = (Math.round(robotHardware.spindexerRotCtl.getTargetAngleDeg()/120)*120 + 120) % 360;
//
//                    robotHardware.setSpindexerTargetAngleDegree(nextSlot);
//                    robotHardware.spindexerRotCtl.engage();
//                    mode = Mode.SPIN;
//                }
//            }
//        } else if (mode == Mode.SPIN) {
//            double curDeg = robotHardware.spindexerRotCtl.getRotationDegree();
//            targetAngle = robotHardware.spindexerRotCtl.getTargetAngleDeg();
//            if ((currTime - shootTime) > 150){//robotProfile.assParam.shootDelay + 140
//                if((Math.abs(curDeg-targetAngle)<40) ){
//                    startTime = currTime - robotProfile.assParam.maxPowerTurnTime - 1;  // so it won't trigger initial high power turn
//                    mode = Mode.FLYWHEEL;
//                }
//            }
//            if((currTime - shootTime) > 1000){
//                startTime = currTime - robotProfile.assParam.maxPowerTurnTime - 1;  // so it won't trigger initial high power turn
//                mode = Mode.FLYWHEEL;
//            }
////            if(Math.abs(robotHardware.flywheel.flywheelMotor_R.getVelocity() - targetVelocity) > 30){
////                robotHardware.flywheel.setTargetVelocity(targetVelocity);
////                robotHardware.flywheel.spinUp();
//////                robotHardware.flywheel.update();
////                Logger.logFile("reset, abs(curVel - targetVel) > 30");
////            }
////            Logger.logFile("5)curVelocity="+robotHardware.flywheel.flywheelMotor_R.getVelocity());
//        }
//    }
//    @Override
//    public void cleanUp() {
//        robotHardware.flywheel.setTargetVelocity(600);
//        follower.setTeleOpDrive(0, 0, 0);
//        robotHardware.setSpindexerTargetAngleDegree(robotProfile.autonParam.INTAKE_FIRST_FINAL_ROTATION);
//        robotHardware.spindexerRotCtl.engage();
//    }
//
//    @Override
//    public boolean isDone() {
//        return  (mode == Mode.DONE|| System.currentTimeMillis() - startTime > 5000) ? true : false;
//    }
//    private double calculateShootVelocity(double dist) {
//        double velocity = Math.floor((robotProfile.assParam.velocity0 + (dist - robotProfile.assParam.dist0) * tpsPerMeter) / 10) * 10 ;    // round to 10
//        velocity += robotHardware.flywheelVelocityOffset;
//        targetVelocity = velocity;
//        robotHardware.setLastAutonomousFlyWheelTargetVelocity(targetVelocity);
////        Logger.logFile("dist/velocity="+dist + "/"+ targetVelocity);
//        return velocity;
//    }
//}
