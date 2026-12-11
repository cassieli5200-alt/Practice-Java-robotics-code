//package org.firstinspires.ftc.teamcode.RobotControl.Shooting;
//
//import android.content.SharedPreferences;
//
//import com.pedropathing.geometry.Pose;
//
//import org.firstinspires.ftc.teamcode.Autonomous.AutonomousOptions;
//import org.firstinspires.ftc.teamcode.Robot.SimplyPID;
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//
//public class AllPatternShootTask implements RobotControl {
//    RobotHardware robotHardware;
//    RobotProfile robotProfile;
//    double heading, shootCnt, tpsPerMeter, curFlyVelocity, targetVelocity, rowNum, turnPower,
//            curAngle, targetAngle, prevDist;
//    boolean isRedTeam, isLong, isDistCalculated;
//    long startTime, shootTime;
//    enum Mode { AUTO_AIM, FLYWHEEL, SHOOT, SHOOT_COMPLETE, SPIN, DONE }
//    Mode mode;
//    int numToShoot, lostTargetCnt;
//    SimplyPID pid;
//
//    public AllPatternShootTask(RobotHardware robotHardware, RobotProfile robotProfile) {
//        this.robotHardware =robotHardware;
//        this.robotProfile =robotProfile;
//        robotHardware.isAuto = true;
//        SharedPreferences prefs = AutonomousOptions.getSharedPrefs(robotHardware.getHardwareMap());
//        String startPosMode = prefs.getString(AutonomousOptions.START_POS_MODES_PREF, AutonomousOptions.START_POS_MODES[0]);
//        this.isRedTeam = startPosMode.startsWith("RED");
//        pid = new SimplyPID(0, robotProfile.assParam.turnP, robotProfile.assParam.turnI, robotProfile.assParam.turnD);
//        if (isLong) {
//            tpsPerMeter = (robotProfile.assParam.farVelocity1 - robotProfile.assParam.farVelocity0) /
//                    (robotProfile.assParam.farDist1 - robotProfile.assParam.farDist0);
//        }
//        else {
//            tpsPerMeter = (robotProfile.assParam.velocity1 - robotProfile.assParam.velocity0) /
//                    (robotProfile.assParam.dist1 - robotProfile.assParam.dist0);
//        }
//    }
//
//    public AllPatternShootTask(RobotHardware robotHardware, RobotProfile robotProfile,boolean isLong) {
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
//        turnPower = 0;
//        numToShoot = 3;
//        shootCnt = 0;
//        pid.reset();
//        mode = Mode.AUTO_AIM;
//        Logger.logFile("isLong:"+ isLong);
//        if (isLong) {
//            robotHardware.hoodDown();
//        } else {
//            robotHardware.hoodUp();
//        }
//        robotHardware.flywheel.setTargetVelocity(!isLong?robotProfile.assParam.baseLongFlyVelocity:robotProfile.assParam.baseLongFlyVelocity);
//
//    }
//
//    @Override
//    public void execute() {
//        long currTime = System.currentTimeMillis();
//        if (mode==Mode.AUTO_AIM || mode==Mode.FLYWHEEL) {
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
//                Logger.logFile("heading:"+Math.toDegrees(heading));
//                lostTargetCnt = 0;
//                //turnPower = robotProfile.assParam.turnP * heading;
//                turnPower = pid.getOutput(1, -heading);
////                Logger.logFile("turnPower:"+turnPower);
//                if (currTime - startTime < robotProfile.assParam.maxPowerTurnTime) {
//                    turnPower = Math.signum(turnPower) * robotProfile.assParam.maxTurnPower;
//                }
//                else if (Math.abs(turnPower)<robotProfile.assParam.minTurnPowerAuto) {
//                    turnPower = Math.signum(turnPower) * robotProfile.assParam.minTurnPowerAuto;
//                }
//                else if (Math.abs(turnPower)>robotProfile.assParam.maxTurnPower) {
//                    turnPower = Math.signum(turnPower) * robotProfile.assParam.maxTurnPower;
//                }
//                if(!isDistCalculated) {
//                    double dist = pose.getX();
//                    if (Math.abs(dist - prevDist) > 0.05) {
//                        targetVelocity = calculateShootVelocity(dist);
//                        robotHardware.flywheel.setTargetVelocity(targetVelocity);
//                        prevDist = dist;
//                    }
//                    isDistCalculated = true;
//                }
//                if ( mode==Mode.AUTO_AIM && Math.abs(heading)<Math.PI/180*2.1) {//
//                    Logger.logFile("Auto aim done, distance " + prevDist + " heading degree " + Math.toDegrees(heading));
//                    mode = Mode.FLYWHEEL;
//                    turnPower = 0;
//                }
//            }
//            robotHardware.getMecanumDrive().setTeleOpDrive(0, 0, turnPower);
//        }
//        if (mode == Mode.FLYWHEEL) {
//            curFlyVelocity = robotHardware.flywheel.flywheelMotor_R.getVelocity();
//            Logger.logFile("curFlyVelocity/target:"+curFlyVelocity+"/"+targetVelocity);
//            if ((curFlyVelocity - targetVelocity)>=-10 ){
//                double spinDeltaToTarget = robotHardware.spindexerRotCtl.getDeltaToTarget();
//                Logger.logFile("spinDeltaToTarget:"+spinDeltaToTarget);
//                if(Math.abs(spinDeltaToTarget) <= 15 || (currTime - startTime) > 2000){
//                    Logger.logFile("Flywheel ready, shoot");
//                    robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(robotProfile.hardwareSpec.spindexerFlapUpPos));
//                    mode = Mode.SHOOT;
//                    shootTime = currTime;
//                }
//            }
//        } else if (mode == Mode.SHOOT) {
//            pid.reset();
//            if (currTime - shootTime > robotProfile.assParam.shootDelay) {
//                robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(robotProfile.hardwareSpec.spindexerFlapDownPos));
//                mode = Mode.SHOOT_COMPLETE;
//                robotHardware.flywheel.setTargetVelocity(targetVelocity);
//            }
//        } else if (mode == Mode.SHOOT_COMPLETE) {
//            if (currTime - shootTime > robotProfile.assParam.shootDelay + 20) {
//                shootCnt++;
//                Logger.logFile("Shoot completed:"+shootCnt);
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
////            if ((currTime - shootTime) > 150){//doesn't matter,  take 200ms to <40 ,robotProfile.assParam.shootDelay + 110
//                if((Math.abs(spinDeltaToTarget)<20) ){
//                    Logger.logFile("SpinIndexer almost there:"+shootCnt);
//                    startTime = currTime - robotProfile.assParam.maxPowerTurnTime - 1;  // so it won't trigger initial high power turn
//                    mode = Mode.AUTO_AIM;
//                }
////            }
//            if((currTime - shootTime) > 1000){
//                Logger.logFile("SpinIndexer timeout:"+shootCnt);
//                startTime = currTime - robotProfile.assParam.maxPowerTurnTime - 1;  // so it won't trigger initial high power turn
//                mode = Mode.AUTO_AIM;
//            }
//
//        }
//    }
//    @Override
//    public void cleanUp() {
////        robotHardware.flywheel.spinDown();
//        robotHardware.isAuto = true;
//        robotHardware.spindexerRotCtl.setTargetAngleDeg(robotProfile.autonParam.INTAKE_FIRST_FINAL_ROTATION);
//        robotHardware.spindexerRotCtl.engage();
//        robotHardware.hoodUp();
//        robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(robotProfile.hardwareSpec.spindexerFlapDownPos));
//    }
//
//    @Override
//    public boolean isDone() {
//        return  (mode == Mode.DONE|| System.currentTimeMillis() - startTime > 5000) ? true : false;
//    }
//    private double calculateShootVelocity(double dist) {
//        double velocity = 0;
//        if (isLong) {
//            velocity = Math.floor((robotProfile.assParam.farVelocity0 + (dist - robotProfile.assParam.farDist0) * tpsPerMeter) / 10) * 10 ;
//        }
//        else {
//            velocity = Math.floor((robotProfile.assParam.velocity0 + (dist - robotProfile.assParam.dist0) * tpsPerMeter) / 10) * 10 ;
//        }
////        Logger.logFile("shoot velocity:"+velocity);
//        targetVelocity = velocity-30;
//        robotHardware.setLastAutonomousFlyWheelTargetVelocity(targetVelocity);
//        return velocity;
//    }
//}