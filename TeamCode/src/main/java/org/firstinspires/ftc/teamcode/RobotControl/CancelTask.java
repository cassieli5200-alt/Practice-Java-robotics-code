package org.firstinspires.ftc.teamcode.RobotControl;

import org.firstinspires.ftc.teamcode.Robot.RobotHardware;

public class CancelTask implements RobotControl {

    RobotHardware robotHardware;
    boolean isDone;
    public CancelTask(RobotHardware robotHardware){
        this.robotHardware = robotHardware;
    }
    @Override
    public void prepare() {
        robotHardware.getMecanumDrive().startTeleopDrive();
        isDone=true;
    }

    @Override
    public void execute() {

    }

    @Override
    public void cleanUp() {

    }

    @Override
    public boolean isDone() {
        return isDone;
    }
}
