//package org.firstinspires.ftc.teamcode.RobotControl.Shooting;
//
////import com.sun.tools.javac.util.StringUtils;
//
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.slf4j.LoggerFactory;
//
//import java.util.ArrayList;
//import org.apache.commons.lang3.StringUtils;
//public class RotationBeforeShootTask implements RobotControl {
//    private static final org.slf4j.Logger log = LoggerFactory.getLogger(RotationBeforeShootTask.class);
//    int greenBallPosDeg, greenBallPosition;
//    RobotHardware.Pattern pattern;
//    RobotHardware robotHardware;
//    double curAngle, targetAngle,rowNum;
//    boolean isDone, isDriverSpecialistPattern;
//    SpindexerInfo spindexerInfo;
//    RobotHardware.BallColor[] intakeColors;
//    ArrayList<Integer> occupiedSpindexerSlotList = new ArrayList<Integer>();
//    Mode mode;
//    public enum Mode { AUTO_FIRST_SHOOT, AUTO_PICKUP_SHOOT, DRIVER_2P1G_SHOOT, DRIVER_GPP_SHOOT, DRIVER_PPG_SHOOT, DRIVER_PGP_SHOOT }
//
//    /*The slots are rotated ccw - due to the surgical tube is on the left side, else the ball(s) can
//      be stuck on the right side. slot[0] is unchanged, slot[1] switchs with slot[2]
//     */
//    public RotationBeforeShootTask(RobotHardware robotHardware, double rowNum){
//        this.robotHardware = robotHardware;
//        this.rowNum = rowNum;
//        this.mode = Mode.AUTO_PICKUP_SHOOT;
//    }
//    public RotationBeforeShootTask(RobotHardware robotHardware,Mode mode){
//        this.robotHardware = robotHardware;
//        this.mode = mode;
//        if(mode == Mode.DRIVER_PPG_SHOOT ||  mode == Mode.DRIVER_PGP_SHOOT || mode == Mode.DRIVER_GPP_SHOOT){
//            isDriverSpecialistPattern = true;
//        }
//    }
//
//    @Override
//    public void prepare() {
//        Logger.logFile("cur/target angle="+robotHardware.spindexerRotCtl.getRotationDegree() +"/"+robotHardware.spindexerRotCtl.getTargetAngleDeg());
//        pattern = robotHardware.getRandomizationPattern();
//        switch (mode) {
//            case AUTO_FIRST_SHOOT:
//                if (pattern == RobotHardware.Pattern.PPG) {
//                    robotHardware.setSpindexerTargetAngleDegree(240);
//                } else if (pattern == RobotHardware.Pattern.PGP) {
//                    robotHardware.setSpindexerTargetAngleDegree(0);
//                } else if (pattern == RobotHardware.Pattern.GPP || pattern == RobotHardware.Pattern.NONE) {
//                    robotHardware.setSpindexerTargetAngleDegree(120);
//                }
//                robotHardware.spindexerRotCtl.engage();
//                break;
//            case AUTO_PICKUP_SHOOT:
//                setShootPattern(rowNum);
//                break;
//            case DRIVER_2P1G_SHOOT:
//                if(robotHardware.getManualColorDetectionGreenPosition()==-1){
//                    setIntakePattern();
//                    Logger.logFile("RotationBeforeShootTask has no ManualColorDetectionGreenPosition");
//                }else{
//                    Logger.logFile("RotationBeforeShootTask has ManualColorDetectionGreenPosition = "+robotHardware.getManualColorDetectionGreenPosition());
//                }
//                break;
//            case DRIVER_PPG_SHOOT:
//                setIntakePattern();
//                Logger.logFile("build PPG manual shoot");
//                break;
//            case DRIVER_PGP_SHOOT:
//                setIntakePattern();
//                Logger.logFile("build PGP manual shoot");
//                break;
//            case DRIVER_GPP_SHOOT:
//                setIntakePattern();
//                Logger.logFile("build GPP manual shoot");
//                break;
//        }
//
//        if(mode == Mode.AUTO_PICKUP_SHOOT || mode == Mode.DRIVER_2P1G_SHOOT){
//            Logger.logFile("pattern="+pattern);
//            if (pattern == RobotHardware.Pattern.PPG) {
//                robotHardware.setSpindexerTargetAngleDegree((greenBallPosDeg + 120) % 360);
//            } else if (pattern == RobotHardware.Pattern.PGP) {
//                robotHardware.setSpindexerTargetAngleDegree((greenBallPosDeg + 240) % 360);
//            } else if (pattern == RobotHardware.Pattern.GPP || pattern == RobotHardware.Pattern.NONE) {
//                robotHardware.setSpindexerTargetAngleDegree(greenBallPosDeg);
//            }
//        }else if(isDriverSpecialistPattern){
//            Logger.logFile("isDriverSpecialistPattern greenBallPosDeg="+greenBallPosDeg);
//            robotHardware.setSpindexerTargetAngleDegree((greenBallPosDeg) % 360);
//        }
//        robotHardware.spindexerRotCtl.engage();
//    }
//
//    @Override
//    public void execute() {
//        curAngle = robotHardware.spindexerRotCtl.getRotationDegree();
//        targetAngle = robotHardware.spindexerRotCtl.getTargetAngleDeg();
//        if(targetAngle==0){
//            curAngle = curAngle >= 180 ? 360 - curAngle : curAngle;
//        }
////        Logger.logFile("curAngle/targetAngle="+curAngle+"/"+targetAngle);
//        if(Math.abs(curAngle - targetAngle) <5){
//            isDone = true;
//        }
//    }
//
//    @Override
//    public void cleanUp() {
//        Logger.logFile("RotationBeforeShootTask is DONE. curAngle/targetAngle="+curAngle+"/"+targetAngle);
//    }
//
//    @Override
//    public boolean isDone() {
//        return isDone;
//    }
//
//    void setShootPattern(double rowNum){
//        Logger.logFile("rowNum="+rowNum);
//        if(rowNum==1){
//            greenBallPosDeg = 240;
//        }else if(rowNum == 2 || rowNum == 4){
//            greenBallPosDeg = 0;
//        }else if(rowNum==3){
//            greenBallPosDeg = 120;
//        }
//    }
//
//    void setIntakePattern() {
//        double curRotationDegree = robotHardware.spindexerRotCtl.getRotationDegree();
//        robotHardware.isAuto = false;
//        robotHardware.clearBulkCache();
//        robotHardware.spindexer.updateSpindexerBallColors(); // reads colors
////        robotHardware.spindexer.updateSpindexerBallColors();
////        robotHardware.spindexer.updateSpindexerBallColors();
//        RobotHardware.BallColor[] intakeColors = new RobotHardware.BallColor[3];
//        if(isDriverSpecialistPattern){
//            for (int slot = 0; slot <= 2; slot++)
//            {
//                intakeColors[slot] = robotHardware.getBallColorByProximityAndHsv(slot);
//            }
//        }
//        if(intakeColors.length==0){
//            intakeColors = robotHardware.spindexer.spindexerInfo.getBallColors();
//        }
//        int colorBallCnt = 0;
//        for (RobotHardware.BallColor color : intakeColors) {
//            Logger.logFile("detected color :" + color);
//            colorBallCnt++;
//        }
//        if (colorBallCnt == 0) {
//            for (int slot = 0; slot <= 2; slot++) {
//                Logger.logFile("slot[" + slot + "]=" + robotHardware.getBallColorByProximityAndHsvNTimes(slot));
//            }
//        }
//        robotHardware.isAuto=true;
//        occupiedSpindexerSlotList.clear();
//
//        //Green is harder to detect, in case it is not returned, by the locations of purple balls, designate the
//        //the last NO BALL slot belong to green ball. This is only for driver opmode. When drivers
//        //manually pickup 2 purple balls and 1 green ball already.
//        String strColors = "";
//        for (int i = 0; i < 3; i++) {
//            Logger.logFile("intakeColors[" + i + "] = " + intakeColors[i]);
//            if (intakeColors[i] == RobotHardware.BallColor.Green) {
//                greenBallPosition = i;
//                strColors += "G";
//            } else if (intakeColors[i] == RobotHardware.BallColor.Purple) {
//                strColors += "P";
//            } else if (intakeColors[i] == RobotHardware.BallColor.NoBall) {
//                strColors += "N";
//            }
//
//            if (intakeColors[i] != RobotHardware.BallColor.NoBall) {
//                if (i == 0)
//                    occupiedSpindexerSlotList.add(120);//occupiedSpindexerSlotList.add((spindexerInfo.slots[i].positionDeg+180)%360);
//                else if (i == 1)
//                    occupiedSpindexerSlotList.add(0);//occupiedSpindexerSlotList.add((spindexerInfo.slots[i].positionDeg+180)%360);
//                else
//                    occupiedSpindexerSlotList.add(240);//occupiedSpindexerSlotList.add((spindexerInfo.slots[i].positionDeg+180)%360);
//            }
//        }
//        int greenBallCnt = StringUtils.countMatches(strColors, "G");
//        int purpleBallCnt = StringUtils.countMatches(strColors, "P");
//        int noBallCnt = StringUtils.countMatches(strColors, "N");
//        Logger.logFile("strColors=" + strColors);
//        greenBallPosition = -1;
//        if (greenBallCnt == 1) {
//            greenBallPosition = strColors.indexOf("G");
//        }else if(noBallCnt==1 && purpleBallCnt==2){
//            greenBallPosition = strColors.indexOf("N");
//        }else{
//            Logger.logFile("strColors="+strColors);
//            pattern = RobotHardware.Pattern.NONE;
//        }
//
//        if(isDriverSpecialistPattern){
//            if(mode == Mode.DRIVER_PPG_SHOOT){
//                if(greenBallPosition == 0)
//                    greenBallPosDeg = 240;
//                else if(greenBallPosition == 1)
//                    greenBallPosDeg = 120;
//                else if(greenBallPosition == 2)
//                    greenBallPosDeg = 0;
//            }else if(mode == Mode.DRIVER_PGP_SHOOT){
//                if(greenBallPosition == 0)
//                    greenBallPosDeg = 0;
//                else if(greenBallPosition == 1)
//                    greenBallPosDeg = 240;
//                else if(greenBallPosition == 2)
//                    greenBallPosDeg = 120;
//            }else if(mode == Mode.DRIVER_GPP_SHOOT){
//                if(greenBallPosition == 0)
//                    greenBallPosDeg = 120;
//                else if(greenBallPosition == 1)
//                    greenBallPosDeg = 0;
//                else if(greenBallPosition == 2)
//                    greenBallPosDeg = 240;
//            }
//        }else {
//            if(greenBallPosition == 0) {
//                greenBallPosDeg = 120;
//            }else if (greenBallPosition == 1) {
//                greenBallPosDeg = 0;
//            }else if (greenBallPosition == 2 || greenBallPosition == -1) {
//                greenBallPosDeg = 240;
//            }
//        }
//        Logger.logFile("green ball position:"+greenBallPosition);
//        Logger.logFile("greenBallPosDeg:"+ greenBallPosDeg);
//    }
//}
