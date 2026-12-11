package org.firstinspires.ftc.teamcode.OpModes;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.CRServoImplEx;
import com.qualcomm.robotcore.hardware.PwmControl;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.ServoImplEx;

import org.firstinspires.ftc.teamcode.Robot.Logger;

import java.util.ArrayList;


@TeleOp(name="Servos Test", group="Test")
public class ServoTesterOpMode extends OpMode {
    ArrayList<String> servoList = new ArrayList<String>();
    int curr = 0;
    boolean isEngaged;
    boolean keyPressed;
    int value = 1500;
    Servo servo;
    CRServo servoCr;
    @Override
    public void init() {
        for(String name : hardwareMap.getAllNames(Servo.class)) {
            servoList.add(name);
        }
        Logger.logFile("List 1: " + servoList.toString());
        for(String name : hardwareMap.getAllNames(CRServo.class)) {
            servoList.add(name);
        }
        Logger.logFile("List: " + servoList.toString());
    }

    @Override
    public void loop() {
        displayServo();
        displayValue();
        updateTelemetry(telemetry);
        if (!keyPressed) {
            if (gamepad1.dpad_left) {
                value = Math.max(500, value - 25);
            } else if (gamepad1.dpad_right) {
                value = Math.min(2500, value + 25);
            }
            if (gamepad1.x) {
                if (isEngaged) {
                    if (servo != null) {
                        ((ServoImplEx)servo).setPwmDisable();
                    }
                    if (servoCr != null) {
                        ((CRServoImplEx)servoCr).setPwmDisable();
                    }

                    isEngaged = false;
                    value = 1500;   // reset to mid-point
                } else {
                    try {
                        servo = hardwareMap.servo.get(servoList.get(curr));
                    } catch (Exception e) {
                        servo = null;
                    }
                    if (servo != null) {
                        servoCr = null;
                        ((ServoImplEx) servo).setPwmRange(new PwmControl.PwmRange(500, 2500));
                        ((ServoImplEx) servo).setPwmEnable();
                    } else {
                        try {
                            servoCr = hardwareMap.crservo.get(servoList.get(curr));
                            ((CRServoImplEx) servoCr).setPwmRange(new PwmControl.PwmRange(500, 2500));
                            ((CRServoImplEx) servoCr).setPwmEnable();
                        } catch (Exception e){
                            servoCr = null;
                        }

                    }
                    isEngaged = true;
                }
            }
            if (isEngaged) {
                if (servo != null) {
                    servo.setPosition(1.0 * (value - 500) / 2000);
                } else {
                    servoCr.setPower(1.0 * (value - 1500) / 2000);
                }
            }
            if (!isEngaged) {
                if (gamepad1.dpad_up) {
                    curr = curr - 1;
                    if (curr < 0) {
                        curr = servoList.size() - 1;
                    }
                } else if (gamepad1.dpad_down) {
                    curr = curr + 1;
                    if (curr == servoList.size()) {
                        curr = 0;
                    }
                }
            }
        }
        keyPressed = gamepad1.dpad_up || gamepad1.dpad_down || gamepad1.dpad_right || gamepad1.dpad_left || gamepad1.x;
    }

    void displayServo() {
        telemetry.addLine("Servo:" + servoList.get(curr) +  (isEngaged?" -> Engaged":""));
    }

    void displayValue() {
        telemetry.addData("Int Value", value);
        telemetry.addData("Decimal Value", (value-500)/2000.0);
        telemetry.addData("Key pressed", keyPressed);
    }

    @Override
    public void stop() {
        if (isEngaged && servo!=null) {
            ((ServoImplEx)servo).setPwmDisable();
            isEngaged = false;
            value = 1500;   // reset to mid-point
        }
    }

}