//package org.firstinspires.ftc.teamcode.RobotControl.Spindexer;
//
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotSleep;
//import org.firstinspires.ftc.teamcode.RobotControl.SequentialComboTask;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//
//import java.util.ArrayList;
//
//public class PatternOrderArrangeTask implements RobotControl {
//    RobotHardware robotHardware;
//    RobotProfile robotProfile;
//    ArrayList<Integer> rotateListBeforeShoot=new ArrayList<Integer>();
//    boolean isDone, isExecuting;
//    double startRotationDeg, desiredDegree;
//    int position;
//    long startTime;
//    RobotControl rotateTask;
//    RobotHardware.Pattern pattern;
//    String unfinishedIdx, colorStr;
//    SequentialComboTask seq=new SequentialComboTask();;
//    SequentialComboTask seq2=new SequentialComboTask();;
//    SpindexerInfo spindexerInfo;
//    RobotHardware.BallColor[] intakeColors;
//    ArrayList<Double> leftoverBalls = new ArrayList<>();
//    int autoGreenBallPosDeg = 120;
//    int[] shootPatternRotationAngles;
//
//    ArrayList<RobotHardware.BallColor> colorList = new ArrayList<>();
//    char[] charArray;
//    public PatternOrderArrangeTask(RobotHardware robotHardware, RobotProfile robotProfile, int position, RobotHardware.Pattern pattern) {
//        this.robotHardware = robotHardware;
//        this.robotProfile = robotProfile;
//        this.position = position;
//        this.pattern = pattern;
//        init();
//    }
//    void init(){
//        if(pattern==RobotHardware.Pattern.PPG){
//            shootPatternRotationAngles = new int[]{(autoGreenBallPosDeg + 120) % 360,  (autoGreenBallPosDeg + 240) % 360, autoGreenBallPosDeg};
//        }else if(pattern==RobotHardware.Pattern.PGP){
//            shootPatternRotationAngles = new int[]{(autoGreenBallPosDeg + 120) % 360, autoGreenBallPosDeg, (autoGreenBallPosDeg + 240) % 360};
//        }else if(pattern==RobotHardware.Pattern.GPP || pattern==RobotHardware.Pattern.NONE){
//            shootPatternRotationAngles = new int[]{autoGreenBallPosDeg, (autoGreenBallPosDeg + 120) % 360,(autoGreenBallPosDeg + 240) % 360};
//        }
//    }
//    @Override
//    public void prepare() {
//        for(RobotHardware.BallColor color:intakeColors){
//            Logger.logFile("detected color :"+color);
//        }
//
//        if(position==4){
//            double curAngle = robotHardware.spindexerRotCtl.getRotationDegree();
//            Logger.logFile("curAngle:"+curAngle);
//            spindexerInfo =robotHardware.spindexer.spindexerInfo;
////            leftoverColors =spindexerInfo.getBallColors();
//            SlotInfo[] slots = spindexerInfo.slots;
//            for(int i=0; i<3; i++){
//                Logger.logFile("slots["+i+"] = "+slots[i].toString());
//                if(slots[i].ballColor!=RobotHardware.BallColor.NoBall){
//                    leftoverBalls.add(slots[i].positionDeg);
//                }
//            }
//            Logger.logFile("size of leftoverColors:"+ leftoverBalls.size());
//            if(leftoverBalls.size()>0) {
//                desiredDegree = leftoverBalls.get(0);
//                leftoverBalls.remove(0);
//                Logger.logFile("desiredDegree:" + desiredDegree);
//                seq = new SequentialComboTask();
//                seq.add(new SpindexerRotationTaskNew(robotHardware, robotProfile, desiredDegree));
//                seq.add(new RobotSleep(100));
//                seq.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.UP));
//                seq.add(new RobotSleep(50));
//                seq.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.DOWN));
//
//                if(leftoverBalls.size()>0){
//                    desiredDegree = leftoverBalls.get(0);
//                    leftoverBalls.remove(0);
//                    seq = new SequentialComboTask();
//                    seq.add(new SpindexerRotationTaskNew(robotHardware, robotProfile, desiredDegree));
//                    seq.add(new RobotSleep(100));
//                    seq.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.UP));
//                    seq.add(new RobotSleep(50));
//                    seq.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.DOWN));
//                }
//                seq.prepare();
//            }
//        }else {
////            rotateListBeforeShoot = robotHardware.getRotateListBeforeShoot();
//            startRotationDeg = robotHardware.spindexerRotCtl.getRotationDegree();
//            Logger.logFile("startRotationDeg:"+startRotationDeg);
////            double desiredDegree = rotateListBeforeShoot.get(position - 1);
////            Logger.logFile("desiredDegree:"+desiredDegree);
//
////            spindexerInfo =robotHardware.spindexer.spindexerInfo;
////            intakeColors =spindexerInfo.getBallColors();
//            double desiredDegree = shootPatternRotationAngles[position - 1];
//            Logger.logFile("desiredDegree:"+desiredDegree);
//            rotateTask = new SpindexerRotationTaskNew(robotHardware, robotProfile, desiredDegree);
//            startTime = System.currentTimeMillis();
//            rotateTask.prepare();
//        }
//    }
//
//    @Override
//    public void execute() {
//       if(position!=4 && robotHardware.spindexerRotServo.getPower()==0 ){
//           double  endRotationAngle = robotHardware.spindexerRotCtl.getRotationDegree();
//           isDone = true;
//       }else if(position==4 &&  !seq.isDone() && !isExecuting){
//           seq.execute();
//           isExecuting = true;
//       }else if(position==4 &&  seq.isDone() && isExecuting) {
//           isDone = true;
//       }
//    }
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
