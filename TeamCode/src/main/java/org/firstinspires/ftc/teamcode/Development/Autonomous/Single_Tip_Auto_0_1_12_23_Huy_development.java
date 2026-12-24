/*
12/21/26
Version 0.2
Status: Development
Huy
 */

package org.firstinspires.ftc.teamcode.Development.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;

@Autonomous
public class Single_Tip_Auto_0_1_12_23_Huy_development extends LinearOpMode {

    private DcMotor frontLeft = null;
    private DcMotor frontRight = null;
    private DcMotor backLeft = null;
    private DcMotor backRight = null;
    private DcMotor intake = null;
    private DcMotorEx shooter = null;

    private Servo gate = null;

    double P = 52.3031;
    double F = 14.2475;
    double cur_velocity;
    double speed_multiplier = 0.6;

    @Override
    public void runOpMode() throws InterruptedException {
        frontLeft = hardwareMap.get(DcMotor.class, "frontLeft");
        frontRight = hardwareMap.get(DcMotor.class, "frontRight");
        backLeft = hardwareMap.get(DcMotor.class, "backLeft");
        backRight = hardwareMap.get(DcMotor.class, "backRight");
        shooter = hardwareMap.get(DcMotorEx.class, "shooter");
        intake = hardwareMap.get(DcMotor.class, "intake");

        gate = hardwareMap.get(Servo.class, "gate");

        frontLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        backLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        shooter.setDirection(DcMotorSimple.Direction.REVERSE);
        intake.setDirection(DcMotorSimple.Direction.REVERSE);

        // Set drive motors to BRAKE so the robot stops cleanly between steps
        frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
        shooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        telemetry.addData("Status", "Initialized and Ready");
        telemetry.update();

        waitForStart();

        // 1. Move backwards
        telemetry.addData("Status", "1 - Initial backup");
        telemetry.update();
        drive(-1, 0, 0);
        sleep(250);
        stop_drive();
        sleep(200);

        // 2. Begin launch sequence
        telemetry.addData("Status", "2 - Spinning up flywheel");
        telemetry.update();
        gate.setPosition(1);
        shooter_power(1530);
        sleep(7000);

        telemetry.addData("Status", "3 - First cycle");
        telemetry.update();
        gate.setPosition(0.3);
        intake.setPower(0.8);
        sleep(400);

        gate.setPosition(1);
        sleep(1000);

        telemetry.addData("Status", "4 - Second cycle");
        telemetry.update();
        gate.setPosition(0.3);
        intake.setPower(0.9);
        sleep(2000);

        // Stop intake and flywheel to save battery current before driving
        gate.setPosition(1);
        intake.setPower(0);
        shooter.setVelocity(0);
        sleep(200);

        // 3. Strafe right
        telemetry.addData("Status", "5 - Strafing right");
        telemetry.update();
        drive(0, 1, 0);
        sleep(1100);
        stop_drive();
        sleep(200);

        // 4. Move backwards to park
        telemetry.addData("Status", "6 - Driving backwards to park");
        telemetry.update();
        drive(-1, 0, 0);
        sleep(1950);
        stop_drive();
        sleep(200);

        // 5. Final park strafe
        telemetry.addData("Status", "7 - Final strafe");
        telemetry.update();
        drive(0, 1, 0);
        sleep(250);
        stop_drive();

        telemetry.addData("Status", "Autonomous Complete");
        telemetry.update();
    }

    private void drive(double y, double x, double rx) {
        frontLeft.setPower((y + x + rx) * speed_multiplier);
        backLeft.setPower((y - x + rx) * speed_multiplier);
        frontRight.setPower((y - x - rx) * speed_multiplier);
        backRight.setPower((y + x - rx) * speed_multiplier);
    }

    private void stop_drive() {
        frontLeft.setPower(0);
        frontRight.setPower(0);
        backLeft.setPower(0);
        backRight.setPower(0);
    }

    private void shooter_power(double cur_target_velocity) {
        cur_velocity = shooter.getVelocity();
        shooter.setVelocity(cur_target_velocity);
    }
}
