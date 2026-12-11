package org.firstinspires.ftc.teamcode.RobotControl;

import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
import org.firstinspires.ftc.teamcode.Robot.RobotProfile;

/** Combos shared between DriverOp and Autonomous share the recipe here
 */
public class ComboFactory {
    RobotHardware robotHardware;
    RobotProfile robotProfile;
    public ComboFactory(RobotHardware robotHardware, RobotProfile robotProfile) {
        this.robotHardware = robotHardware;
        this.robotProfile = robotProfile;
    }

}