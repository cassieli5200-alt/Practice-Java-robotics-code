//package org.firstinspires.ftc.teamcode.RobotControl.Spindexer;
//
//import androidx.annotation.NonNull;
//
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//
//
//public class SpindexerRotationTask implements RobotControl {
//    private boolean isDone;
//    private final RobotHardware robotHardware;
//    private final RobotProfile profile;
//    private final Mode mode;
//    private final double targetAngleDeg;
//    private long startTime;
//    private double calculatedTargetAngle;
//
//    private final double ROTATION_POWER;
//    private final double DEFAULT_TOLERANCE;
//    private final long DEFAULT_TIMEOUT;
//
//    public enum Mode {
//        ROTATE_TO_ANGLE,
//        STOP
//    }
//
//    public SpindexerRotationTask(RobotHardware robotHardware, RobotProfile profile, Mode mode, double targetAngleDeg) {
//        this.robotHardware = robotHardware;
//        this.profile = profile;
//        this.mode = mode;
//        this.targetAngleDeg = targetAngleDeg;
//        ROTATION_POWER = profile.hardwareSpec.spindexerRotPower;
//        DEFAULT_TIMEOUT = profile.hardwareSpec.spindexerTaskTimeout;
//        DEFAULT_TOLERANCE = profile.hardwareSpec.spindexerRotTolerance;
//    }
//
//
//
//    @NonNull
//    public String toString() {
//        switch (mode) {
//            case ROTATE_TO_ANGLE:
//                return "SpindexerRotation: ROTATE_TO " + targetAngleDeg + " deg";
//            case STOP:
//                return "SpindexerRotation: STOP";
//
//            default:
//                return "SpindexerRotation: NOT set";
//        }
//    }
//
//    @Override
//    public void prepare() {
//        isDone = false;
//        startTime = System.currentTimeMillis();
//
//        if (robotHardware.spindexerRotServo == null) {
//            Logger.logFile("Spindexer rotation servo is NULL!!!!!!!!!!!!!!!!!");
//            isDone = true;
//            return;
//        }
//        double currentAngle = robotHardware.getSpindexerRotDeg();
//        calculatedTargetAngle = targetAngleDeg;
//        Logger.logFile("SpindexerRotation prepare mode=" + mode + " currentAngle " + currentAngle + ", targetAngle " + targetAngleDeg);
//
//        if (mode == Mode.STOP) {
//            robotHardware.spindexerRotServo.setPower(0);
//            isDone = true;
//        }
//    }
//
//    @Override
//    public void execute() {
//        if (robotHardware.spindexerRotServo == null) {
//            isDone = true;
//            return;
//        }
//
//        double currentAngle = robotHardware.getSpindexerRotDeg();
//        currentAngle = adjustToClosestDirection(currentAngle, targetAngleDeg);
//        long currentTime = System.currentTimeMillis();
//
//        if (currentTime - startTime > DEFAULT_TIMEOUT) {
//            Logger.logFile("SpindexerRotation end bc of TIMEOUT after " + DEFAULT_TIMEOUT + "ms at angle " + currentAngle);
//            robotHardware.spindexerRotServo.setPower(0);
//            isDone = true;
//            return;
//        }
//
//
//        double targetAngle = calculatedTargetAngle;
//        double error = getAngularError(currentAngle, targetAngle);
//
//
//        if (Math.abs(error) < DEFAULT_TOLERANCE) {
//        robotHardware.spindexerRotServo.setPower(0);
//        isDone = true;
//        Logger.logFile("SpindexerRotation COMPLETE at angle " + currentAngle + " target " + targetAngle);
//
//        } else {
//
//            double power = calculatePower(error);
//            // apply negative of that because the angle is counter-clockwise and power acts clockwise
//            robotHardware.spindexerRotServo.setPower(-power);
//            Logger.logFile("SpindexerRotation cur angle: " + + currentAngle + " target " + targetAngle + " ang error:" + error + " power applied: " + power);
//        }
//    }
//
//    private double adjustToClosestDirection(double currentAngle, double targetAngleDeg) {
//        double error = currentAngle - targetAngleDeg;
//        if (error > 180)
//        {
//            currentAngle -= 360;
//        } else if (error < -180)
//        {
//            currentAngle += 360;
//        }
//        return currentAngle;
//    }
//
//    @Override
//    public void cleanUp() {
//        if (robotHardware.spindexerRotServo != null) {
//            robotHardware.spindexerRotServo.setPower(0);
//        }
//        double finalAngle = robotHardware.getSpindexerRotDeg();
//        Logger.logFile("SpindexerRotation final angle!!!!!=" + finalAngle);
//    }
//
//    @Override
//    public boolean isDone() {
//        return isDone;
//    }
//
//
//    private double getAngularError(double current, double target) {
//        double error = target - current;
//
//        if (error > 180)
//        {
//            error -= 360;
//        }
//        else if (error < -180) {
//            error += 360;
//        }
//        return error;
//    }
//
//    private double calculatePower(double error) {
//        // power (clockwise rotation) is opposite to angle error (counterclockwise)
//        double kP = profile.hardwareSpec.spindexerRotPidKp;
//        double power = -error * kP;
//        power = Math.max(-ROTATION_POWER, Math.min(ROTATION_POWER, power));
//        double minPower = profile.hardwareSpec.spindexerRotPowerMin;
//        if (Math.abs(power) > 0.001 && Math.abs(power) < minPower) {
//            power = Math.copySign(minPower, power);
//        }
//         if (Math.abs(power) <= 0.001)
//        {
//            power = 0;
//            isDone = true;
//        }
//        return power;
//    }
//}