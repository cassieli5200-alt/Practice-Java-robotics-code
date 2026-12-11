package org.firstinspires.ftc.teamcode.PedroPathing;


import com.pedropathing.follower.Follower;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.PathChain;

import org.firstinspires.ftc.teamcode.Robot.Logger;
import org.firstinspires.ftc.teamcode.Robot.RobotHardware;
import org.firstinspires.ftc.teamcode.RobotControl.RobotControl;
import org.slf4j.LoggerFactory;

import java.util.function.Supplier;

public class PedroRunner implements RobotControl {
    private static final org.slf4j.Logger log = LoggerFactory.getLogger(PedroRunner.class);
    Follower follower;
    long startTime;
    String name;
    Path path = null;
    PathChain chain = null;
    Supplier<PathChain> pathChainSupplier;
    double maxPower=0.8;
    double turnDegree, timeout;
    boolean isHoldEnd,isDone;
    RobotHardware robotHardware;

    public PedroRunner(Follower follower, String name, Path path) {
        this.follower = follower;
        this.name = name;
        this.path = path;
    }
    public PedroRunner(Follower follower, String name, Path path, double maxPower) {
        this.follower = follower;
        this.name = name;
        this.path = path;
        this.maxPower = maxPower;
    }
    public PedroRunner(Follower follower, String name, PathChain chain) {
        this.follower = follower;
        this.name = name;
        this.chain = chain;
    }

    public PedroRunner(Follower follower, String name, Supplier<PathChain> chain, double maxPower,double timeout, RobotHardware robotHardware) {
        this(follower,name,chain, maxPower);
        this.timeout = timeout;
        this.robotHardware = robotHardware;
    }

    public PedroRunner(Follower follower, String name, PathChain chain, boolean isHoldEnd, RobotHardware robotHardware) {
        this(follower,name,chain);
        this.isHoldEnd = isHoldEnd;
        this.robotHardware = robotHardware;
    }
    public PedroRunner(Follower follower, String name, Supplier<PathChain> chain, double maxPower) {
        this.follower = follower;
        this.name = name;
        this.pathChainSupplier = chain;
        this.maxPower = maxPower;
    }

    public String toString() {
        String str = "PedroRunner - " + name;
        if (path!=null) {
            str += " path end pose:" + path.getFirstControlPoint() + " -> " + path.getLastControlPoint();
        }
        else if(chain!=null){
            str += " chain size:" + chain.size() + " : " + chain.getPath(0).getFirstControlPoint() + " -> " +
                    chain.getPath(chain.size()-1).getLastControlPoint();
        } else if (pathChainSupplier !=null) {
            str += " :" + pathChainSupplier.get().getPath(0);
        } else if(name.equalsIgnoreCase("turn")){
            str += "turnTo "+turnDegree+" degrees";
        }
        return str;
    }

    public boolean isDone(){
        return !follower.isBusy() || isDone;
    }

    public void prepare(){
        startTime = System.currentTimeMillis();
        Logger.logFile("PedroRunner prepare - curr pose:"+follower.getPose());
        follower.setMaxPower(maxPower);
        if (path!=null) {
            follower.followPath(path);
        }else if(chain!=null) {
            if(isHoldEnd){
                follower.followPath(chain,true);
            }else{
                follower.followPath(chain);
            }
        }else if(pathChainSupplier!=null) {
            Logger.logFile("PedroRunner in pathchansupplier, pose:"+follower.getPose());
            follower.followPath(pathChainSupplier.get());
        }else if(name.equalsIgnoreCase("turnTo")){
            follower.setMaxPower(maxPower);
            follower.turnTo(turnDegree);
        }else{
            Logger.logFile("Incorrect PedroRunner set up");
        }
    }

    public void execute() {
        follower.update();
//        Logger.logFile("curPose:"+ follower.getPose());
        if(name.equalsIgnoreCase("turnTo")
                && (follower.getVelocity().getMagnitude()==0 || Math.abs(follower.getHeading()-turnDegree) < 5)){
            Logger.logFile("follower.getHeading()" + Math.toDegrees(follower.getHeading()));
                isDone = true;
        }
    }

    public void cleanUp(){
        Logger.logFile(name + " isDone, now current pos:"+follower.getPose());
    }

    public void stop(){
        follower.breakFollowing();
        Logger.logFile("stop() in PedroRunner" + name);
    }

}
