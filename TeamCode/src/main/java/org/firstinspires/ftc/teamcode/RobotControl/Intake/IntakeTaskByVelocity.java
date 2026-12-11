//package org.firstinspires.ftc.teamcode.RobotControl.Intake;
//
//import androidx.annotation.NonNull;
//
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//
//public class IntakeTaskByVelocity implements RobotControl {
//    boolean isDone;
//    RobotHardware robotHardware;
//    private final Mode mode;
//    private final boolean logVelocity;
//    private double intakeVelocity;
//    long startTime;
//
//    public enum Mode { INTAKE, OUTTAKE, STOP }
//
//    public IntakeTaskByVelocity(RobotHardware robotHardware, RobotProfile profile, Mode mode, boolean logVelocity) {
//        this.robotHardware = robotHardware;
//        this.mode = mode;
//        this.logVelocity = logVelocity;
//        double vel = profile.hardwareSpec.intakeMotorRPM * RobotHardware.INTAKE_RPM_TO_TPS_VELOCITY;
//        switch (mode) {
//            case INTAKE:
//                intakeVelocity = vel;
//                break;
//            case OUTTAKE:
//                intakeVelocity = -vel;
//                break;
//            case STOP:
//                intakeVelocity = 0;
//                break;
//        }
//    }
//
//    @NonNull
//    public String toString() {
//        return "Start Intake Mode: " + mode + " velocity " + intakeVelocity;
//    }
//
//    @Override
//    public void prepare() {
//        isDone = false;
//        robotHardware.intakeMotor.setVelocity(intakeVelocity);
//        robotHardware.intakeMotor2.setVelocity(intakeVelocity);
//        startTime = System.currentTimeMillis();
//        Logger.logFile("Intake task start: velocity set to " + intakeVelocity);
//    }
//
//    @Override
//    public void execute() {
//        isDone = true;
//        return;
////        if (mode == Mode.STOP)
////        {
////            isDone = true;
////            return;
////        }
////        long curTime = System.currentTimeMillis();
////        double velocity = robotHardware.intakeMotor.getVelocity();
////        if (Math.abs(velocity - intakeVelocity) < 10) {
////            isDone = true;
////        } else if (curTime - startTime > 1000) {
////            Logger.logFile("Intake task timeout after 1 seconds.");
////            isDone = true;
////        }
////        if (logVelocity) {
//////            Logger.logFile(" +++ Intake Task Velocity: " + velocity);
////        }
//    }
//
//    @Override
//    public void cleanUp() {
//        Logger.logFile("Intake is done, Velocity: " + robotHardware.intakeMotor.getVelocity());
//    }
//
//    @Override
//    public boolean isDone() {
//        return isDone;
//    }
//}
