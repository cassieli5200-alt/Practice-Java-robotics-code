//package org.firstinspires.ftc.teamcode.RobotControl.Spindexer;
//
//import androidx.annotation.NonNull;
//
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//
//public class SpindexerFlapTask implements RobotControl {
//    private boolean isDone;
//    private final RobotHardware robotHardware;
//    private final RobotProfile profile;
//    private final Mode mode;
//    private int pos;
//    long startTime;
//
//    public enum Mode {
//        UP,
//        DOWN
//    }
//
//
//
//
//
//    public SpindexerFlapTask (RobotHardware robotHardware, RobotProfile profile, Mode mode) {
//        this.robotHardware = robotHardware;
//        this.profile = profile;
//        this.mode = mode;
//
//        switch (mode) {
//            case UP:
//                pos = profile.hardwareSpec.spindexerFlapUpPos;
//                break;
//            default:
//                pos = profile.hardwareSpec.spindexerFlapDownPos;
//                break;
//        }
//    }
//
//    @NonNull
//    public String toString() {
//        return "SpindexerFlap: " + mode + ", Pos: " + pos   ;
//    }
//
//    @Override
//    public void prepare() {
//        isDone = false;
//
//        if (robotHardware.spindexerFlapServo == null) {
//            Logger.logFile("ERROR: Spindexer Flap servo is NULL!");
//            isDone = true;
//            return;
//        }
//
//        Logger.logFile("SpindexerFlap prepare: mode=" + mode);
//        robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(pos));
//        Logger.logFile("converted" + robotHardware.convertToDecimalPosition(pos));
//    }
//
//    @Override
//    public void execute() {
//            isDone = true;
//    }
//
//
//@Override
//public void cleanUp() {
//
//}
//
//@Override
//public boolean isDone() {
//    return isDone;
//}
//}
//
//
//
