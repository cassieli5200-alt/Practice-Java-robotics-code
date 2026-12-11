//package org.firstinspires.ftc.teamcode.OpModes;
//
//import static org.firstinspires.ftc.teamcode.PedroPathing.Tuning.follower;
//
//import com.pedropathing.geometry.Pose;
//import com.pedropathing.paths.Path;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//
//import org.firstinspires.ftc.teamcode.RobotControl.HoldRobotTask;
//import org.firstinspires.ftc.teamcode.RobotControl.Shooting.AimOnlyTask;
//import org.firstinspires.ftc.teamcode.RobotControl.Shooting.AllPatternShootTask;
//import org.firstinspires.ftc.teamcode.RobotControl.Shooting.AllPatternShootTask_NO_AIM;
//import org.firstinspires.ftc.teamcode.RobotControl.Shooting.AllPatternShootTask_new;
//import org.firstinspires.ftc.teamcode.RobotControl.Shooting.AllPatternShoot_Driver_Task;
//import org.firstinspires.ftc.teamcode.Robot.Logger;
//import org.firstinspires.ftc.teamcode.RobotControl.Shooting.AimShootSpinTask;
//import org.firstinspires.ftc.teamcode.RobotControl.Shooting.ContinuousSpindexerShootTask;
//import org.firstinspires.ftc.teamcode.RobotControl.Shooting.FlywheelTask;
//import org.firstinspires.ftc.teamcode.RobotControl.Intake.IntakeTask;
//import org.firstinspires.ftc.teamcode.RobotControl.KickstandUpDownTask;
//import org.firstinspires.ftc.teamcode.RobotControl.ParallelComboTask;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
//import org.firstinspires.ftc.teamcode.RobotControl.RobotSleep;
//import org.firstinspires.ftc.teamcode.RobotControl.SequentialComboTask;
//import org.firstinspires.ftc.teamcode.RobotControl.Intake.SimpleIntakeTask;
//import org.firstinspires.ftc.teamcode.RobotControl.Spindexer.SpindexerFlapTask;
//import org.firstinspires.ftc.teamcode.RobotControl.Spindexer.SpindexerRotationTaskNew;
//import org.firstinspires.ftc.teamcode.Robot.RobotFactory;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//import org.firstinspires.ftc.teamcode.RobotControl.Shooting.RotationBeforeShootTask;
//
//import java.io.File;
//import java.util.Arrays;
//
///* The goal of this op-mode is to demonstrate Task usage in DriverOpMode to reduce the complexity
//and state management in the OpMode and let the Task state manages that, and more importantly, make
//the driver life easier with less gamepad button clicks
// */
//@TeleOp(name="ZoLoDriverOpMode", group="Main")
////@Disabled
//public class ZoloDriverOpMode extends OpMode {
//    RobotHardware robotHardware;
//    RobotProfile robotProfile;
//    RobotControl currentTask = null, newTask = null;
//    long loopCnt, firstLoopTime, maxLoopTimeMsec, prevLoopTime;
//    double headingCorrection = 0, turnPower;
//
//    long lastPosUpdateTime = 0;
//    double lastPosUpdateVelocity = 100;
//
//    SequentialComboTask powerDown, flapUpDown, shoot3ManCont, shoot3Man,
//            shortDistanceNoPatternShootCombo,longDistancePatternShootCombo,shootTest_1,shootTest_2;
//    ParallelComboTask shortDistancePatternShootCombo,longDistanceNoPatternShootCombo,
//            shortDistanceManual_GPP_PatternShootCombo,shortDistanceManual_PGP_PatternShootCombo,
//            shortDistanceManual_PPG_PatternShootCombo;
//    AimShootSpinTask assTask;
//    AllPatternShoot_Driver_Task shortAutoShootDriverTask;
//    boolean a_1_Pressed, b_1_Pressed, isIntakeChanged, isIntakeReverse,isIntakeStopped,
//            dLeft_1_Pressed, dDownPressed, dUp_1_Pressed,dUp_2_Pressed, dDown_2_Pressed,
//             rBumperPressed,x_2_Pressed, a_2_Pressed, b_2_Pressed, brakePressed;
//    boolean dtStopValue = false;
//    boolean isHold;
//    Pose startingPos;
//    Path forwards, backwards;
//
//
//    @Override
//    public void init() {
//        try {
//            robotProfile = RobotProfile.loadFromFile(new File("/sdcard/FIRST/profileA.json"));
//            robotHardware = RobotFactory.getRobotHardware(hardwareMap, robotProfile);
//            robotHardware.initRobotHardware(false);
//            loopCnt = 0;
//            robotHardware.resetDriveAndEncoders();
//            robotHardware.setDrivetrainBrake(true);
//            headingCorrection = 0;
//            setupCombos();
//            robotHardware.setPwmRangeForServos();
//            assTask = new AimShootSpinTask(robotHardware, robotProfile, this);
//            shortAutoShootDriverTask = new AllPatternShoot_Driver_Task(robotHardware, robotProfile, this);
//            robotHardware.isAuto = true;
//            follower = robotHardware.getMecanumDrive();
//            Logger.logFile("imu in Zolo:"+robotHardware.imu.getRobotYawPitchRollAngles().getYaw());
//        }
//        catch (Exception e) {
//            String stackTrace = Arrays.toString(e.getStackTrace());
//            Logger.logFile("Zolo init exception - " + stackTrace);
//            System.out.println(stackTrace);
//        }
//
//        Logger.logFile("Zolo init sequence end");
//    }
//    public void start(){
//        Logger.logFile("---start teleop drive - " + (robotHardware.isRedTeam?"RED":"BLUE"));
//        follower = robotHardware.getMecanumDrive();
//        if (robotHardware.getEndAutoPos()!=null){
//            startingPos = robotHardware.getEndAutoPos();
//            Logger.logFile("Auto end heading:" + Math.toDegrees(startingPos.getHeading()));
//        }
//        else{
//            startingPos = new Pose(0,0, robotHardware.isRedTeam?Math.PI/2:-Math.PI/2);
//            Logger.logFile("AUTO END POS NULL, New start heading: " + Math.toDegrees(startingPos.getHeading()));
//        }
//        follower.setPose(startingPos);
//        follower.setMaxPower(robotProfile.pedroParam.maxPower);
//        robotHardware.mecanumDrive.startTeleopDrive(true);
//        robotHardware.setDrivetrainBrake(true);
//        firstLoopTime = System.currentTimeMillis();
//        maxLoopTimeMsec = 0;
//        prevLoopTime = 0;
//    }
//
//
//    /**
//     * Main loop for the code
//     */
//    @Override
//    public void loop() {
//        loopCnt++;
//        long currentLoopTime = System.currentTimeMillis();
//        if (loopCnt > 5) {
//            long loopTime = currentLoopTime - prevLoopTime;
//            if (loopTime > maxLoopTimeMsec) {
//                maxLoopTimeMsec = loopTime;
//            }
//        }
//        prevLoopTime = currentLoopTime;
//        robotHardware.clearBulkCache();
//
//        if (currentTask != null) {
//            if (gamepad1.options && gamepad1.dpad_up) {
//                currentTask.cleanUp();
//                currentTask = null;
//            }
//            else {
//                currentTask.execute();
//                if (currentTask.isDone()) {
//                    currentTask.cleanUp();
//                    Logger.logFile("TaskComplete: " + currentTask);
//                    currentTask = null;
////                    robotHardware.spindexerFlapServo.setPosition(robotHardware.convertToDecimalPosition(robotProfile.hardwareSpec.spindexerFlapDownPos));
//                }
//            }
//        }
//
//
//        if (currentTask!=assTask && currentTask != shortAutoShootDriverTask
//                                 && currentTask != longDistancePatternShootCombo
//                                && currentTask != longDistanceNoPatternShootCombo
//                                && currentTask != shortDistancePatternShootCombo) {
//            handleMovement();
//            handleIntake();
//            handleFlywheel();
//            handleSpindexer();
//        }
//
//        telemetry.addData("Current Task ", currentTask);
//        telemetry.addLine();
//        telemetry.addData("Time Per Loop (ms) ",  (currentLoopTime - firstLoopTime) / loopCnt);
//        telemetry.addData("loops per second ",  (double) loopCnt / (currentLoopTime - firstLoopTime) * 1000);
//        telemetry.addData(" MAX Loop Time (ms) ", maxLoopTimeMsec);
//        ///  comment it out for faster cycle times !!!!!!!!!!!!
////        float[] hsv = robotHardware.getColorSensorHSVValue();
////        telemetry.addData("HSV ", hsv[0] + " - " + hsv[1] + " - " + hsv[2] );
////        double[] rgba = robotHardware.getBallColorRgboNorm();
////        telemetry.addData("RGBO ", rgba[0] + " - " + rgba[1] + " - " + rgba[2] );
////        telemetry.addData("Proximity value (IR light detected) [0, 1]: ", robotHardware.getColorSensorProximityValue());
////        telemetry.addData("Ball color (Barbara's): ", robotHardware.getBallColor());
////        telemetry.addData("Ball color (Proximity + Hue): ", robotHardware.getBallColorByProximityAndHsv());
////         ////////////////////////////////////////
////        telemetry.addData("position", follower.getPose());
////        telemetry.addData("x:", follower.getPose().getX());
////        telemetry.addData("y:", follower.getPose().getY());
////        telemetry.addData("heading", follower.getPose().getHeading());
//
////        telemetry.addData("Follower start pos", startingPos.toString());
////        telemetry.addData("Follower start heading", startingPos.getHeading());
////        telemetry.addData("Follower current pos", follower.getPose().toString());
////        telemetry.addData("Follower current heading", follower.getPose().getHeading());
////        telemetry.addData("spindexer volt ", robotHardware.getSpindexerRotVolt());
////        telemetry.addData("spindexer deg ", robotHardware.getSpindexerRotDeg());
////        telemetry.addData("initial pos ", robotHardware.initialSpindexerRotPosVolts);
////        telemetry.addLine();
////        telemetry.addData("Flywheel target ", robotHardware.getFlywheelTargetRPM());
////        telemetry.addData("flywheel rpm ", robotHardware.getFlywheelRPM());
////        telemetry.addData("Shooting Distance", robotHardware.getShootDistance());
//
////        telemetry.addLine().addData("Ball intake is detected:", robotHardware.spindexer.isBallIntakeDetected());
////        telemetry.addLine().addData("Closest intake slot: ", robotHardware.spindexer.spindexerInfo.getClosestIntakeSlotInfo());
////        telemetry.addData("Slot1 Color", robotHardware.getBallColorByProximityAndHsv(0));
//        telemetry.update();
//    }
//
//    private void handleFlywheel(){
//        if ( !dUp_1_Pressed && !gamepad1.options && gamepad1.dpad_up) {
//            if (currentTask!=null) {
//                currentTask.cleanUp();
//            }
//            currentTask = shortDistancePatternShootCombo;
//            currentTask.prepare();
//            dUp_1_Pressed = true;
//            return;
//        }
//        dUp_1_Pressed = gamepad1.dpad_up;
//
//        //dpad_left: shoot 3 balls long distance - no pattern => top position
//        if (!dLeft_1_Pressed && gamepad1.dpad_left) {
//            if (currentTask!=null) {
//                currentTask.cleanUp();
//            }
//            currentTask = longDistanceNoPatternShootCombo;
//            currentTask.prepare();
//            dLeft_1_Pressed = true;
//            return;
//        }
//        dLeft_1_Pressed = gamepad1.dpad_left;
//
//        //button "dpad_down": shoot 3 balls long distance - with pattern
//        if (!dDownPressed && gamepad1.dpad_down) {
//            if (currentTask!=null) {
//                currentTask.cleanUp();
//            }
//            currentTask = longDistancePatternShootCombo;
//            currentTask.prepare();
//            dDownPressed = true;
//            return;
//        }
//        dDownPressed = gamepad1.dpad_down;
//
//        //button "x": stop flywheel
//        if (gamepad1.x) {
//            Logger.logFile("1X - Stop Flywheel");
//            return;
//        }
//
//        //button "dpad_right": start flywheel
////        if (gamepad2.dpad_right) {
////            Logger.logFile("2-right - Start Flywheel");
////            robotHardware.flywheel.setTargetVelocity(flyWheelVelocity);
////            return;
////        }
//
/////  ALL PATTERN SHOOTS ARE UNTESTED
//        //gamepad2.x - manually shoot GPP pattern
//        if(!x_2_Pressed && gamepad2.x){
//            if(currentTask != null){
//                currentTask.cleanUp();
//            }
//            currentTask =  shortDistanceManual_GPP_PatternShootCombo;
//            currentTask.prepare();
//            Logger.logFile("2X - Manul GPP pattern shoot");
//            x_2_Pressed = true;
//            return;
//        }
//        x_2_Pressed = gamepad2.x;
//
//        //gamepad2.a - manually shoot PGP pattern
//        if(!a_2_Pressed && !gamepad2.options && gamepad2.a){
//            if(currentTask != null){
//                currentTask.cleanUp();
//            }
//            currentTask =  shortDistanceManual_PGP_PatternShootCombo;
////            currentTask =  shootTest_1;
//            currentTask.prepare();
//            Logger.logFile("2A - Manual PGP pattern shoot");
//            a_2_Pressed = true;
//            return;
//        }
//        a_2_Pressed = gamepad2.a;
//
//        //gamepad2.b - manually shoot PPG pattern
//        if(!b_2_Pressed && !gamepad2.options && gamepad2.b) {
//            if (currentTask != null) {
//                currentTask.cleanUp();
//            }
//            currentTask =  shortDistanceManual_PPG_PatternShootCombo;
////            currentTask = shootTest_2;
//            currentTask.prepare();
////            Logger.logFile("testing - AllPatternShootTask long shoot");
//            Logger.logFile("2B - Manual PPG pattern shoot");
//            b_2_Pressed = true;
//            return;
//        }
//        b_2_Pressed = gamepad2.b;
//        ///  Do we wanna switch to shoot3ManCont(I just added it so untested)??
//        if (gamepad2.right_trigger > 0.2){
//            if(currentTask != null){
//                currentTask.cleanUp();
//            }
//            currentTask = shoot3Man;
//            currentTask.prepare();
//        }
//
//        if (gamepad1.right_trigger > 0.2){
//            if(currentTask != null){
//                currentTask.cleanUp();
//            }
//            currentTask = new ContinuousSpindexerShootTask(robotHardware, robotProfile, false);
//            currentTask.prepare();
//        }
//        /// STILL TESTING
//        if (gamepad1.touchpad){
//            if(currentTask != null){
//                currentTask.cleanUp();
//            }
//            currentTask = new ContinuousSpindexerShootTask(robotHardware, robotProfile, true);
//            currentTask.prepare();
//        }
//
//    }
//    private void handleIntake()
//    {
//        //right_bumper: intake 3 ball
//        if (!rBumperPressed && gamepad1.right_bumper) {
//            if (currentTask!=null) {
//                currentTask.cleanUp();
//            }
//            currentTask = new SimpleIntakeTask(robotHardware, robotProfile, 3,10000); //todo, shorten the timeout
//            currentTask.prepare();
//            rBumperPressed = true;
//            return;
//        }
//        rBumperPressed = gamepad1.right_bumper;
//
//        //toggle left_bumper for OUTTAKE and STOP the intake motor
//        if((gamepad1.left_bumper || gamepad2.left_bumper )&& !isIntakeChanged) {
//            if (currentTask!=null) {
//                currentTask.cleanUp();
//            }
//            if(isIntakeStopped) {
//                currentTask = new IntakeTask(robotHardware, robotProfile, IntakeTask.Mode.OUTTAKE,false);
//                currentTask.prepare();
//                isIntakeStopped = false;
//                isIntakeReverse = true;
//            }else {
//                currentTask = new IntakeTask(robotHardware, robotProfile, IntakeTask.Mode.STOP,false);
//                currentTask.prepare();
//                isIntakeStopped = true;
//                isIntakeReverse = false;
//            }
//            isIntakeChanged = true;
//        }
//        isIntakeChanged = (gamepad1.left_bumper || gamepad2.left_bumper);
//    }
//
//
//    /**
//     * Joystick Driving Controls
//     * Left bumper for slow motion
//     * Left trigger to enable field mode, right trigger to enable robot-oriented mode
//     */
//    private void handleMovement() {
//        // Always use field-centric mode (false = field-centric in Pedro Pathing - parameter is "headingLock")
//        float leftStickY = gamepad1.left_stick_y;
//        float leftStickX = gamepad1.left_stick_x;
//        float rightStickX = gamepad1.right_stick_x;
//        if (gamepad1.left_trigger > 0.2) {
//            leftStickY *= 0.4;
//            leftStickX *= 0.4;
//            rightStickX *= 0.4;
//        }
//        if (gamepad1.y || currentTask instanceof ContinuousSpindexerShootTask) {
//            double angle = 0;
//        }
//        else if (Math.abs(leftStickX)<0.1 &&
//                Math.abs(leftStickY)<0.1 && Math.abs(rightStickX)<0.1) {
//            leftStickX = rightStickX = leftStickY = 0;
//        }
//
//        follower.setTeleOpDrive(
//                -leftStickY * (robotHardware.isRedTeam?1:-1),
//                -leftStickX* (robotHardware.isRedTeam?1:-1),
//                -rightStickX,
//                false // Field Centric (false means use heading from localizer)
//        );
//
//        follower.update();
//
//        if (gamepad1.options && gamepad1.dpad_right) {
//                //robotHardware.resetImu();
//                follower.setPose(new Pose(0,0,Math.PI/2));
//                headingCorrection = 0;
//                robotHardware.imuAngleOffset = -Math.PI / 2;
//                robotHardware.fieldMode = true;
//        }
//    }
//
//    void handleSpindexer(){
////        if (currentTask!=null) {  // it is either doing shooting or intake
////            return;
////        }
//        //button "b": rotate spindexer 1 slot - shoot position
//
//
//        //button "a": rotate spindexer 1/2 slot - intake position
//
//        if(gamepad2.touchpadWasPressed()){
//            if(currentTask != null){
//                currentTask.cleanUp();
//                currentTask = null;
//            }
//            currentTask = new KickstandUpDownTask(robotHardware, robotProfile, KickstandUpDownTask.Mode.DOWN);
//            currentTask.prepare();
//        }
//        if(gamepad2.psWasPressed()){
//            if(currentTask != null){
//                currentTask.cleanUp();
//                currentTask = null;
//            }
//            currentTask = new KickstandUpDownTask(robotHardware, robotProfile, KickstandUpDownTask.Mode.UP);
//            currentTask.prepare();
//        }
//        if(gamepad1.psWasPressed()){
//            if(currentTask != null){
//                currentTask.cleanUp();
//                currentTask = null;
//            }
//            if(isHold){
//                currentTask = new HoldRobotTask(robotHardware, robotProfile, HoldRobotTask.Mode.FREE);
//                follower.startTeleopDrive(true);
//                handleMovement();
//                isHold = false;
//            }else{
//                currentTask = new HoldRobotTask(robotHardware, robotProfile, HoldRobotTask.Mode.HOLD);
//                isHold = true;
//            }
//            currentTask.prepare();
//        }
//        if(gamepad2.options && gamepad2.dpad_down){
//            if(currentTask != null){
//                currentTask.cleanUp();
//                currentTask = null;
//            }
//            currentTask = powerDown;
//            currentTask.prepare();
//
//        }
//        if(gamepad2.dpad_right){
//            if(currentTask != null){
//                currentTask.cleanUp();
//                currentTask = null;
//            }
//            currentTask = flapUpDown;
//            currentTask.prepare();
//        }
//    }
//
//    @Override
//    public void stop() {
//        robotHardware.stopAll();
//        try {
//            Logger.logFile("DriverOpMode stop() called");
//            //robotVision.deactivateNavigationTarget();
//            Logger.flushToFile();
//        }
//        catch (Exception e) {
//            System.out.println(Arrays.toString(e.getStackTrace()));
//        }
//    }
//
//
//    /**
//     * Define combo task for driver op mode
//     */
//    void setupCombos() {
//        shortDistanceNoPatternShootCombo = new SequentialComboTask();
//        shortDistanceNoPatternShootCombo.add(new SpindexerRotationTaskNew(robotHardware, robotProfile, robotProfile.autonParam.SHOOT_FIRST_OR_FINAL_ROTATE));
//        shortDistanceNoPatternShootCombo.add(new AllPatternShoot_Driver_Task(robotHardware, robotProfile,this));
//        shortDistanceNoPatternShootCombo.setTaskName("shortDistanceNoPatternShootCombo");
//
//        shortDistancePatternShootCombo = new ParallelComboTask();
////        shortDistancePatternShootCombo.add(new FlywheelTask(robotHardware,robotProfile,3000, false, false,0, true));//3000-12.8V_goal, 3050-12.6V_goal
//        shortDistancePatternShootCombo.add(new RotationBeforeShootTask(robotHardware,  RotationBeforeShootTask.Mode.DRIVER_2P1G_SHOOT));
//        shortDistancePatternShootCombo.add(new AllPatternShootTask_new(robotHardware, robotProfile));
//        shortDistancePatternShootCombo.setTaskName("shortDistancePatternShootCombo");
//
//        longDistancePatternShootCombo = new SequentialComboTask();
//        ParallelComboTask p1 = new ParallelComboTask();
//        p1.add(new FlywheelTask(robotHardware,robotProfile,robotProfile.assParam.baseLongFlyVelocity));
//        p1.add(new RotationBeforeShootTask(robotHardware,  RotationBeforeShootTask.Mode.DRIVER_2P1G_SHOOT));
//        longDistancePatternShootCombo.add(p1);
//        longDistancePatternShootCombo.add(new AllPatternShootTask(robotHardware, robotProfile, true));
//        longDistancePatternShootCombo.setTaskName("longDistancePatternShootCombo");
//
//        longDistanceNoPatternShootCombo = new ParallelComboTask();
//        ParallelComboTask p2 = new ParallelComboTask();
//        ParallelComboTask p3 = new ParallelComboTask();
//        p2.add(new IntakeTask(robotHardware, robotProfile, IntakeTask.Mode.STOP, false));
//        p2.add(new FlywheelTask(robotHardware,robotProfile,robotProfile.assParam.baseLongFlyVelocity));
//        p2.add(new SpindexerRotationTaskNew(robotHardware, robotProfile, robotProfile.autonParam.SHOOT_FIRST_OR_FINAL_ROTATE));
//        longDistanceNoPatternShootCombo.add(p2);
//        p3.add(new AllPatternShootTask_NO_AIM(robotHardware, robotProfile, true));
//        p3.add(new AimOnlyTask(robotHardware, robotProfile, robotHardware.isRedTeam, 1));
//        //p3.add(new AllPatternShootTask(robotHardware, robotProfile, true));
//        longDistanceNoPatternShootCombo.add(p3);
//        longDistanceNoPatternShootCombo.setTaskName("longDistanceNoPatternShootCombo");
//
//        shortDistanceManual_PPG_PatternShootCombo = new ParallelComboTask();
//        SequentialComboTask s3 = new SequentialComboTask();
//        shortDistanceManual_PPG_PatternShootCombo.add(new FlywheelTask(robotHardware,robotProfile,robotProfile.assParam.baseFlyWVelocity));
//        s3.add(new RotationBeforeShootTask(robotHardware,  RotationBeforeShootTask.Mode.DRIVER_PPG_SHOOT));
//        s3.add(new AllPatternShootTask(robotHardware, robotProfile,false));
//        shortDistanceManual_PPG_PatternShootCombo.add(s3);
//        shortDistanceManual_PPG_PatternShootCombo.setTaskName("shortDistanceManual_PPG_PatternShootCombo");
//
//        shortDistanceManual_PGP_PatternShootCombo = new ParallelComboTask();
//        SequentialComboTask s4 = new SequentialComboTask();
//        shortDistanceManual_PGP_PatternShootCombo.add(new FlywheelTask(robotHardware,robotProfile,robotProfile.assParam.baseFlyWVelocity));
//        s4.add(new RotationBeforeShootTask(robotHardware,  RotationBeforeShootTask.Mode.DRIVER_PGP_SHOOT));
//        s4.add(new AllPatternShootTask(robotHardware, robotProfile,false));
//        shortDistanceManual_PGP_PatternShootCombo.add(s4);
//        shortDistanceManual_PGP_PatternShootCombo.setTaskName("shortDistanceManual_PGP_PatternShootCombo");
//
//        shortDistanceManual_GPP_PatternShootCombo = new ParallelComboTask();
//        SequentialComboTask s5 = new SequentialComboTask();
//        shortDistanceManual_GPP_PatternShootCombo.add(new FlywheelTask(robotHardware,robotProfile,robotProfile.assParam.baseFlyWVelocity));
//        s5.add(new RotationBeforeShootTask(robotHardware,  RotationBeforeShootTask.Mode.DRIVER_GPP_SHOOT));
//        s5.add(new AllPatternShootTask(robotHardware, robotProfile,false));
//        shortDistanceManual_GPP_PatternShootCombo.add(s5);
//        shortDistanceManual_GPP_PatternShootCombo.setTaskName("shortDistanceManual_GPP_PatternShootCombo");
//
//        flapUpDown = new SequentialComboTask();
//        flapUpDown.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.UP));
//        flapUpDown.add(new RobotSleep(50));
//        flapUpDown.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.DOWN));
//
//        powerDown = new SequentialComboTask();
//        powerDown.add(new IntakeTask(robotHardware, robotProfile, IntakeTask.Mode.STOP, false));
//        powerDown.add(new FlywheelTask(robotHardware,robotProfile, 0));
//
//        shoot3Man = new SequentialComboTask();
//        shoot3Man.add(new SpindexerRotationTaskNew(robotHardware, robotProfile, 240));
//        shoot3Man.add(new RobotSleep(300));
//        shoot3Man.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.UP));
//        shoot3Man.add(new RobotSleep(100));
//        shoot3Man.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.DOWN));
//        shoot3Man.add(new RobotSleep(100));
//        shoot3Man.add(new SpindexerRotationTaskNew(robotHardware, robotProfile, 0));
//        shoot3Man.add(new RobotSleep(300));
//        shoot3Man.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.UP));
//        shoot3Man.add(new RobotSleep(100));
//        shoot3Man.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.DOWN));
//        shoot3Man.add(new RobotSleep(100));
//        shoot3Man.add(new SpindexerRotationTaskNew(robotHardware, robotProfile, 120));
//        shoot3Man.add(new RobotSleep(300));
//        shoot3Man.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.UP));
//        shoot3Man.add(new RobotSleep(100));
//        shoot3Man.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.DOWN));
//
//        shoot3ManCont = new SequentialComboTask();
//        shoot3ManCont.add(new FlywheelTask(robotHardware, robotProfile, robotProfile.hardwareSpec.flywheelMediumVelocity));
//        shoot3ManCont.add(new RobotSleep(100));
//        shoot3ManCont.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.UP));
//        shoot3ManCont.add(new SpindexerRotationTaskNew(robotHardware, robotProfile, 240));
//        shoot3ManCont.add(new RobotSleep(300));
//        shoot3ManCont.add(new SpindexerRotationTaskNew(robotHardware, robotProfile, 0));
//        shoot3ManCont.add(new RobotSleep(300));
//        shoot3ManCont.add(new SpindexerRotationTaskNew(robotHardware, robotProfile, 120));
//        shoot3ManCont.add(new RobotSleep(100));
//        shoot3ManCont.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.DOWN));
//
////        spinIndexerRot = new SequentialComboTask();
////        spinIndexerRot.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.DOWN));
//        shootTest_1 = new SequentialComboTask();
//        shootTest_1.add(new FlywheelTask(robotHardware, robotProfile, 1870));
//        shootTest_1.add(new SpindexerRotationTaskNew(robotHardware, robotProfile, robotProfile.autonParam.SHOOT_FIRST_OR_FINAL_ROTATE));
//        shootTest_1.add(new RobotSleep(5000));
//        shootTest_1.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.UP));
//        shootTest_1.add(new RobotSleep(100));
//        shootTest_1.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.DOWN));
//        shootTest_1.add(new RobotSleep(50));
//        shootTest_1.add(new SpindexerRotationTaskNew(robotHardware, robotProfile,120));
////        shootTest_1.add(new RobotSleep(300));
//        shootTest_1.add(new RobotSleep(5000));
//        shootTest_1.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.UP));
//        shootTest_1.add(new RobotSleep(100));
//        shootTest_1.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.DOWN));
//        shootTest_1.add(new RobotSleep(50));
//        shootTest_1.add(new SpindexerRotationTaskNew(robotHardware, robotProfile,240));
////        shootTest_1.add(new RobotSleep(300));
//        shootTest_1.add(new RobotSleep(5000));
//        shootTest_1.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.UP));
//        shootTest_1.add(new RobotSleep(100));
//        shootTest_1.add(new SpindexerFlapTask(robotHardware, robotProfile, SpindexerFlapTask.Mode.DOWN));
//
//        shootTest_2 = new SequentialComboTask();
//        shootTest_2.add(new SpindexerFlapTask(robotHardware, robotProfile,SpindexerFlapTask.Mode.DOWN));
//        shootTest_2.add(new SpindexerRotationTaskNew(robotHardware, robotProfile, robotProfile.autonParam.SHOOT_FIRST_OR_FINAL_ROTATE));
//        shootTest_2.add(new RobotSleep(300));
//        shootTest_2.add(new RotationBeforeShootTask(robotHardware, RotationBeforeShootTask.Mode.AUTO_FIRST_SHOOT));
//        shootTest_2.add(new AllPatternShootTask(robotHardware, robotProfile, true));
//
//    }
//}
//
