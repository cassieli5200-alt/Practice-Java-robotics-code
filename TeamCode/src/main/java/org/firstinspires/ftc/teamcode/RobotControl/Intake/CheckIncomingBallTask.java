//package org.firstinspires.ftc.teamcode.RobotControl.Intake;
//
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//
//public class CheckIncomingBallTask implements RobotControl {
//    RobotHardware robotHardware;
//    boolean isDone, isFirstIn=true;
//    long startTime;
//    RobotProfile robotProfile;
//    int ballCnt, timeout;
//    double curAngle, curTargetAngle, targetAngle;
////    long beginTimeBallTouch;
//    public CheckIncomingBallTask(RobotHardware robotHardware, RobotProfile robotProfile, int timeout) {
//        this.robotHardware = robotHardware;
//        this.robotProfile = robotProfile;
//        this.timeout = timeout;
//    }
//
//    @Override
//    public void prepare() {
//        robotHardware.intakeMotor.setPower(1);
//        robotHardware.intakeMotor2.setPower(1);
////        robotHardware.intakeMotor.setVelocity(robotProfile.hardwareSpec.intakeMotorRPM * RobotHardware.INTAKE_RPM_TO_TPS_VELOCITY);
////        robotHardware.intakeMotor2.setVelocity(robotProfile.hardwareSpec.intakeMotorRPM * RobotHardware.INTAKE_RPM_TO_TPS_VELOCITY);
////        beginTimeBallTouch = System.currentTimeMillis();
//        robotHardware.spindexerRotCtl.setTargetAngleDeg(300);
//        robotHardware.spindexerRotCtl.engage();
//        robotHardware.spindexerRotServo.setPower(0.95);
//        startTime = System.currentTimeMillis();
//        Logger.logFile("prepare intake");
//    }
//
//    @Override
//    public void execute() {
//        curAngle=robotHardware.spindexerRotCtl.getRotationDegree();
//        curTargetAngle = robotHardware.spindexerRotCtl.getTargetAngleDeg();
//
//        if(robotHardware.isBallIntakeDetected() && Math.abs(curTargetAngle-curAngle) < 10){//&& (System.currentTimeMillis() - beginTimeBallTouch)>40
//            ballCnt++;
//            Logger.logFile("ballCnt:" + ballCnt);
////            robotHardware.spindexerRotCtl.engage();
//            double newTargetAngle=0;
//            if(ballCnt<3 ) {
//                newTargetAngle = (Math.floor(curAngle/120)*120+300)%360;
//                robotHardware.setSpindexerTargetAngleDegree(newTargetAngle);
//                robotHardware.spindexerRotCtl.engage();
////                beginTimeBallTouch = System.currentTimeMillis();
//            }
//        }
//
//        isDone = ballCnt == 3;
////        if(isDone){
////            Logger.logFile("isDone:" + isDone);
////            robotHardware.intakeMotor.setPower((double) robotProfile.hardwareSpec.intakeMotorRPM / 1150.0/2);
////            robotHardware.intakeMotor2.setPower((double) robotProfile.hardwareSpec.intakeMotorRPM / 1150.0/2);
////            robotHardware.intakeMotor.setPower((double) robotProfile.hardwareSpec.intakeMotorRPM / 1150.0/4);
////            robotHardware.intakeMotor2.setPower((double) robotProfile.hardwareSpec.intakeMotorRPM / 1150.0/4);
////            robotHardware.intakeMotor.setPower((double) -robotProfile.hardwareSpec.intakeMotorRPM / 1150.0);
////            robotHardware.intakeMotor2.setPower((double) -robotProfile.hardwareSpec.intakeMotorRPM / 1150.0);
////        }
//        if (!isDone && System.currentTimeMillis() - startTime > timeout) {
//            Logger.logFile("timeout="+(System.currentTimeMillis() - startTime));
//            isDone = true;
//        }
//    }
//
//    @Override
//    public void cleanUp() {
////        robotHardware.intakeMotor.setVelocity(-robotProfile.hardwareSpec.intakeMotorRPM * RobotHardware.INTAKE_RPM_TO_TPS_VELOCITY/2);
////        robotHardware.intakeMotor2.setVelocity(-robotProfile.hardwareSpec.intakeMotorRPM * RobotHardware.INTAKE_RPM_TO_TPS_VELOCITY/2);
////        robotHardware.spindexerRotCtl.setTargetAngleDeg(robotProfile.autonParam.SHOOT_FIRST_OR_FINAL_ROTATE);
////        robotHardware.spindexerRotCtl.engage();
//    }
//
//    @Override
//    public boolean isDone() {
//        return isDone;
//    }
//}
