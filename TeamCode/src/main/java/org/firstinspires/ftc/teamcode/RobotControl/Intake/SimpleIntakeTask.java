//package org.firstinspires.ftc.teamcode.RobotControl.Intake;
//
//import androidx.annotation.NonNull;
//
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//
//import java.util.ArrayList;
//
//public class SimpleIntakeTask implements RobotControl {
//    private final RobotHardware robotHardware;
//    private final RobotProfile robotProfile;
//    private boolean isDone;
//    RobotHardware.Pattern pattern;
//    long startTime,timeout;
//    int numBalls;
//    int gotBalls;
//    double lastRotation;
//
//    SpindexerInfo spindexerInfo;
//    RobotHardware.BallColor[] intakeColors;
//    ArrayList<Integer> occupiedSpindexerSlotList = new ArrayList<Integer>();
//
//
//    public SimpleIntakeTask(RobotHardware robotHardware, RobotProfile robotProfile, int numBalls, long timeout) {
//        this.robotHardware = robotHardware;
//        this.robotProfile = robotProfile;
//        this.numBalls = numBalls;
//        this.timeout = timeout;
//    }
//
//    @Override
//    public void prepare() {
//        isDone = false;
//        gotBalls = 0;
//        startTime = System.currentTimeMillis();
////        robotHardware.intakeMotor.setVelocity(robotProfile.hardwareSpec.intakeMotorRPM * RobotHardware.INTAKE_RPM_TO_TPS_VELOCITY);
////        robotHardware.intakeMotor2.setVelocity(robotProfile.hardwareSpec.intakeMotorRPM * RobotHardware.INTAKE_RPM_TO_TPS_VELOCITY);
//        robotHardware.intakeMotor.setPower(1);
//        robotHardware.intakeMotor2.setPower(1);
//        //robotHardware.flywheel.setTargetVelocity(robotProfile.assParam.baseFlyWVelocity);
//        robotHardware.setManualColorDetectionGreenPosition(-1);
//        double lastAngle = robotHardware.spindexerRotCtl.getTargetAngleDeg();
//        double targetSpindexerAngle=-1;
//        double curAngle = robotHardware.spindexerRotCtl.getRotationDegree();
////        if(Math.abs(curAngle - 360)<30  || Math.abs(curAngle - 240)<30
////                                        || Math.abs(curAngle-120)<30
////                                        || curAngle<30){
////            targetSpindexerAngle = (Math.floor(curAngle/120)*120+300)%360;//(Math.ceil(robotHardware.spindexerRotCtl.getRotationDegree()/120)*120+60)%360;
////            robotHardware.spindexerRotCtl.setTargetAngleDeg(targetSpindexerAngle);
////            robotHardware.engageSpindexerRotation();
////        }else{
////            targetSpindexerAngle = (Math.floor(curAngle/120)*120+120)%360;
//            robotHardware.spindexerRotCtl.setTargetAngleDeg(300);
//            robotHardware.engageSpindexerRotation();
////        }
//   }
//
//    @Override
//    public void execute() {
//        double currRotation = robotHardware.spindexerRotCtl.getRotationDegree();
//        if (robotHardware.isBallIntakeDetected() && Math.abs(robotHardware.spindexerRotCtl.getTargetAngleDeg()-currRotation)<10) {
//            gotBalls += 1;
//            Logger.logFile("SimpleIntakeTask ball - " + gotBalls);
//            if (gotBalls==numBalls ) {
//                //robotHardware.flywheel.setTargetVelocity(robotProfile.hardwareSpec.flywheelMediumVelocity);
//                isDone = true;
//            }
//            else {
//                double nextSlot = (robotHardware.spindexerRotCtl.getRotationDegree() + 120) % 360;
//                robotHardware.setSpindexerTargetAngleDegree(nextSlot);
//            }
//        }
//        if (System.currentTimeMillis() - startTime > timeout) {
//            isDone = true;
//        }
//    }
//
//    @NonNull
//    public String toString() {
//        return "SimpleIntakeTask for " + numBalls;
//    }
//    @Override
//    public void cleanUp() {
//        robotHardware.setSpindexerTargetAngleDegree(300);
//        robotHardware.spindexerRotCtl.engage();
//        robotHardware.intakeMotor.setPower((double) robotProfile.hardwareSpec.intakeMotorRPM / 1150.0/2);
//        robotHardware.intakeMotor2.setPower((double) robotProfile.hardwareSpec.intakeMotorRPM / 1150.0/2);
//        robotHardware.intakeMotor.setPower((double) robotProfile.hardwareSpec.intakeMotorRPM / 1150.0/4);
//        robotHardware.intakeMotor2.setPower((double) robotProfile.hardwareSpec.intakeMotorRPM / 1150.0/4);
//        robotHardware.intakeMotor.setPower(0);
//    }
//
//    @Override
//    public boolean isDone() {
//        return isDone;
//    }
//}
