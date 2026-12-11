//package org.firstinspires.ftc.teamcode.RobotControl.Intake;
//
//import org.firstinspires.ftc.teamcode.RobotControl.Shooting.FlywheelTask;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//import org.firstinspires.ftc.teamcode.RobotControl.SequentialComboTask;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//
//import java.util.ArrayList;
//
//public class IntakeShootPatternTask implements RobotControl {
//        RobotHardware robotHardware;
//        RobotProfile robotProfile;
//        boolean isDone;
//        ArrayList<Integer> rotateListBeforeShoot = new ArrayList<Integer>();
//        RobotHardware.Pattern pattern;
//        SequentialComboTask seq;
//        FlywheelTask flywheelStopTask;
//        long startTime;
//
//        //this is for intake ball in any order, and shoot in pattern
//        public IntakeShootPatternTask(RobotHardware robotHardware, RobotProfile robotProfile, RobotHardware.Pattern pattern) {
//            this.robotHardware = robotHardware;
//            this.robotProfile = robotProfile;
//            this.pattern = pattern;
//            rotateListBeforeShoot = robotHardware.getRotateListAfterIntakeBeforeShoot();
//        }
//        @Override
//        public void prepare() {
//
////            startTime = System.currentTimeMillis();
////            RobotProfile.AutonParam param = robotProfile.autonParam;
////            flywheelStopTask = new FlywheelTask(robotHardware,robotProfile, 0, false, false, 0);
////
////            seq = new SequentialComboTask();
//////            seq.add(new RobotSleep(100));
////            seq.add(new SpindexerFlapTask(robotHardware,robotProfile, SpindexerFlapTask.Mode.UP));
////            seq.add(new RobotSleep(50));
////            seq.add(new SpindexerFlapTask(robotHardware,robotProfile, SpindexerFlapTask.Mode.DOWN));
//////            seq.add(new RobotSleep(50));
////            seq.add(new IntakeOrderArrangeTask(robotHardware,robotProfile, 2, pattern));
////            seq.add(new RobotSleep(300));
////            seq.add(new SpindexerFlapTask(robotHardware,robotProfile, SpindexerFlapTask.Mode.UP));
////            seq.add(new RobotSleep(50));
////            seq.add(new SpindexerFlapTask(robotHardware,robotProfile, SpindexerFlapTask.Mode.DOWN));
//////            seq.add(new RobotSleep(50));
////            seq.add(new IntakeOrderArrangeTask(robotHardware,robotProfile, 3, pattern));
////            seq.add(new RobotSleep(200));
////            seq.add(new SpindexerFlapTask(robotHardware,robotProfile, SpindexerFlapTask.Mode.UP));
////            seq.add(new RobotSleep(50));
////            seq.add(new SpindexerFlapTask(robotHardware,robotProfile, SpindexerFlapTask.Mode.DOWN));
////            seq.add(new IntakeOrderArrangeTask(robotHardware, robotProfile, 4, RobotHardware.Pattern.NONE));
////            seq.prepare();
//        }
//
//        @Override
//        public void execute()  {
//            if(seq.isDone() ){
//                isDone = true;
//            }else{
//                seq.execute();
//            }
//        }
//
//        @Override
//        public void cleanUp() {
//        }
//
//        @Override
//        public boolean isDone() {
//            return isDone;
//        }
//}
