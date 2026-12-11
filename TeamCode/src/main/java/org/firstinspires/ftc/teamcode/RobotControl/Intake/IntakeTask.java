//package org.firstinspires.ftc.teamcode.RobotControl.Intake;
//
//import androidx.annotation.NonNull;
//
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//
//public class IntakeTask implements RobotControl {
//    boolean isDone;
//    RobotHardware robotHardware;
//    private final Mode mode;
//    private final boolean logVelocity;
//    private double intakePower;
//    long startTime;
//
//    public enum Mode { INTAKE, OUTTAKE, STOP }
//
//    public IntakeTask(RobotHardware robotHardware,RobotProfile profile, Mode mode, boolean logVelocity) {
//        this.robotHardware = robotHardware;
//        this.mode = mode;
//        this.logVelocity = logVelocity;
//        //double vel = profile.hardwareSpec.intakeMotorRPM * RobotHardware.INTAKE_RPM_TO_TPS_VELOCITY;
//        //double power = (double) profile.hardwareSpec.intakeMotorRPM / 1150.0; // approximation, ratio of required velocity to max velocity
//        double power = 1;
//        switch (mode) {
//            case INTAKE:
//                intakePower = 1;
//                break;
//            case OUTTAKE:
//                intakePower = -1;
//                break;
//            case STOP:
//                intakePower = 0;
//                break;
//        }
//    }
//
//    public IntakeTask(RobotHardware robotHardware, RobotProfile profile, Mode mode, double power) {
//        this.robotHardware = robotHardware;
//        this.mode = mode;
//        intakePower = power;
//        this.logVelocity = false;
//    }
//
//    @NonNull
//    public String toString() {
//        return "Start Intake Mode: " + mode + " power " + intakePower;
//    }
//
//    @Override
//    public void prepare() {
//        isDone = false;
//        robotHardware.intakeMotor.setPower(intakePower);
//        robotHardware.intakeMotor2.setPower(intakePower);
//        startTime = System.currentTimeMillis();
//    }
//
//    @Override
//    public void execute() {
//        isDone = true;
//    }
//
//    @Override
//    public void cleanUp() {
//        Logger.logFile("Intake is done, Power1: " + robotHardware.intakeMotor.getPower() + " Power2: " + robotHardware.intakeMotor2.getPower());
//    }
//
//    @Override
//    public boolean isDone() {
//        return isDone;
//    }
//}
//
