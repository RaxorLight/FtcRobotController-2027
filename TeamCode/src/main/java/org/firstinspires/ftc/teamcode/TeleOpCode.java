package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp
public class TeleOpCode extends OpMode {

    public DcMotor frontLeft = null;
    public DcMotor frontRight = null;
    public DcMotor backLeft = null;
    public DcMotor backRight = null;
    public DcMotor shooter = null;
    public DcMotor intake = null;
    public Servo gate = null;

    @Override
    public void init() {
        frontLeft = hardwareMap.get(DcMotor.class,"frontLeft");
        frontRight = hardwareMap.get(DcMotor.class,"frontRight");
        backLeft = hardwareMap.get(DcMotor.class,"backLeft");
        backRight = hardwareMap.get(DcMotor.class,"backRight");
        shooter = hardwareMap.get(DcMotor.class,"shooter");
        intake = hardwareMap.get(DcMotor.class,"intake");

        gate = hardwareMap.get(Servo.class, "gate");

        frontLeft.setDirection(DcMotor.Direction.REVERSE);
        backLeft.setDirection(DcMotor.Direction.REVERSE);
        shooter.setDirection(DcMotor.Direction.REVERSE);
        intake.setDirection(DcMotor.Direction.REVERSE);

    }

    @Override
    public void loop() {
        double y = -gamepad1.left_stick_y;
        double x = gamepad1.left_stick_x;
        double rx = gamepad1.right_stick_x;
        frontLeft.setPower((y + x + rx)* 0.8);
        backLeft.setPower((y - x + rx)* 0.8);
        frontRight.setPower((y - x - rx)* 0.8);
        backRight.setPower((y + x - rx)*0.8);

        if (gamepad1.right_bumper) {
            intake.setPower(0.5);
            shooter.setPower(0.5);
        } else if (gamepad1.left_bumper) {
            intake.setPower(-0.5);
        } else {
            intake.setPower(0);
        }

        if (gamepad1.right_trigger > 0) {
            shooter.setPower(gamepad1.right_trigger * 0.65);
        } else if  (gamepad1.left_trigger > 0) {
            shooter.setPower(gamepad1.left_trigger * -0.3);
        } else {
            shooter.setPower(0);
        }
        telemetry.update();

        if (gamepad1.a) {
            gate.setPosition(0);
        } else {
            gate.setPosition(0.5);
        }
    }
}


