//package org.firstinspires.ftc.teamcode.RobotControl.Shooting;
//
//
//import com.pedropathing.geometry.Pose;
//import com.qualcomm.hardware.limelightvision.LLResult;
//
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//
//public class AutoAimGoalTask implements RobotControl {
//    RobotHardware robotHardware;
//    Pose blueAprilPose_PP, redAprilPose_PP,aprilPose, botPose, curPPPose, curDrivePose;
//    double tX, newAngle;
//    int pineLine;
//    boolean isDone, isTurning, IDFound, isRed, isReCorrect;
//    long startTime;
//
//    public AutoAimGoalTask(RobotHardware robotHardware, boolean isRed,boolean isReCorrect, int pineLine){
//        this.robotHardware = robotHardware;
//        this.isRed = isRed;
//        this.isReCorrect = isReCorrect;
//        this.pineLine = pineLine;
//    }
//
//    @Override
//    public void prepare() {
//        robotHardware.initLimelight(pineLine);
//        robotHardware.setMotorStopBrake(true);
//        int ID = robotHardware.findGoal();
//        Logger.logFile("goal ID:"+ID);
//        if(pineLine==0){
//            IDFound = ID ==21 || ID ==22 || ID==23;
//        }else {
//            IDFound = isRed ? ID == 24 : ID == 20;
//        }
//        LLResult result = robotHardware.getLLResult();
//        if (result != null && result.isValid() && IDFound) {
//            tX = result.getTx();
//            Logger.logFile("tX="+tX);
//            botPose = robotHardware.getLLBotPose();
//            curPPPose = getRobotPoseFromCamera();
//            if(curPPPose!=null){
//                if(isReCorrect){
//                    Pose newPose = new Pose(curPPPose.getX(), curDrivePose.getY(),curDrivePose.getHeading()-Math.PI);
//                    Logger.logFile("reCorrectPose:"+newPose);
//                    isDone = true;
//                }else{
//                    robotHardware.getMecanumDrive().setPose(curPPPose);
//                }
//            }
//            curDrivePose = robotHardware.getMecanumDrive().getPose();
//            IDFound = true;
//            Logger.logFile("IDFound!");
//        }
//        startTime = System.currentTimeMillis();
//    }
//
//    @Override
//    public void execute() {
//        robotHardware.getMecanumDrive().update();
//        curDrivePose = robotHardware.getMecanumDrive().getPose();
//        LLResult result = robotHardware.getLLResult();
//        if (result != null && result.isValid() && !IDFound) {
//            tX = result.getTx();
//            Logger.logFile("tx="+tX);
//            while(tX >360){
//                tX -= 360;
//            }
//            curPPPose = getRobotPoseFromCamera();
//            if(curPPPose!=null){
//                Logger.logFile("curPPPose:"+curPPPose);
//                robotHardware.getMecanumDrive().setPose(curPPPose);
//                if(isReCorrect){
//                    Pose newPose = new Pose(curPPPose.getX(), curDrivePose.getY(),curDrivePose.getHeading()-Math.PI);
//                    Logger.logFile("reCorrectPose:"+newPose);
//                    isDone = true;
//                }else{
//                    robotHardware.getMecanumDrive().setPose(curPPPose);
//                }
//            }
//            curDrivePose = robotHardware.getMecanumDrive().getPose();
//            IDFound = true;
//        }else if(IDFound && !isTurning){
//            curDrivePose = robotHardware.getMecanumDrive().getPose();
//            double curDriveHeadingDeg = Math.toDegrees(curDrivePose.getHeading());
//            if (curDrivePose != null) {
//                if(curDriveHeadingDeg>360){
//                    curDriveHeadingDeg -=360;
//                }else if(curDriveHeadingDeg < -360){
//                    curDriveHeadingDeg+=360;
//                }
//
//                curPPPose = getRobotPoseFromCamera();
//                if(curPPPose!=null)
//                    Logger.logFile("curPPPose heading"+ Math.toDegrees(curPPPose.getHeading()));
//                Logger.logFile("tx:" + tX);
//                Logger.logFile("curDriveHeadingDeg:"+curDriveHeadingDeg);
//                boolean isLeft = tX > 0 ? false : true;
////                if(curDriveHeadingDeg<=180) {
////                    newAngle = curDriveHeadingDeg - tX;
////                    Logger.logFile("1.newAngle:"+newAngle);
////                    robotHardware.getMecanumDrive().turn(Math.toRadians(newAngle), isLeft);
////                }else{
//                    newAngle = curDriveHeadingDeg - tX;
//                    Logger.logFile("2.newAngle:"+newAngle);
////                    robotHardware.getMecanumDrive().turn(Math.toRadians(newAngle), isLeft);
//                    robotHardware.getMecanumDrive().turnDegrees(tX, isLeft);//should use tX
//                    robotHardware.getMecanumDrive().turnTo(Math.toRadians(newAngle));//should be destination
////                    robotHardware.getMecanumDrive().turnToDegrees(Math.toRadians(newAngle));
////                }
////                newAngle = curDriveHeadingDeg<=180 ? curDrivePose.getHeading() - Math.toRadians(tX)
////                                                   : -Math.PI*2 + curDrivePose.getHeading() - Math.toRadians(tX);
//                Logger.logFile("adjust to :" + newAngle);
//
//                robotHardware.getMecanumDrive().setMaxPower(0.5);
//                isTurning = true;
//            }
//        }else if(isTurning) {
//            curDrivePose = robotHardware.getMecanumDrive().getPose();
//            double curHeading = Math.toDegrees(curDrivePose.getHeading());
//            Logger.logFile("in isTurning......");
//            Logger.logFile("curDrivePose.getHeading():" + curHeading);
////            Logger.logFile("newAngle:" + newAngle);
//            if (Math.abs(curHeading - newAngle) < 3) {
//                isDone = true;
//                robotHardware.getMecanumDrive().setMaxPower(0);
//                robotHardware.setMotorPower(0, 0, 0, 0);
//            }
//        }
//
//        if(isReCorrect && (System.currentTimeMillis() - startTime)>3000){
//            isDone = true;
//        }
//    }
//
//    @Override
//    public void cleanUp() {
//        Logger.logFile("AutoAimGoal is done");
//        curPPPose = getRobotPoseFromCamera();
//        if(curPPPose!=null) {
//            robotHardware.getMecanumDrive().setPose(curPPPose);
//            Logger.logFile("AutoAimGoalTask, setPose:" + curPPPose);
//        }
//        robotHardware.getMecanumDrive().startTeleopDrive();
//        robotHardware.getMecanumDrive().update();
//    }
//
//    @Override
//    public boolean isDone() {
//        return isDone;
//    }
//
//    private Pose getRobotPoseFromCamera() {
//        botPose = robotHardware.getLLBotPose();
//        if (botPose != null) {
//            return botPose;
//        }
//        return null;
//    }
//}
