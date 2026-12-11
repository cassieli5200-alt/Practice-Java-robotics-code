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
//public class SpindexerRotationTaskNew implements RobotControl {
//    private boolean isDone, isSlotRotation;
//    private final RobotHardware robotHardware;
//    private double targetAngleDeg;
//    private long startTime;
//    private final long DEFAULT_TIMEOUT;
//    private RobotProfile profile;
//
//    public SpindexerRotationTaskNew(RobotHardware robotHardware, RobotProfile profile, double targetAngleDeg) {
//        this.robotHardware = robotHardware;
//        this.profile = profile;
//        this.targetAngleDeg = targetAngleDeg;
//        DEFAULT_TIMEOUT = profile.hardwareSpec.spindexerTaskTimeout;
//    }
//
//    public SpindexerRotationTaskNew(RobotHardware robotHardware,   double targetAngleDeg, RobotProfile profile) {
//        this.robotHardware = robotHardware;
//        this.targetAngleDeg = targetAngleDeg;
//        this.isSlotRotation = true;
//        DEFAULT_TIMEOUT = profile.hardwareSpec.spindexerTaskTimeout;
//    }
//
//    @NonNull
//    public String toString() {
//        return "SpindexerRotation: ROTATE_TO " + targetAngleDeg + " deg";
//    }
//
//    @Override
//    public void prepare() {
////        isDone = false;
//        robotHardware.isAuto = true;
//        double curRotationDegree = robotHardware.spindexerRotCtl.getRotationDegree();
//        double targetSpindexerAngle=0;//Math.floor(curAngle/120)*120+300)%360
//        if(isSlotRotation){
//            if(targetAngleDeg==60){
//                targetSpindexerAngle = (Math.ceil(curRotationDegree/120)*120+targetAngleDeg)%360;
//            }else if(targetAngleDeg==120){
//                targetSpindexerAngle = (Math.round(curRotationDegree/120)*120+targetAngleDeg)%360;
//            }else if(targetAngleDeg==240){
//                targetSpindexerAngle = (Math.floor(curRotationDegree/120)*120)%360;
//            }
//            Logger.logFile("output targetSpindexerAngle:"+targetSpindexerAngle);
//            robotHardware.spindexerRotCtl.setTargetAngleDeg(targetSpindexerAngle);
////            robotHardware.spindexerRotCtl.engage();
//        }else {
//            robotHardware.setSpindexerTargetAngleDegree(targetAngleDeg);
//        }
//        robotHardware.engageSpindexerRotation();
//        startTime = System.currentTimeMillis();
//    }
//
//    @Override
//    public void execute() {
//        // just like a regular servo, there's nothing to do at this time
//    }
//
//    @Override
//    public void cleanUp() {
////        robotHardware.isAuto = false;
//    }
//
//    @Override
//    public boolean isDone() {
//        return !robotHardware.isSpindexerRotating() || ((System.currentTimeMillis()-startTime) > DEFAULT_TIMEOUT);
//    }
//}