//package org.firstinspires.ftc.teamcode.RobotControl.Shooting;
//
//
//import androidx.annotation.NonNull;
//
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//
//public class FlywheelTask implements RobotControl {
//    RobotHardware robotHardware;
//    double targetVelocity;
//    boolean isReverse;
//
//    public FlywheelTask(RobotHardware robotHardware, RobotProfile profile, double targetVelocity) {
//        this.robotHardware = robotHardware;
//        this.targetVelocity = targetVelocity;
//    }
//
//    @NonNull
//    public String toString() {
//        return "Start Flywheel " + this.targetVelocity + (isReverse ? " Reverse":" Forward ");
//    }
//
//    @Override
//    public void prepare() {
//        if (Math.abs(targetVelocity) > 10)
//            robotHardware.flywheel.setTargetVelocity(targetVelocity);
//        else
//            robotHardware.flywheel.setTargetVelocity(0);
//        Logger.logFile("Flywheel task start with velocity: " + targetVelocity);
//    }
//    @Override
//    public void execute() {
//        /** All the shooting task has a check on velocity themselves
//        long curTime = System.currentTimeMillis();
//        double currentVelocity = robotHardware.flywheel.getVelocity();
//        int newTargetRpm = !isAuto && robotHardware.flywheel.isEngaged() ? robotHardware.getFlywheelTargetRPM() : targetRPM;
//        if (Math.abs(targetRPM - newTargetRpm) > 100) {
//            targetRPM = newTargetRpm;
//            targetTpsVelocity = getFlywheelTargetVelocity(newTargetRpm);
//        }
//        if (Math.abs(currentVelocity - targetTpsVelocity ) < 100) {
//            isDone = true;
//        } else if (curTime - startTime > waitTime) {
//            Logger.logFile("Flywheel task timeout after " +(waitTime/1000)+" sec.");
//            isDone = true;
//        }
//        if (logVelocity) {
//            Logger.logFile(" --- Flywheel Task Velocity TPS: " + currentVelocity + " --  RPM: " + currentVelocity / FlywheelControl.FLYWHEEL_RPM_TO_TPS_VELOCITY);
//        }
//         */
//    }
//
//    @Override
//    public void cleanUp() {
//        double velocityPpr = robotHardware.flywheel.getMotorVelocity();
//        Logger.logFile("Flywheel is done, Velocity: " + velocityPpr);
//    }
//
//    @Override
//    public boolean isDone() {
//        return true;
//    }
//}