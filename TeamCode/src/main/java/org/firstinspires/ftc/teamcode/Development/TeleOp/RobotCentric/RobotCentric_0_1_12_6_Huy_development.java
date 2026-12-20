package org.firstinspires.ftc.teamcode.Development.TeleOp.RobotCentric;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp
public class RobotCentric_0_1_12_6_Huy_development extends OpMode {

    public DcMotor frontLeft = null;
    public DcMotor frontRight = null;
    public DcMotor backLeft = null;
    public DcMotor backRight = null;
    public DcMotorEx shooter = null;
    public DcMotor intake = null;
    public Servo gate = null;

    double P = 52.3031;
    double F = 14.2475;
    double cur_target_velocity;
    double cur_velocity;

    @Override
    public void init() {
        // motors
        frontLeft = hardwareMap.get(DcMotor.class,"frontLeft");
        frontRight = hardwareMap.get(DcMotor.class,"frontRight");
        backLeft = hardwareMap.get(DcMotor.class,"backLeft");
        backRight = hardwareMap.get(DcMotor.class,"backRight");
        shooter = hardwareMap.get(DcMotorEx.class,"shooter");
        intake = hardwareMap.get(DcMotor.class,"intake");

        //servo
        gate = hardwareMap.get(Servo.class, "gate");

        // set direction
        frontLeft.setDirection(DcMotor.Direction.REVERSE);
        backLeft.setDirection(DcMotor.Direction.REVERSE);
        shooter.setDirection(DcMotor.Direction.REVERSE);
        intake.setDirection(DcMotor.Direction.REVERSE);

        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
        shooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

    }

    @Override
    public void loop() {

        // mecanum drive
        double y = -gamepad1.left_stick_y;
        double x = gamepad1.left_stick_x;
        double rx = gamepad1.right_stick_x;

        // set motor power based on joystick values
        frontLeft.setPower((y + x + rx) * 0.9);
        backLeft.setPower((y - x + rx) * 0.9);
        frontRight.setPower((y - x - rx) * 0.9);
        backRight.setPower((y + x - rx) * 0.9);

        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
        shooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        cur_velocity = shooter.getVelocity();
        shooter.setVelocity(cur_target_velocity);

        if (gamepad1.right_bumper) { // run intake and run shooter backward to counteract ball
            intake.setPower(0.8);
            // shooter.setPower(-0.5); // remove this when gate works
        } else if (gamepad1.left_bumper) { // intake backwards when
            intake.setPower(-0.5);
        } else {
            intake.setPower(0);
        }

        if (gamepad1.right_trigger > 0) { // run shooter based on right trigger value
            cur_target_velocity = gamepad1.right_trigger * 1525; // adjust when need to change rpm
        } else if  (gamepad1.left_trigger > 0) { // run shooter backwards based on left trigger value
            shooter.setPower(gamepad1.left_trigger * -0.5);
        } else {
            cur_target_velocity = 0;
        }

//        if (gamepad1.a) { // test gate and make it automatic w/ shooter when it works
//            gate.setPosition(0.3);
//        } else {
//            gate.setPosition(1);
//        }

        if (cur_target_velocity == 0) {
            gate.setPosition(1);
        } else if (cur_velocity > cur_target_velocity * 0.95) {
            gate.setPosition(0.3);
        } else {
            gate.setPosition(1);
        }

        telemetry.addData("Target Shooter Velocity", cur_target_velocity);
        telemetry.addData("Current Shooter Velocity", "%.2f", cur_velocity);

        telemetry.update();
    }
}


