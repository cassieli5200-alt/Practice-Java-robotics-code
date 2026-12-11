//package org.firstinspires.ftc.teamcode.RobotControl;
//
//import androidx.annotation.NonNull;
//
//import com.pedropathing.follower.Follower;
//
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//
//public class HoldRobotTask implements RobotControl {
//    boolean isDone;
//    RobotHardware robotHardware;
//    private final Mode mode;
//    Follower follower;
//
//
//    public enum Mode {HOLD, FREE}
//
//    public HoldRobotTask(RobotHardware robotHardware, RobotProfile profile, Mode mode) {
//        this.robotHardware = robotHardware;
//        this.mode = mode;
//        follower = robotHardware.getMecanumDrive();
//    }
//
//    @NonNull
//    public String toString() {
//        return "PLANT TASK: " + mode + " Current Pos " + follower.getPose();
//    }
//
//    @Override
//    public void prepare() {
//        isDone = false;
//        switch (mode) {
//            case HOLD:
//                follower.update();
//                robotHardware .kickstandMoveToHold();
//                follower.holdPoint(follower.getPose());
//                isDone = true;
//                break;
//            case FREE:
//                follower.update();
//                robotHardware.kickstandMoveUp();
//                follower.breakFollowing();
//                follower.startTeleopDrive(true);
//                isDone = true;
//                break;
//        }
//    }
//
//    @Override
//    public void execute() {
//        isDone = true;
//    }
//
//    @Override
//    public void cleanUp() {
//        Logger.logFile("PLANT TASK DONE: " + mode);
//    }
//
//    @Override
//    public boolean isDone() {
//        return isDone;
//    }
//}
//
