//package org.firstinspires.ftc.teamcode.RobotControl.Shooting;
//
//import android.content.SharedPreferences;
//
//import androidx.annotation.NonNull;
//
//import com.pedropathing.follower.Follower;
//
//import org.firstinspires.ftc.teamcode.Autonomous.AutonomousOptions;
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//
//
//public class ContinuousSpindexerShootTask_Auto implements RobotControl {
//    private final RobotHardware robotHardware;
//    private final RobotProfile profile;
//    private final double power;
////    private final double vel;
//
//    private boolean isDone, isRedTeam, isFlywheelReady;
//    private double tpsPerMeter, targetVel;
//    private long startTime, spinStartTime;
//    Follower follower;
//    boolean farShoot;
//    boolean startedSpinning;
//
//    public ContinuousSpindexerShootTask_Auto(RobotHardware robotHardware, RobotProfile profile, boolean farShoot) {
//        this.robotHardware = robotHardware;
//        this.profile = profile;
//        this.power = profile.hardwareSpec.continuousPower;
//        tpsPerMeter = (profile.assParam.velocity1 - profile.assParam.velocity0) /
//                (profile.assParam.dist1 - profile.assParam.dist0);
//        SharedPreferences prefs = AutonomousOptions.getSharedPrefs(robotHardware.getHardwareMap());
//        String startPosMode = prefs.getString(AutonomousOptions.START_POS_MODES_PREF, AutonomousOptions.START_POS_MODES[0]);
//        this.isRedTeam = startPosMode.startsWith("RED");
//        this.follower = robotHardware.getMecanumDrive();
//        this.farShoot = farShoot;
//    }
//
//
//    @NonNull
//    public String toString() {
//        return "ContinuousSpindexerTask: power=" + power;
//    }
//
//    @Override
//    public void prepare() {
//        isDone = false;
//        isFlywheelReady = false;
//        startTime = System.currentTimeMillis();
//        robotHardware.intakeMotor2.setVelocity(0);
//        robotHardware.intakeMotor.setVelocity(0);
//        robotHardware.flywheel.setTargetVelocity(profile.auto2Param.closeShootVel);
//        robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(profile.hardwareSpec.spindexerFlapDownPos));
//        robotHardware.disengageSpindexerRotation();
//        robotHardware.spindexerRotServo.setPower(0);
//        startedSpinning = false;
//    }
//
//    @Override
//    public void execute() {
//        long currTime = System.currentTimeMillis();
//
////        if (!isFlywheelReady) {
////            long currTime1 = System.currentTimeMillis();
////            double flyVelocity = robotHardware.flywheel.getMotorVelocity();
////            boolean atSpeed = Math.abs(flyVelocity - targetVel) <= profile.assParam.veloDelta;
////            boolean spinupTimeout = currTime1 - startTime > 2000;
////            Logger.logFile("CONTINUOUS prepare: waiting for flywheel, target=" + targetVel + "curr: " + robotHardware.flywheel.getMotorVelocity());
////            if (atSpeed || spinupTimeout) {
////                isFlywheelReady = true;
////                spinStartTime = currTime;
////                robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(profile.hardwareSpec.spindexerFlapUpPos));
////                if (farShoot){
////                    robotHardware.spindexerRotServo.setPower(power-0.7);
////                }else{
////                    robotHardware.spindexerRotServo.setPower(power);
////                }
////                Logger.logFile("CONTINUOUS flywheel ready vel=" + flyVelocity + " target=" + targetVel + " timeout=" + spinupTimeout);
////            }
////            return;
////        }
//        isFlywheelReady = true;
//        double flyVelocity = robotHardware.flywheel.getMotorVelocity();
//        ;
//        if(!startedSpinning){
//            spinStartTime = currTime;
//            startedSpinning = true;
//        }
//        robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(profile.hardwareSpec.spindexerFlapUpPos));
//        robotHardware.spindexerRotServo.setPower(power-0.2);
//        Logger.logFile("CONTINUOUS flywheel ready vel=" + flyVelocity + " target=" + targetVel);
////        if (farShoot){
////            robotHardware.spindexerRotServo.setPower(power - 0.5);
////        }else{
////            robotHardware.spindexerRotServo.setPower(power);
////        }
//
////        if(farShoot){
////            double flyVelocity = robotHardware.flywheel.getMotorVelocity();
////            robotHardware.flywheel.spinUp(targetVel + profile.hardwareSpec.continuousFlyBoost);
//////            robotHardware.flywheel.spinUp();
////            Logger.logFile("CONTINUOUS boost! flyVel=" + robotHardware.flywheel.getMotorVelocity() + " fly target vel: " + robotHardware.flywheel.getTargetVelocityTps());
////        }
//
//        if (currTime - spinStartTime > 1500) {
//            robotHardware.spindexerRotServo.setPower(0);
//            robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(profile.hardwareSpec.spindexerFlapDownPos));
//            Logger.logFile("CONTINUOUS Done TIMEOUT! flyVel=" + robotHardware.flywheel.getMotorVelocity());
//            isDone = true;
//        }
//    }
//
//    @Override
//    public void cleanUp() {
//        robotHardware.spindexerRotServo.setPower(0);
//        robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(profile.hardwareSpec.spindexerFlapDownPos));
//        robotHardware.hoodUp();
//    }
//
//    @Override
//    public boolean isDone() {
//        return isDone;
//    }
//
////    public double getPosAndCalculateShootVelocity(boolean farShoot){
////        follower.update();
////        Pose pose = robotHardware.getShootTargetPose();
////        if (pose==null) {
////            Logger.logFile("ContinuousSpindexer: no target!!!!!!!!!!, using last known vel");
////            if(farShoot){
////               return profile.assParam.baseLongFlyVelocity;
////            }else{
////                return robotHardware.getLastAutonomousFlyWheelTargetVelocity();
////            }
////        }else {
////            double dist = pose.getX() + 0.2;
////
////            if (farShoot) {
////                boolean isAutonomous = false;
////                dist = dist > 3.8 ? isAutonomous ? 3.45 : 3.8 : dist;
////                double velocity = Math.floor((profile.assParam.farVelocity0 + (dist - profile.assParam.farDist0) * tpsPerMeter) / 10) * 10;    // round to 10
////                if ((velocity / 10) % 2 > 0) {
////                    velocity = velocity + 10;
////                }
////                velocity += robotHardware.flywheelVelocityOffset + profile.hardwareSpec.continuous1stBallTune;
////                return velocity;
////            } else {
////                double velocity = Math.floor((profile.assParam.velocity0 + (dist - profile.assParam.dist0) * tpsPerMeter) / 10) * 10;    // round to 10
////                robotHardware.setLastAutonomousFlyWheelTargetVelocity(velocity);
//////        Logger.logFile("dist/velocity="+dist + "/"+ targetVelocity);
////                return velocity;
////            }
//        //}
//
//
//
//    }
////}