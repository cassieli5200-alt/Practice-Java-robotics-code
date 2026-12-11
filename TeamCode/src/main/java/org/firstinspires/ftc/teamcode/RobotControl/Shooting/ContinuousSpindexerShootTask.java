//package org.firstinspires.ftc.teamcode.RobotControl.Shooting;
//
//import androidx.annotation.NonNull;
//
//import android.content.SharedPreferences;
//
//import com.pedropathing.follower.Follower;
//import com.pedropathing.geometry.Pose;
//
//import org.firstinspires.ftc.teamcode.Autonomous.AutonomousOptions;
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//
//
//public class ContinuousSpindexerShootTask implements RobotControl {
//    private final RobotHardware robotHardware;
//    private final RobotProfile profile;
//    private final double power, powerLong;
//    private final double vel;
//
//    private boolean isDone, isRedTeam, isFlywheelReady, boost;
//    private double tpsPerMeter, targetVel, longOffset;
//    private long startTime, spinStartTime;
//    Follower follower;
//    boolean farShoot, boost1;
//    double targetVelocity;
//
//    public ContinuousSpindexerShootTask(RobotHardware robotHardware, RobotProfile profile, boolean farShoot) {
//        this.robotHardware = robotHardware;
//        this.profile = profile;
//        this.power = profile.hardwareSpec.continuousPower;
//        this.powerLong = profile.hardwareSpec.continuousPowerLong;
//        this.boost = boost;
//        this.longOffset = profile.hardwareSpec.continuousLongOffset;
//        tpsPerMeter = (profile.assParam.velocity1 - profile.assParam.velocity0) /
//                (profile.assParam.dist1 - profile.assParam.dist0);
//        SharedPreferences prefs = AutonomousOptions.getSharedPrefs(robotHardware.getHardwareMap());
//        String startPosMode = prefs.getString(AutonomousOptions.START_POS_MODES_PREF, AutonomousOptions.START_POS_MODES[0]);
//        this.isRedTeam = startPosMode.startsWith("RED");
//        this.follower = robotHardware.getMecanumDrive();
//        this.farShoot = farShoot;
//        if (farShoot){
//            this.vel = getPosAndCalculateShootVelocity(true);
//            robotHardware.hoodDown();
//        }else {
//            this.vel = getPosAndCalculateShootVelocity(false);
//        }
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
//        boost = false;
//        boost1 = false;
//        startTime = System.currentTimeMillis();
//        robotHardware.intakeMotor2.setVelocity(0);
//        robotHardware.intakeMotor.setVelocity(0);
//        if(farShoot){
//            targetVel = vel + robotHardware.flywheelVelocityOffset + profile.hardwareSpec.continuousLongOffset;
//        }else{
//            targetVel = vel + robotHardware.flywheelVelocityOffset;
//        }
//        robotHardware.flywheel.setTargetVelocity(targetVel);
//
////        robotHardware.flywheel.setMotorEnable();
////        robotHardware.flywheel.spinUp();
//        // Keep flap down and spindexer stopped until flywheel is up to speed
//        robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(profile.hardwareSpec.spindexerFlapDownPos));
//        robotHardware.disengageSpindexerRotation();
//        robotHardware.spindexerRotServo.setPower(0);
//    }
//
//    @Override
//    public void execute() {
//        long currTime = System.currentTimeMillis();
//
//        if (!isFlywheelReady) {
//            long currTime1 = System.currentTimeMillis();
//            double flyVelocity = robotHardware.flywheel.getMotorVelocity();
//            boolean atSpeed = Math.abs(flyVelocity - targetVel) <= profile.assParam.veloDelta;
//            boolean spinupTimeout = currTime1 - startTime > 500;
//            Logger.logFile("CONTINUOUS prepare: waiting for flywheel, target=" + targetVel + "curr: " + robotHardware.flywheel.getMotorVelocity());
//            if (atSpeed || spinupTimeout) {
//                isFlywheelReady = true;
//                spinStartTime = currTime;
//                robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(profile.hardwareSpec.spindexerFlapUpPos));
//                robotHardware.kickstandMoveToHold();
//                if (farShoot){
//                    robotHardware.spindexerRotServo.setPower(profile.hardwareSpec.continuousPowerLong);
//                }else{
//                    robotHardware.spindexerRotServo.setPower(power);
//                }
//                Logger.logFile("CONTINUOUS flywheel ready vel=" + flyVelocity + " target=" + targetVel + " timeout=" + spinupTimeout);
//            }
//            return;
//        }
//
////        if (farShoot){
////            robotHardware.spindexerRotServo.setPower(power - 0.5);
////        }else{
////            robotHardware.spindexerRotServo.setPower(power);
////        }
//        if(!boost1){
//            double flyVelocity = robotHardware.flywheel.getMotorVelocity();
//            robotHardware.flywheel.setTargetVelocity(targetVel + profile.hardwareSpec.continuousFlyBoost);
//            //robotHardware.flywheel.setPower(1);
////            robotHardware.flywheel.spinUp();
//            Logger.logFile("CONTINUOUS boost! flyVel=" + robotHardware.flywheel.getMotorVelocity() + " fly target vel: " + robotHardware.flywheel.getMotorVelocity() + "power: " + robotHardware.flywheel.getPower());
//            boost1 = true;
//        }
//        if(farShoot && !boost){
//            double flyVelocity = robotHardware.flywheel.getMotorVelocity();
//            //robotHardware.flywheel.setTargetVelocity(targetVel + profile.hardwareSpec.continuousFlyBoost);
//            robotHardware.flywheel.setPower(1);
////            robotHardware.flywheel.spinUp();
//            Logger.logFile("CONTINUOUS boost! flyVel=" + robotHardware.flywheel.getMotorVelocity() + " fly target vel: " + robotHardware.flywheel.getMotorVelocity() + "power: " + robotHardware.flywheel.getPower());
//            boost = true;
//        }
//        if(currTime - spinStartTime > 1200){
//            robotHardware.kickstandMoveUp();
//            robotHardware.kickstandMoveUp();
//        }
//        if (currTime - spinStartTime > 2000) {
//            robotHardware.spindexerRotServo.setPower(0);
//            robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(profile.hardwareSpec.spindexerFlapDownPos));
//            robotHardware.kickstandMoveUp();
//            robotHardware.kickstandMoveUp();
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
//        robotHardware.kickstandMoveUp();
//        //robotHardware.flywheel.setTargetVelocity(profile.assParam.baseFlyWVelocity);
//    }
//
//    @Override
//    public boolean isDone() {
//        return isDone;
//    }
//
//    public double getPosAndCalculateShootVelocity(boolean farShoot){
//        follower.update();
//        Pose pose = robotHardware.getShootTargetPoseLimeLight(isRedTeam);
//        if (pose==null) {
//            Logger.logFile("ContinuousSpindexer: no target!!!!!!!!!!, using last known vel");
//            if(farShoot){
//               return profile.assParam.baseLongFlyVelocity;
//            }else{
//                return robotHardware.getLastAutonomousFlyWheelTargetVelocity();
//            }
//        }else {
//            double dist = pose.getX() + 0.2;
//
//            if (farShoot) {
//                boolean isAutonomous = false;
//                dist = dist > 3.8 ? isAutonomous ? 3.45 : 3.8 : dist;
//                double velocity = Math.floor((profile.assParam.farVelocity0 + (dist - profile.assParam.farDist0) * tpsPerMeter) / 10) * 10;    // round to 10
//                if ((velocity / 10) % 2 > 0) {
//                    velocity = velocity + 10;
//                }
//                velocity += robotHardware.flywheelVelocityOffset + profile.hardwareSpec.continuous1stBallTune;
//                return velocity;
//            } else {
//                double velocity = Math.floor((profile.assParam.velocity0 + (dist - profile.assParam.dist0) * tpsPerMeter) / 10) * 10;    // round to 10
//                robotHardware.setLastAutonomousFlyWheelTargetVelocity(velocity);
////        Logger.logFile("dist/velocity="+dist + "/"+ targetVelocity);
//                velocity += robotHardware.flywheelVelocityOffset + 50;
//                return velocity;
//            }
//        }
//
//
//
//    }
//}