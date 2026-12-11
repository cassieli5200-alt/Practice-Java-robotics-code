package org.firstinspires.ftc.teamcode.Autonomous;

import com.pedropathing.geometry.Pose;

/** Use for splinkMoveTask, so another task can update the target pose */
public class PoseRef {
    Pose pose;

    public PoseRef(Pose pose) {
        this.pose = pose;
    }

    public Pose getPose() {
        return pose;
    }

    public void setPose(Pose pose) {
        this.pose = pose;
    }

}
