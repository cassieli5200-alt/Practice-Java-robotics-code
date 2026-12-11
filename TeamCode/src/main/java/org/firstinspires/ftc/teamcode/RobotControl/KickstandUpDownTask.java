//package org.firstinspires.ftc.teamcode.RobotControl;
//
//import androidx.annotation.NonNull;
//
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//
//public class KickstandUpDownTask implements RobotControl {
//    private boolean isDone;
//    private final RobotHardware robotHardware;
//    private final RobotProfile profile;
//    private final Mode mode;
//    long startTime;
//
//    public enum Mode {
//        UP,
//        DOWN,
//        HOLD
//    }
//
//    public KickstandUpDownTask (RobotHardware robotHardware, RobotProfile profile, Mode mode) {
//        this.robotHardware = robotHardware;
//        this.profile = profile;
//        this.mode = mode;
//    }
//
//    @NonNull
//    public String toString() {
//        return "Kickstand Up/Down task: " + mode;
//    }
//
//    @Override
//    public void prepare() {
//        isDone = false;
//
//        if (robotHardware.kickstandServo1 == null) {
//            Logger.logFile("ERROR: kiskstand servo is NULL!");
//            isDone = true;
//            return;
//        }
//
//        Logger.logFile("Kickstand Up/Down prepare: mode=" + mode);
//        switch (mode) {
//            case UP:
//                robotHardware.kickstandMoveUp();
//                break;
//            case HOLD:
//                robotHardware.kickstandMoveToHold();
//                break;
//            default:
//                robotHardware.kickstandMoveDown();
//                break;
//        }
//        Logger.logFile("kickstand moved " + mode);
//    }
//
//    @Override
//    public void execute() {
//        isDone = true;
//    }
//
//
//    @Override
//    public void cleanUp() {
//
//    }
//
//    @Override
//    public boolean isDone() {
//        return isDone;
//    }
//}
//
//
//
