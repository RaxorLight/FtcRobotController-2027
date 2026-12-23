/*
12/21/26
Version 0.1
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
public class SingleTip_Auto extends LinearOpMode {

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


        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
        shooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        waitForStart();

        // move backwards
        drive(-1,0,0);
        sleep(100);
        stop_drive();

        // begin shoot sequence
        gate.setPosition(1);
        shooter_power(1560);
        sleep(7000);

        gate.setPosition(0.3);
        intake.setPower(0.8);
        sleep(400);

        gate.setPosition(1);
        sleep(1000);

        gate.setPosition(0.3);
        intake.setPower(0.9);
        sleep(2000);

        gate.setPosition(1);
        intake.setPower(0);

        // start moving
        drive(0,1,0);
        sleep(1100);
        stop_drive();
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
        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
        shooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        cur_velocity = shooter.getVelocity();
        shooter.setVelocity(cur_target_velocity);

    }
}
