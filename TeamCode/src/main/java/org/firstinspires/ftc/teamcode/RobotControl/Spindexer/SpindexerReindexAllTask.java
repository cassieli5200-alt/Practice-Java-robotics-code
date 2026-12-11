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
//public class SpindexerReindexAllTask implements RobotControl {
//    private final RobotHardware robotHardware;
//    private final RobotProfile robotProfile;
//    private final SpindexerInfo spindexerInfo;
//
//    private boolean isDone;
//    SequentialComboTask rotateAll;
//    int closestSlotIndex;
//
//    public SpindexerReindexAllTask(RobotHardware robotHardware, RobotProfile robotProfile, SpindexerInfo spindexerInfo) {
//        this.robotHardware = robotHardware;
//        this.robotProfile = robotProfile;
//        this.spindexerInfo = spindexerInfo;
//    }
//
//    @Override
//    public void prepare() {
//        isDone = false;
//        updateSpindexerInfo();
//        SlotInfo closestSlot = spindexerInfo.getClosestSlotInfo(SpindexerInfo.SLOT_SENSOR_POSITION);
//        closestSlotIndex = closestSlot.slotIndex;
//        Logger.logFile("Spindexer Reindexing Task. Closest Slot index: " + closestSlotIndex);
//        Logger.logFile("Slots: [" + spindexerInfo.slots[0] + "], [" + spindexerInfo.slots[1] + "], [" + spindexerInfo.slots[2] + "]");
//        SpindexerRotationTaskNew rotTask1 = new SpindexerRotationTaskNew(robotHardware, robotProfile, SpindexerInfo.IndexerIntakeDeg[closestSlotIndex]);
//        SpindexerRotationTaskNew rotTask2 = new SpindexerRotationTaskNew(robotHardware, robotProfile, SpindexerInfo.IndexerIntakeDeg[(closestSlotIndex + 1) % SpindexerInfo.NumSlots]);
//        SpindexerRotationTaskNew rotTask3 = new SpindexerRotationTaskNew(robotHardware, robotProfile, SpindexerInfo.IndexerIntakeDeg[(closestSlotIndex + 2) % SpindexerInfo.NumSlots]);
//        rotateAll = new SequentialComboTask();
//        rotateAll.add(rotTask1);
//        rotateAll.add(new SpindexerColorSensorTask(robotHardware, robotProfile, spindexerInfo.slots[closestSlotIndex]));
//        rotateAll.add(rotTask2);
//        rotateAll.add(new SpindexerColorSensorTask(robotHardware, robotProfile, spindexerInfo.slots[(closestSlotIndex + 1) % SpindexerInfo.NumSlots]));
//        rotateAll.add(rotTask3);
//        rotateAll.add(new SpindexerColorSensorTask(robotHardware, robotProfile, spindexerInfo.slots[(closestSlotIndex + 2) % SpindexerInfo.NumSlots]));
//        rotateAll.prepare();
//    }
//
//    @Override
//    public void execute() {
//        rotateAll.execute();
//        updateSpindexerInfo();
//        isDone = rotateAll.isDone();
//    }
//
//    private void updateSpindexerInfo() {
//        double currentAngle = robotHardware.getSpindexerRotDeg();
//        spindexerInfo.updateCurrentAngle(currentAngle);
//    }
//    @NonNull
//    public String toString() {
//        return "Reindex All Task";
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
