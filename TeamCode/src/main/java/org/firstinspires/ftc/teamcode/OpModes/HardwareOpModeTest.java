//package org.firstinspires.ftc.teamcode.OpModes;
//
//import static java.lang.String.format;
//
//import android.annotation.SuppressLint;
//import android.content.SharedPreferences;
//import android.util.Log;
//
//import com.pedropathing.geometry.Pose;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.qualcomm.robotcore.hardware.Servo;
//
//import org.firstinspires.ftc.teamcode.Autonomous.AutonomousOptions;
////import org.firstinspires.ftc.teamcode.ShootPatternTask;
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.RobotControl.ComboFactory;
//import org.firstinspires.ftc.teamcode.RobotControl.Intake.IntakeTask;
//import org.firstinspires.ftc.teamcode.RobotControl.ParallelComboTask;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotSleep;
//import org.firstinspires.ftc.teamcode.RobotControl.SequentialComboTask;
//import org.firstinspires.ftc.teamcode.RobotControl.Spindexer.SpindexerFlapTask;
//import org.firstinspires.ftc.teamcode.RobotControl.Spindexer.SpindexerRotationTask;
//import org.firstinspires.ftc.teamcode.Robot.RobotFactory;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//import org.firstinspires.ftc.teamcode.RobotControl.Spindexer.SpindexerRotationTaskNew;
//
//import java.io.File;
//import java.util.ArrayList;
//
//@TeleOp(name="Hardware Test", group="Test")
////@Disabled
//public class HardwareOpModeTest extends OpMode {
//    RobotHardware robotHardware;
//    RobotProfile robotProfile;
//
//    Pose currPose;
//    double servoPos = 0.5;
//
//    boolean servoChange =  false;
//    boolean bucketChanged = false;
//    Servo servo;
//    RobotControl currentTask = null;
//    boolean isBumper, isTrigger;
//    int intakePos = 0, targetPos = 0;
//    boolean isBrushIntakeOn = false, isBrushReverseOn = false, isAPressed = false, isBPressed = false;
//    long bStarted = -1;
//    long xStarted = -1;
//    SequentialComboTask shootFromS1, shootFromS2, shootFromS3, seqIntake1,seqIntake2,seqIntake3;
//    ParallelComboTask intakeIntoS1, intakeIntoS2, intakeIntoS3;
//    SpindexerRotationTask spindexerRotationTask1, getSpindexerRotationTask2,getSpindexerRotationTask3;
//    SpindexerRotationTask spindexerRotationTask;
//    ArrayList<RobotControl> taskList = new ArrayList<>();
//    int countTasks = 0;
//    boolean doLeft, doRight;
//    long loopCount = 0;
//    double aveCacheTime, maxCacheTime;
//
//    @Override
//    public void init() {
//        try{
//            robotProfile = RobotProfile.loadFromFile(new File("/sdcard/FIRST/profileA.json"));
//        } catch (Exception e) {
//            Logger.logFile("Exception " + e);
//            e.printStackTrace();
//        }
//        SharedPreferences prefs = AutonomousOptions.getSharedPrefs(hardwareMap);
//        String startPosStr = prefs.getString("starting position", "none");
//        Logger.init();
////        org.firstinspires.ftc.teamcode.Logger.logFile("---- Profile ----\n" + robotProfile + "--------\n");
//        Logger.logFile("StartPos:" + startPosStr);
//
//        robotHardware = RobotFactory.getRobotHardware(hardwareMap, robotProfile);
//        robotHardware.init(hardwareMap, robotProfile);
//        robotHardware.resetImu();
//        robotHardware.enableManualCaching(true);
//        robotHardware.resetDriveAndEncoders();
////        robotHardware.initAutoRotateOrder(RobotHardware.Pattern.GPP);
//
//        //robotHardware.retractAndResetLiftPos(true);
//        //robotHardware.retractAndResetArmPos(true);
//
//
//        robotHardware.clearBulkCache();
//
//        servoPos = 0.5;
//        setupCombos();
//    }
//
//    @SuppressLint("DefaultLocale")
//    @Override
//    public void loop() {
//        loopCount++;
//        long cacheTime = System.currentTimeMillis();
//        robotHardware.clearBulkCache();
//        cacheTime = System.currentTimeMillis() - cacheTime;
//        aveCacheTime = (double)(loopCount - 1) / loopCount * aveCacheTime + (double)cacheTime / loopCount;
//        if (cacheTime > maxCacheTime)
//            maxCacheTime = cacheTime;
//
//        //robotHardware.getMecanumDrive().updatePoseEstimate();
//        currPose = robotHardware.getMecanumDrive().getPose();
//        testHardware();
//
//        boolean outputGyroTelemetry = false;
//        boolean outputMotorTelemetry = false;
//        boolean outputColorTelemetry = true;
//        boolean outputSpindexerTelemetry = true;
//
//        telemetry.addData("Loop Count: ", loopCount);
//        telemetry.addData("Cache time Cur / Ave / Max : ", cacheTime + " / " + format("%.2f", aveCacheTime) + " / " + maxCacheTime);
//
//        if (outputGyroTelemetry) {
//            telemetry.addData("Heading", Math.toDegrees(robotHardware.getGyroHeading()));
//        }
////        if (outputMotorTelemetry) {
////            telemetry.addLine().addData("FL", robotHardware.flMotor.getCurrentPosition())
////                    .addData("RL - right :", robotHardware.rlMotor.getCurrentPosition())
////                    .addData("RR -  left :", robotHardware.rrMotor.getCurrentPosition())
////                    .addData("FR - center :", robotHardware.frMotor.getCurrentPosition());
////        }
//
//        telemetry.update();
//
//
//        ///////////////////////////////////////
//        // intake brush control (a, b)
//        //////////////////////////////////////
////        if (gamepad1.a) {
////            if (!isAPressed) {
////                if (!isBrushIntakeOn || isBrushReverseOn) {
////                    //robotHardware.startIntakeBrushServo();
////                    isBrushIntakeOn = true;
////                    isBrushReverseOn = false;
////                } else if (isBrushIntakeOn || !isBrushReverseOn) {
////                    //robotHardware.startReverseBrushServo();
////                    isBrushIntakeOn = false;
////                    isBrushReverseOn = true;
////                }
////                isAPressed = true;
////            }
////        } else {
////            isAPressed = false;
////        }
//
//        if(!isAPressed &&  gamepad1.a){
//            double currRot = robotHardware.spindexerRotCtl.getRotationDegree();
//            Logger.logFile("currRot: "+ currRot);
////            currentTask = new SpindexerRotationTaskNew(robotHardware, 60,robotProfile);
////            currentTask.prepare();
//            robotHardware.setSpindexerTargetAngleDegree(robotProfile.autonParam.INTAKE_FIRST_FINAL_ROTATION);
////            robotHardware.setSpindexerTargetAngleDegree(robotProfile.autonParam.SHOOT_FIRST_OR_FINAL_ROTATE);
//            robotHardware.spindexerRotCtl.engage();
//            isAPressed = true;
//        }else{
//            isAPressed = false;
//        }
////        isAPressed = gamepad1.a;
//
//        if(!isBPressed && gamepad1.b){
//            double currRot = robotHardware.spindexerRotCtl.getRotationDegree();
//            Logger.logFile("currRot: "+ currRot);
////            currentTask = new SpindexerRotationTaskNew(robotHardware, 60,robotProfile);
////            currentTask.prepare();
////            robotHardware.setSpindexerTargetAngleDegree(robotProfile.autonParam.INTAKE_FIRST_FINAL_ROTATION);
//            robotHardware.setSpindexerTargetAngleDegree(robotProfile.autonParam.SHOOT_FIRST_OR_FINAL_ROTATE);
//            robotHardware.spindexerRotCtl.engage();
//            isBPressed = true;
//        }else{
//            isBPressed = false;
//        }
//
//
//        // Testing motor power
////        if(gamepad1.b ){
////            if (bStarted==-1) {
////                bStarted = System.currentTimeMillis();
////                Logger.logFile("Ramping Up Power");
////            }
////            else {
////                long deltaTime = System.currentTimeMillis()-bStarted;
////                double power = Math.min(Math.round(deltaTime/2000)/10.0, 1.0);
////                robotHardware.flywheel.setPower(power);
////                Logger.logFile("" + deltaTime +"," + power + "," + robotHardware.flywheel.getMotorVelocity());
////            }
////        }
////        if (!gamepad1.b) {
////            bStarted = -1;
////            robotHardware.flywheel.setPower(0);
////        }
//
//        // Testing motor velocity
//        boolean stopFlywheel = gamepad1.touchpad;
//        if (stopFlywheel)
//        {
//            doLeft = doRight = false;
//        } else {
//            doRight = doRight || gamepad1.right_trigger > 0.2;
//            doLeft = doLeft || gamepad1.left_trigger > 0.2;
//        }
//        if(doRight || doLeft){
//            int targetV = 1600;
//            if (doRight && doLeft) {
//                robotHardware.flywheel.setTargetVelocity(targetV);
//            }
//            else {
//                if (doRight)
//                    robotHardware.flywheel.flywheelMotor_R.setVelocity(targetV);
//                if (doLeft)
//                    robotHardware.flywheel.flywheelMotor_L.setVelocity(targetV);
//            }
//                //Logger.logFile("" + deltaTime +"," + targetV + "," + robotHardware.flywheel.getVelocity() + "," + robotHardware.flywheel.getPower());
//        } else
//            robotHardware.flywheel.setTargetVelocity(0);
////        if(gamepad1.x ){
////            if (xStarted==-1) {
////                xStarted = System.currentTimeMillis();
////                Logger.logFile("Ramping Up Velocity");
////            }
////            else {
////                long deltaTime = System.currentTimeMillis()-xStarted;
////                int targetV = Math.round(deltaTime/2000) * 200;
////                robotHardware.flywheel.setTargetVelocity(targetV);
////                robotHardware.flywheel.spinUp();
////                Logger.logFile("" + deltaTime +"," + targetV + "," + robotHardware.flywheel.getVelocity() + "," + robotHardware.flywheel.getPower());
////            }
////        }
////        if (!(gamepad1.right_trigger > 0.2) && !gamepad1.x) {
////            xStarted = -1;
////            robotHardware.flywheel.setPower(0);
////        }
//
//
////        if (!servoChange) {
////            if (gamepad1.left_bumper) {
////                servoPos += 0.002;
////                servo.setPosition(servoPos);
////            }
////            if (gamepad1.right_bumper) {
////                servoPos -= 0.002;
////                servo.setPosition(servoPos);
////            }
////        }
//
//        //////////////////////////////
//        // intake box control (LB, RB)
//        //////////////////////////////
//        if (!servoChange && gamepad1.left_bumper) {
//            servoPos -= servoPos - 0.05;
//            Logger.logFile("1.. servoPos :"+servoPos);
//            servo.setPosition(servoPos);
//        }
//        if (!servoChange && gamepad1.right_bumper) {
//            servoPos += servoPos + 0.05;
//            Logger.logFile("2.. servoPos: "+ servoPos);
//            servo.setPosition(servoPos);
//        }
////        if (gamepad1.left_bumper) {
////            robotHardware.intakePosServo.setPosition((robotProfile.hardwareSpec.intakePosDown-500.0)/2000.0);
////        }
////        if (gamepad1.right_bumper) {
////            robotHardware.intakePosServo.setPosition((robotProfile.hardwareSpec.intakePosUp-500.0)/2000.0);
////        }
//        servoChange = (gamepad1.left_bumper || gamepad1.right_bumper);
//
//        if (gamepad1.dpad_right) {
//            double power = robotHardware.intakeMotor.getPower();
//            robotHardware.intakeMotor.setPower(power + 0.01);
//            robotHardware.intakeMotor2.setPower(power + 0.01);
////            double pos1 = (robotProfile.hardwareSpec.bucketServoUp - 500.0)/2000.0;
//            //bucketPos += 50.0/2000;
//            //bucketPos = Math.min(1.0, Math.max(0, bucketPos));
//            //robotHardware.bucketPosServo.setPosition(pos1);
//        }
//        if (gamepad1.dpad_left) {
//            double power = robotHardware.intakeMotor.getPower();
//            robotHardware.intakeMotor.setPower(power - 0.01);
//            robotHardware.intakeMotor2.setPower(power - 0.01);
//
//            //double pos2 = (robotProfile.hardwareSpec.bucketServoDown - 500.0)/2000.0;
//            //bucketPos -= 50.0/2000;
//            //bucketPos = Math.min(1.0, Math.max(0, bucketPos));
//            //robotHardware.bucketPosServo.setPosition(pos2);
//        }
//        //bucketChanged = gamepad2.dpad_left || gamepad2.dpad_right;
//
//        //spindexer:
//        if (currentTask != null || taskList.size()>0) {
//            if (gamepad1.left_bumper && gamepad1.right_bumper) {
//                currentTask.cleanUp();
//                currentTask = null;
//            }
//            else {
//                if(currentTask!=null) {
//                    currentTask.execute();
//                    if (currentTask.isDone()) {
//                        currentTask.cleanUp();
//                        Logger.logFile("TaskComplete: " + currentTask);
//                        currentTask = null;
//                    }
//                }else if(taskList.size()>0){
//                    Logger.logFile("taskList size:"+taskList.size());
////                    currentTask = taskList.get(0);
////                    currentTask.execute();
////                    if (currentTask.isDone()) {
////                        currentTask.cleanUp();
////                        Logger.logFile("TaskComplete: " + currentTask);
////                        currentTask = null;
////                        taskList.remove(0);
////                    }
//                    if (taskList.size() > 0) {
//                        taskList.get(0).execute();
//                        if (taskList.get(0).isDone()) {
//                            taskList.get(0).cleanUp();
//                            taskList.remove(0);
//                            countTasks++;
//                            telemetry.update();
//                            if (taskList.size() > 0) {
//                                taskList.get(0).prepare();
//                            }
//                        }
//                    }
//                }
//            }
//        }
//        if (currentTask == null)
//        {
//            if (gamepad2.dpad_up) {
//                currentTask = intakeIntoS2;
//                currentTask.prepare();
//                Logger.logFile("Task: " + currentTask.toString());
//            }
//            else if (gamepad2.dpad_right) {
//                currentTask = intakeIntoS3;
//                currentTask.prepare();
//                Logger.logFile("Task: " + currentTask.toString());
//            }
//            else if (gamepad2.dpad_left) {
//                currentTask = intakeIntoS1;
//                currentTask.prepare();
//                Logger.logFile("Task: " + currentTask.toString());
//            }
//            else if (gamepad2.dpad_down) {
//                spindexerRotationTask = new SpindexerRotationTask(robotHardware, robotProfile, SpindexerRotationTask.Mode.ROTATE_TO_ANGLE, 240);
//                currentTask = spindexerRotationTask;
//                currentTask.prepare();
//                Logger.logFile("Task: " + currentTask.toString());
//            }
//            if(gamepad2.x){//pattern shoot for any intake
////                SequentialComboTask seq = new SequentialComboTask();
//                RobotHardware.Pattern pattern = RobotHardware.Pattern.GPP;
//                currentTask = new IntakeShootPatternTask(robotHardware,robotProfile,pattern);
//                currentTask.prepare();
//            }
//            if(gamepad1.options && gamepad1.x){
//                robotHardware.hoodUp();
//            }
//            if(gamepad1.options && gamepad1.y){
//                robotHardware.hoodDown();
//            }
//
////            if(gamepad2.a){
////                currentTask= new ShootPatternTask(robotHardware, robotProfile, RobotHardware.Pattern.GPP);
////                currentTask.prepare();
////            }
////            if(gamepad2.b){ //arrge for shoot
//////                robotHardware.setRotateOrder(RobotHardware.Pattern.GPP);
////                SequentialComboTask seq = new SequentialComboTask();
//////                seq.add(new RobotSleep(3000));
////                seq.add(new SpindexerRotationTaskNew(robotHardware, robotProfile, 240));
//////                seq.add(new RobotSleep(1000));
////                seq.add(new FlywheelTask(robotHardware,robotProfile, 4000, false, false, 0));
//////                seq.add(new RobotSleep(1000));
////                seq.add(new PatternOrderArrangeTask(robotHardware,robotProfile, 1, RobotHardware.Pattern.GPP));
////                seq.add(new RobotSleep(500));
////                seq.add(new SpindexerFlapTask(robotHardware,robotProfile, SpindexerFlapTask.Mode.UP));
////                seq.add(new RobotSleep(200));
////                seq.add(new SpindexerFlapTask(robotHardware,robotProfile, SpindexerFlapTask.Mode.DOWN));
////                seq.add(new RobotSleep(200));
////                seq.add(new PatternOrderArrangeTask(robotHardware,robotProfile, 2, RobotHardware.Pattern.GPP));
////                seq.add(new RobotSleep(500));
////                seq.add(new SpindexerFlapTask(robotHardware,robotProfile, SpindexerFlapTask.Mode.UP));
////                seq.add(new RobotSleep(200));
////                seq.add(new SpindexerFlapTask(robotHardware,robotProfile, SpindexerFlapTask.Mode.DOWN));
////                seq.add(new RobotSleep(200));
////                seq.add(new PatternOrderArrangeTask(robotHardware,robotProfile, 3, RobotHardware.Pattern.GPP));
////                seq.add(new RobotSleep(500));
////                seq.add(new SpindexerFlapTask(robotHardware,robotProfile, SpindexerFlapTask.Mode.UP));
////                seq.add(new RobotSleep(200));
////                seq.add(new SpindexerFlapTask(robotHardware,robotProfile, SpindexerFlapTask.Mode.DOWN));
////                seq.add(new RobotSleep(200));
////////
//////                seq.add(new PatternIndexerRotateOrderTask(robotHardware, robotProfile, RobotHardware.Pattern.GPP, 2));
//////                seq.add(new RobotSleep(1000));
//////                seq.add(new SpindexerFlapTask(robotHardware,robotProfile, SpindexerFlapTask.Mode.UP));
//////                seq.add(new RobotSleep(500));
//////                seq.add(new PatternIndexerRotateOrderTask(robotHardware, robotProfile, RobotHardware.Pattern.GPP, 3));
//////                seq.add(new RobotSleep(1000));
//////                seq.add(new SpindexerFlapTask(robotHardware,robotProfile, SpindexerFlapTask.Mode.UP));
//////                seq.add(new RobotSleep(500));
////                taskList.add(seq);
////            }
////            if (gamepad2.a)
////            {
////                robotHardware.kickstandMoveUp();
////            } else if (gamepad2.b)
////            {
////                robotHardware.kickstandMoveDown();
////            }
//        }
//    }
//
//    @Override
//    public void stop() {
//        // open the clamp to relief the grabber servo
//        try {
//            //robotVision.stopWebcam("Webcam");
//            robotHardware.stopAll();
//            Logger.logFile("HardwareOpMode Test stop() called");
//            Logger.flushToFile();
//        } catch (Exception e) {
//            Log.e("HardwareOpMode", Log.getStackTraceString(e));
//        }
//    }
//
//    private void testHardware() {
//    }
//
//    void setupCombos() {
//        ComboFactory factory = new ComboFactory(robotHardware, robotProfile);
//        //ball turn right half spot
//        intakeIntoS1 = new ParallelComboTask();
//        //intakeIntoS1.add(new FlywheelTask(robotHardware, robotProfile, 0, false, false, false));
////        intakeIntoS1.add(new IntakeTask(robotHardware, robotProfile, IntakeTask.Mode.INTAKE, false));
//        intakeIntoS1.add(new SpindexerRotationTask(robotHardware, robotProfile, SpindexerRotationTask.Mode.ROTATE_TO_ANGLE, -60));
//        //intakeIntoS1.add(new RobotSleep(1000));
//        //intakeIntoS1.add(new SpindexerRotationTask(robotHardware, robotProfile, SpindexerRotationTask.Mode.ROTATE_TO_ANGLE, 180));
//
//        //back ball turn to shooting spot
//        intakeIntoS2 = new ParallelComboTask();
//        //intakeIntoS2.add(new FlywheelTask(robotHardware, robotProfile, 0, false, false, false));
////        intakeIntoS2.add(new IntakeTask(robotHardware, robotProfile, IntakeTask.Mode.INTAKE, false));
//        intakeIntoS2.add(new SpindexerRotationTask(robotHardware, robotProfile, SpindexerRotationTask.Mode.ROTATE_TO_ANGLE, 180));
//        //intakeIntoS2.add(new RobotSleep(1000));
//
//        //ball turn left half spot
//        intakeIntoS3 = new ParallelComboTask();
//        //intakeIntoS3.add(new FlywheelTask(robotHardware, robotProfile, 0, false, false, false));
////        intakeIntoS3.add(new IntakeTask(robotHardware, robotProfile, IntakeTask.Mode.INTAKE, false));
//        intakeIntoS3.add(new SpindexerRotationTask(robotHardware, robotProfile, SpindexerRotationTask.Mode.ROTATE_TO_ANGLE, 60));
//        //intakeIntoS3.add(new RobotSleep(1000));
//
//        shootFromS1 = new SequentialComboTask();
//        ParallelComboTask shootFromS1Par = new ParallelComboTask();
//        shootFromS1Par.add(new IntakeTask(robotHardware, robotProfile, IntakeTask.Mode.STOP, false));
//        shootFromS1Par.add(new SpindexerRotationTask(robotHardware, robotProfile, SpindexerRotationTask.Mode.ROTATE_TO_ANGLE, 240));
//        //shootFromS1Par.add(new FlywheelTask(robotHardware, robotProfile,3000, false, false, false));
//        shootFromS1.add(shootFromS1Par);
//        shootFromS1.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.UP));
//        shootFromS1.add(new RobotSleep(500));
//        shootFromS1.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.DOWN));
//        shootFromS1.add(new RobotSleep(500));
//        //shootFromS1.add(new FlywheelTask(robotHardware, robotProfile, 0, false, false,false));
//        // CHANGE ANGLE
//        shootFromS2 = new SequentialComboTask();
//        ParallelComboTask shootFromS2Par = new ParallelComboTask();
//        shootFromS2Par.add(new IntakeTask(robotHardware, robotProfile, IntakeTask.Mode.STOP, false));
//        shootFromS2Par.add(new SpindexerRotationTask(robotHardware, robotProfile, SpindexerRotationTask.Mode.ROTATE_TO_ANGLE, 0));
//        //shootFromS2Par.add(new FlywheelTask(robotHardware, robotProfile,4000, false, false, false));
//        shootFromS2.add(shootFromS2Par);
//        shootFromS2.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.UP));
//        shootFromS2.add(new RobotSleep(500));
//        shootFromS2.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.DOWN));
//        shootFromS2.add(new RobotSleep(500));
//        //shootFromS2.add(new FlywheelTask(robotHardware, robotProfile, 0, false, false, false));
//        //CHANGE ANGLE
//        shootFromS3 = new SequentialComboTask();
//        ParallelComboTask shootFromS3Par = new ParallelComboTask();
//        shootFromS3Par.add(new IntakeTask(robotHardware, robotProfile, IntakeTask.Mode.STOP, false));
//        shootFromS3Par.add(new SpindexerRotationTask(robotHardware, robotProfile, SpindexerRotationTask.Mode.ROTATE_TO_ANGLE, 120));
//        //shootFromS3Par.add(new FlywheelTask(robotHardware, robotProfile,3000, false, false, false));
//        shootFromS3.add(shootFromS3Par);
//        shootFromS3.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.UP));
//        shootFromS3.add(new RobotSleep(500));
//        shootFromS3.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.DOWN));
//        shootFromS3.add(new RobotSleep(500));
//    }
//}