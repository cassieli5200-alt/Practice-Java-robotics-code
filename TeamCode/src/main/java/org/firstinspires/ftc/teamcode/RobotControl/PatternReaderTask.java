//package org.firstinspires.ftc.teamcode.RobotControl;
//
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//
///**
//Use Limelight to read the artifact pattern April tag, stored the result in RobotHardware.
// Make sure the opMode has robotHardware.initLimelight(0) in the init to have 21-23 as
// acceptable AprilTag code in the filter.
// */
//
//public class PatternReaderTask implements RobotControl {
//    RobotHardware robotHardware;
//    long startTime;
//    long timeout;
//    boolean isDone;
//
//    public PatternReaderTask(RobotHardware robotHardware, long timeout) {
//        this.robotHardware = robotHardware;
//        this.timeout = timeout;
//    }
//
//    public String toString() {
//        return "PatterReaderTask";
//    }
//
//    @Override
//    public void prepare() {
//        isDone = false;
//        startTime = System.currentTimeMillis();
//        robotHardware.isAuto=true;
//    }
//
//    @Override
//    public void execute() {
//        int id = robotHardware.findPattern();
//         switch (id) {
//            case 21:
//                robotHardware.setRandomizationPattern(RobotHardware.Pattern.GPP);
//                isDone = true;
//                break;
//            case 22:
//                robotHardware.setRandomizationPattern(RobotHardware.Pattern.PGP);
//                isDone = true;
//                break;
//            case 23:
//                robotHardware.setRandomizationPattern(RobotHardware.Pattern.PPG);
//                isDone = true;
//                break;
//            default:
//                if (System.currentTimeMillis() - startTime > timeout) {
//                    robotHardware.setRandomizationPattern(RobotHardware.Pattern.NONE);
//                    isDone = true;
//                }
//        }
//    }
//
//    @Override
//    public void cleanUp() {
//        Logger.logFile("PatterReaderTask read " + robotHardware.getRandomizationPattern());
////        robotHardware.isAuto = false;
//        robotHardware.initLimelight(9); // Switch to shoot target read
//    }
//
//    @Override
//    public boolean isDone() {
//        return isDone;
//    }
//}
