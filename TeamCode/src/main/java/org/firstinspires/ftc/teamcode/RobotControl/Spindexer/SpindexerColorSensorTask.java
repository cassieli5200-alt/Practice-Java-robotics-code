//package org.firstinspires.ftc.teamcode.RobotControl.Spindexer;
//
//import androidx.annotation.NonNull;
//
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//
//public class SpindexerColorSensorTask implements RobotControl {
//    private boolean isDone;
//    private final RobotHardware robotHardware;
//    private final RobotProfile profile;
//    private final SlotInfo slot;
//    final int cycleNumber = 3;
//    int cycle = 0;
//    RobotHardware.BallColor color = null;
//    RobotHardware.BallColor[] colors;
//
//    public SpindexerColorSensorTask (RobotHardware robotHardware, RobotProfile profile, SlotInfo slot) {
//        this.robotHardware = robotHardware;
//        this.profile = profile;
//        this.slot = slot;
//    }
//
//    @NonNull
//    public String toString() {
//        return "SpindexerColorSensorTask: color: " + slot.ballColor;
//    }
//
//    @Override
//    public void prepare() {
//        cycle = 0;
//        colors = new RobotHardware.BallColor[cycleNumber];
//        isDone = false;
//        if (robotHardware.colorSensorS1 == null) {
//            Logger.logFile("ERROR: Color Sensor is NULL!");
//            isDone = true;
//            return;
//        }
//        Logger.logFile("SpindexerColorSensorTask prepare.");
//    }
//
//    @Override
//    public void execute() {
//        colors[cycle] = robotHardware.getBallColorByProximityAndHsv();
//        ++cycle;
//        if (cycle == cycleNumber) {
//            color = chooseColor(colors);
//            //if (color != null) {
//                slot.ballColor = color;
//            //}
//            isDone = true;
//        }
//    }
//
//    private RobotHardware.BallColor chooseColor(RobotHardware.BallColor[] colors) {
//        int countP = 0, countG = 0, countNone = 0;
//        for(int i = 0; i < colors.length; ++i)
//        {
//            countP += colors[i] == RobotHardware.BallColor.Purple ? 1 : 0;
//            countG += colors[i] == RobotHardware.BallColor.Green ? 1 : 0;
//            countNone += colors[i] == RobotHardware.BallColor.NoBall ? 1 : 0;
//        }
//        if (countP >= 2) return RobotHardware.BallColor.Purple;
//        if (countG >= 2) return RobotHardware.BallColor.Green;
//        if (countNone >= 2) return RobotHardware.BallColor.NoBall;
//        return null;
//    }
//
//
//    @Override
//    public void cleanUp() {
//        Logger.logFile("\"SpindexerColorSensorTask done. Color: " + slot.ballColor);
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
