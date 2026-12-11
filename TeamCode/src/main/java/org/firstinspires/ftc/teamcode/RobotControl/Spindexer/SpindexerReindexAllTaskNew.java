//package org.firstinspires.ftc.teamcode.RobotControl.Spindexer;
//
//import androidx.annotation.NonNull;
//
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//import org.firstinspires.ftc.teamcode.RobotControl.SequentialComboTask;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//
//
//public class SpindexerReindexAllTaskNew implements RobotControl {
//    private final RobotHardware robotHardware;
//    private final RobotProfile robotProfile;
//    private final SpindexerInfo spindexerInfo;
//
//    private boolean isDone;
//    SequentialComboTask rotateAll;
//    int closestSlotIndex;
//    long startTime;
//
//    public SpindexerReindexAllTaskNew(RobotHardware robotHardware, RobotProfile robotProfile, SpindexerInfo spindexerInfo) {
//        this.robotHardware = robotHardware;
//        this.robotProfile = robotProfile;
//        this.spindexerInfo = spindexerInfo;
//    }
//
//    @Override
//    public void prepare() {
//        isDone = false;
//        SlotInfo closestSlot = spindexerInfo.getClosestSlotInfo(SpindexerInfo.SLOT_SENSOR_POSITION);
//        closestSlotIndex = closestSlot.slotIndex;
//        Logger.logFile("Spindexer Reindexing Task. Closest Slot index: " + closestSlotIndex);
//        Logger.logFile("Slots: [" + spindexerInfo.slots[0] + "], [" + spindexerInfo.slots[1] + "], [" + spindexerInfo.slots[2] + "]");
//        SpindexerRotationTaskNew rotTask1 = new SpindexerRotationTaskNew(robotHardware, robotProfile, SpindexerInfo.IndexerIntakeDeg[closestSlotIndex]);
//        rotateAll = new SequentialComboTask();
//        rotateAll.add(rotTask1);
//        rotateAll.prepare();
//        rotateAll.execute();
//        startTime = System.currentTimeMillis();
//    }
//
//    @Override
//    public void execute() {
//        boolean isAllColorsDetected = true;
//        for (int i = 0; i < 3; i++) {
//            if (spindexerInfo.slots[i].ballColor == RobotHardware.BallColor.NotIdentified) {
//                isAllColorsDetected = false;
//                robotHardware.getBallColorByProximityAndHsvNTimes(i);
//                robotHardware.getBallColorByProximityAndHsv(i);
//                break;
//            }
//            robotHardware.getBallColorByProximityAndHsvNTimes(i);
//            robotHardware.getBallColorByProximityAndHsv(i);
//        }
//        if ((isAllColorsDetected && rotateAll.isDone()) || (System.currentTimeMillis() - startTime > 2500)) {
//            isDone = true;
//        }
//    }
//
//    @NonNull
//    public String toString() {
//        return "Reindex All Task New";
//    }
//    @Override
//    public void cleanUp() {
//        rotateAll.cleanUp();
//        Logger.logFile("ReindexAllTask Done. Slots: [" + spindexerInfo.slots[0] + "], [" + spindexerInfo.slots[1] + "], [" + spindexerInfo.slots[2] + "]");
//    }
//
//    @Override
//    public boolean isDone() {
//        return isDone;
//    }
//}
