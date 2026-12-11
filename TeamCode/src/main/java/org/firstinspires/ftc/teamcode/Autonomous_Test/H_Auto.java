//package org.firstinspires.ftc.teamcode.Autonomous;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import com.bylazar.configurables.annotations.Configurable;
//import com.bylazar.telemetry.TelemetryManager;
//import com.bylazar.telemetry.PanelsTelemetry;
//import org.firstinspires.ftc.teamcode.PedroPathing.Constants;
//import org.firstinspires.ftc.teamcode.Robot.RobotFactory;
//import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//
//import com.pedropathing.geometry.BezierCurve;
//import com.pedropathing.geometry.BezierLine;
//import com.pedropathing.follower.Follower;
//import com.pedropathing.paths.PathChain;
//import com.pedropathing.geometry.Pose;
//import com.qualcomm.robotcore.util.RobotLog;
//
//@Autonomous(name = "NEW Pedro Pathing Autonomous", group = "Autonomous")
//@Configurable // Panels
//public class H_Auto extends OpMode {
//    private TelemetryManager panelsTelemetry; // Panels Telemetry instance
//    public Follower follower; // Pedro Pathing follower instance
//    private int pathState; // Current autonomous path state (state machine)
//    private Paths paths; // Paths defined in the Paths class
//    RobotHardware robotHardware;
//    RobotProfile robotProfile;
//    static Pose startingPose;
//    boolean pathStart = false;
//
//    @Override
//    public void init() {
//        try {
//            robotProfile = RobotProfile.loadFromFile();
//        }
//        catch (Exception e) {
//            RobotLog.e("RobotProfile reading exception" + e);
//        }
//        RobotFactory.reset();
//        robotHardware = RobotFactory.getRobotHardware(hardwareMap, robotProfile);
//        robotHardware.initRobotHardware(true);
//        robotHardware.initMecanumDrive();
//        panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();
//
//        follower = robotHardware.getMecanumDrive();
//        startingPose = new Pose(110.62068965517241, 134.46734943155124, Math.toRadians(-90));
//        follower.setStartingPose(startingPose);
//
//        paths = new Paths(follower); // Build paths
//
//        panelsTelemetry.debug("Status", "Initialized");
//        panelsTelemetry.update(telemetry);
//        robotHardware.setMotorStopBrake(false); // so we can adjust the robot
//        robotHardware.enableManualCaching(false);
//        robotHardware.clearBulkCache();
//        robotHardware.resetDriveAndEncoders();
//        robotHardware.setPwmRangeForServos();
//    }
//
//    public static class Paths {
//        public PathChain SHOOTPOS;
//        public PathChain Path2;
//        public PathChain Path3;
//        public PathChain Path4;
//        public PathChain Path5;
//        public PathChain Path6;
//        public PathChain Path7;
//        public PathChain SHOOT;
//
//        public Paths(Follower follower) {
//            SHOOTPOS = follower.pathBuilder()
//                    .addPath(
//                            new BezierLine(
//                                    startingPose,
//                                    new Pose(86.739, 85.892)
//                            )
//                    )
//                    .setLinearHeadingInterpolation(Math.toRadians(-90), Math.toRadians(-128))
//                    .build();
//        }
//    }
//    @Override
//    public void loop() {
//        startingPose = new Pose(110.62068965517241, 134.46734943155124, Math.toRadians(-90));
//        follower.update(); // Update Pedro Pathing
//        pathState = autonomousPathUpdate(); // Update autonomous state machine
//
//        // Log values to Panels and Driver Station
//        panelsTelemetry.debug("Path State", pathState);
//        panelsTelemetry.debug("X", follower.getPose().getX());
//        panelsTelemetry.debug("Y", follower.getPose().getY());
//        panelsTelemetry.debug("Heading", follower.getPose().getHeading());
//        panelsTelemetry.update(telemetry);
//        robotHardware.getMecanumDrive().update();
//        if(!pathStart){
//            follower.followPath(paths.SHOOTPOS);
//            pathStart = true;
//        }
//        robotHardware.getMecanumDrive().update();
//        telemetry.update();
//    }
//
//
//
//    public int autonomousPathUpdate() {
//        // Add your state machine Here
//        // Access paths with paths.pathName
//        // Refer to the Pedro Pathing Docs (Auto Example) for an example state machine
//        return 0;
//    }
//}