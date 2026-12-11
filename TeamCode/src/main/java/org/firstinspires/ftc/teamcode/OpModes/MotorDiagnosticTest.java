package org.firstinspires.ftc.teamcode.OpModes;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

/**
 * Motor Diagnostic Test
 * This OpMode helps identify which motor port is connected to which physical motor
 *
 * Controls:
 * - DPAD UP: Run FL motor forward
 * - DPAD DOWN: Run RL motor forward
 * - DPAD LEFT: Run FR motor forward
 * - DPAD RIGHT: Run RR motor forward
 * - A: Run ALL motors forward
 * - B: Stop all motors
 */
@TeleOp(name="Motor Diagnostic Test", group="Test")
public class MotorDiagnosticTest extends OpMode {
    DcMotorEx flMotor, frMotor, rlMotor, rrMotor;

    @Override
    public void init() {
        flMotor = hardwareMap.get(DcMotorEx.class, "FLMotor");
        frMotor = hardwareMap.get(DcMotorEx.class, "FRMotor");
        rlMotor = hardwareMap.get(DcMotorEx.class, "RLMotor");
        rrMotor = hardwareMap.get(DcMotorEx.class, "RRMotor");
        rlMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        flMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        frMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        rrMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        flMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        frMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rlMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rrMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        stopAll();
    }

    @Override
    public void loop() {
        // Stop all first
        if (gamepad1.b) {
            stopAll();
        }

        // Test individual motors
        if (gamepad1.dpad_up) {
            stopAll();
            flMotor.setPower(0.3);
            telemetry.addData("Testing", "FL Motor (DPAD UP)");
            telemetry.addData("Expected", "FRONT LEFT wheel should spin");
        }
        else if (gamepad1.dpad_down) {
            stopAll();
            rlMotor.setPower(0.3);
            telemetry.addData("Testing", "RL Motor (DPAD DOWN)");
            telemetry.addData("Expected", "REAR LEFT wheel should spin");
        }
        else if (gamepad1.dpad_left) {
            stopAll();
            frMotor.setPower(0.3);
            telemetry.addData("Testing", "FR Motor (DPAD LEFT)");
            telemetry.addData("Expected", "FRONT RIGHT wheel should spin");
        }
        else if (gamepad1.dpad_right) {
            stopAll();
            rrMotor.setPower(0.3);
            telemetry.addData("Testing", "RR Motor (DPAD RIGHT)");
            telemetry.addData("Expected", "REAR RIGHT wheel should spin");
        }
        else if (gamepad1.a) {
            flMotor.setPower(0.3);
            frMotor.setPower(0.3);
            rlMotor.setPower(0.3);
            rrMotor.setPower(0.3);
            telemetry.addData("Testing", "ALL Motors Forward (A)");
            telemetry.addData("Expected", "Robot should move forward");
        }
        else if (!gamepad1.b) {
            telemetry.addData("Instructions", "Press DPAD to test individual motors");
            telemetry.addData("", "Press A to test all motors");
            telemetry.addData("", "Press B to stop");
        }

        telemetry.addData("FL Motor Power", flMotor.getPower());
        telemetry.addData("FR Motor Power", frMotor.getPower());
        telemetry.addData("RL Motor Power", rlMotor.getPower());
        telemetry.addData("RR Motor Power", rrMotor.getPower());
        telemetry.update();
    }

    private void stopAll() {
        flMotor.setPower(0);
        frMotor.setPower(0);
        rlMotor.setPower(0);
        rrMotor.setPower(0);
    }

    @Override
    public void stop() {
        stopAll();
    }
}