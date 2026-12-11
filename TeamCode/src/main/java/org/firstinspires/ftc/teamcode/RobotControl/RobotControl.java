package org.firstinspires.ftc.teamcode.RobotControl;

public interface RobotControl {
    void prepare();
    void execute();
    void cleanUp();

    boolean isDone();
}
