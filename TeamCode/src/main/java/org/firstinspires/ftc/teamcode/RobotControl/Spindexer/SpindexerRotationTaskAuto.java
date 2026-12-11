//package org.firstinspires.ftc.teamcode.RobotControl.Spindexer;
//
//import androidx.annotation.NonNull;
//
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//
///**
// * Use in SSA - Simple Stupid Autonomous, after intake, there should be always
// * 0 - Green, 1,2 - purple
// * this will rotate before shooting, so balls will go in order of the desired pattern using ASS -:)
// */
//public class SpindexerRotationTaskAuto implements RobotControl {
//    private final RobotHardware robotHardware;
//    private long startTime;
//    private final long DEFAULT_TIMEOUT;
//
//
//    public SpindexerRotationTaskAuto(RobotHardware robotHardware, RobotProfile profile) {
//        this.robotHardware = robotHardware;
//        DEFAULT_TIMEOUT = profile.hardwareSpec.spindexerTaskTimeout;
//    }
//
//    @NonNull
//    public String toString() {
//        return "SpindexerRotationAuto";
//    }
//
//    @Override
//    public void prepare() {
//        RobotHardware.Pattern pattern = robotHardware.getRandomizationPattern();
//        double targetAngleDeg = 0;
//        switch (pattern) {
//            case PGP:
//                targetAngleDeg = 240;
//                break;
//            case PPG:
//                targetAngleDeg = 120;
//                break;
//            case GPP:
//                case NONE:
//                targetAngleDeg = 0;
//                break;
//        }
//        robotHardware.setSpindexerTargetAngleDegree(targetAngleDeg);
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
//    }
//
//    @Override
//    public boolean isDone() {
//        return !robotHardware.isSpindexerRotating() || (System.currentTimeMillis()-startTime > DEFAULT_TIMEOUT);
//    }
//}