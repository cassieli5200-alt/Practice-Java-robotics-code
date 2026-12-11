//package org.firstinspires.ftc.teamcode.RobotControl.Shooting;
//
//import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.hardware.DcMotorEx;
//import com.qualcomm.robotcore.hardware.DcMotorSimple;
//
//import org.firstinspires.ftc.teamcode.Robot.RobotProfile;
//
//public class FlywheelControl {
//    public static double FLYWHEEL_RPM_TO_TPS_VELOCITY; // 23.8
//    public DcMotorEx flywheelMotor_R;
//    public DcMotorEx flywheelMotor_L;
//    private final RobotProfile profile;
//
//    public FlywheelControl(RobotProfile profile, DcMotorEx flywheelMotor_R, DcMotorEx flywheelMotor_L) {
//        this.profile = profile;
//        this.flywheelMotor_R = flywheelMotor_R;
//        this.flywheelMotor_L = flywheelMotor_L;
//    }
//
//    public void init()
//    {
//        flywheelMotor_R.setDirection(DcMotorSimple.Direction.FORWARD);
//        flywheelMotor_L.setDirection(DcMotorSimple.Direction.REVERSE);
//        flywheelMotor_L.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        flywheelMotor_R.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//
//        flywheelMotor_R.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        flywheelMotor_L.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        flywheelMotor_R.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
//        flywheelMotor_L.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
//        flywheelMotor_R.setVelocityPIDFCoefficients(profile.flywheelPID.coefficientsFlywheelVelocityPIDF.P, profile.flywheelPID.coefficientsFlywheelVelocityPIDF.I,profile.flywheelPID.coefficientsFlywheelVelocityPIDF.D,profile.flywheelPID.coefficientsFlywheelVelocityPIDF.F);
//        flywheelMotor_L.setVelocityPIDFCoefficients(profile.flywheelPID.coefficientsFlywheelVelocityPIDF.P, profile.flywheelPID.coefficientsFlywheelVelocityPIDF.I,profile.flywheelPID.coefficientsFlywheelVelocityPIDF.D,profile.flywheelPID.coefficientsFlywheelVelocityPIDF.F);
//    }
//
//    public void setPower(double power) {
//        flywheelMotor_R.setPower(power);
//        flywheelMotor_L.setPower(power);
//    }
//    public double getPower()
//    {
//        return flywheelMotor_L.getPower();
//
//    }
//
//    public double getMotorVelocity() {
//        return flywheelMotor_L.getVelocity();
//    }
//
//    public void setTargetVelocity(double velocity) {
//        setMotorVelocity(velocity);
//    }
//
//    private void setMotorVelocity(double velocity) {
//        flywheelMotor_R.setVelocity(velocity);
//        flywheelMotor_L.setVelocity(velocity);
//    }
//
//    /*
//    public void spinUp() {
//        setMotorVelocity(targetVelocityTps);
//        isEngaged = true;
//    }
//
//    public void spinUp(double targetVelocityTps){
//        setMotorVelocity(targetVelocityTps);
//    }
//
//    /*
//    public void spinUp(boolean doLeft, boolean doRight) {
//        if (doLeft)
//        {
//            flywheelMotor_L.setVelocity(targetVelocityTps);
//        } else
//            flywheelMotor_L.setPower(0);
//        if (doRight)
//        {
//            flywheelMotor_R.setVelocity(targetVelocityTps);
//        } else
//            flywheelMotor_R.setPower(0);
//        //isEngaged = true;
//    }
//
//    public void spinDown() {
//        isEngaged = false;
//        setPower(0);
//    }
//    */
//
//    /*
//    public void update() {
//        if (isTargetVelocityChanged) {
//            currentVelocityTps = flywheelMotor_R.getVelocity() * (isRightReversed ? -1 : 1);
//            currentVelocityRpm = currentVelocityTps / FLYWHEEL_RPM_TO_TPS_VELOCITY;
//            if (isEngaged) {
//                if (Math.abs(targetVelocityTps) > 10) {
//                    setMotorVelocity(targetVelocityTps);
//                } else {
//                    setPower(0);
//                }
//            }
//            isTargetVelocityChanged = false;
//        }
//    }
//
//    public double getCurrentVelocityRpm() {
//        return currentVelocityRpm;
//    }
//
//    public double getTargetVelocityRpm() {
//        return targetVelocityRpm;
//    }
//    public double getCurrentVelocityTps() {
//        return currentVelocityTps;
//    }
//
//    public double getTargetVelocityTps() {
//        return targetVelocityTps;
//    }
//
//    public boolean isEngaged() {
//        return isEngaged;
//    }
//
//    */
//}
