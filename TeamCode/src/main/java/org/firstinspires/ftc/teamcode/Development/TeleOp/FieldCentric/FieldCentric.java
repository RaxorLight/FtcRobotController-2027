 /*
 12/22/26
 Version 0.1
 Status: Development
  */

package org.firstinspires.ftc.teamcode.Development.TeleOp.FieldCentric;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.robotcore.external.navigation.UnnormalizedAngleUnit;
import org.firstinspires.ftc.teamcode.Libraries.GoBildaPinpointDriver;

import java.util.Locale;

@TeleOp(name = "Field Centric")
public class FieldCentric extends OpMode {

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
    double speed_multiplier = 0.6;
    GoBildaPinpointDriver odo;
    double oldTime = 0;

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

        odo = hardwareMap.get(GoBildaPinpointDriver.class, "odo"); // odo set up

        odo.setOffsets(-189, 0, DistanceUnit.MM); // set x and y offset
        odo.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD); // set encoder resolution
        odo.setEncoderDirections(GoBildaPinpointDriver.EncoderDirection.REVERSED, GoBildaPinpointDriver.EncoderDirection.FORWARD); // set encoder directions

        odo.resetPosAndIMU(); // reset before running robot


        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
        shooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

    }

    @Override
    public void loop() {
        odo.update(); //update odometry values

        // mecanum drive
        double y = -gamepad1.left_stick_y;
        double x = gamepad1.left_stick_x;
        double rx = gamepad1.right_stick_x;

        // field centric calculations
        double theta = Math.atan2(y,x);
        double r = Math.hypot(x,y);

        theta = AngleUnit.normalizeRadians(theta - odo.getHeading(AngleUnit.RADIANS)); // theta = theta - robot heading

        double ny = r * Math.sin(theta);
        double nx = r * Math.cos(theta);

        // set motor power based on field centric calculations and joystick values
        frontLeft.setPower((ny + nx + rx) * speed_multiplier);
        backLeft.setPower((ny - nx + rx) * speed_multiplier);
        frontRight.setPower((ny - nx - rx) * speed_multiplier);
        backRight.setPower((ny + nx - rx) * speed_multiplier);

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
            cur_target_velocity = gamepad1.right_trigger * 1540; // adjust when need to change rpm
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

        if (cur_target_velocity == 0) { // close gate if current target velocity is 0
            gate.setPosition(1);
        } else if (cur_velocity > cur_target_velocity * 0.97) { // open gate a little bit before it hits target
            gate.setPosition(0.3);
        } else {
            gate.setPosition(1);
        }

        if (gamepad1.a){
            odo.resetPosAndIMU(); //resets the position to 0 and recalibrates the IMU
        }

        if (gamepad1.b){
            odo.recalibrateIMU(); //recalibrates the IMU without resetting position
        }

        double newTime = getRuntime();
        double loopTime = newTime-oldTime;
        double frequency = 1/loopTime;
        oldTime = newTime;

        telemetry.addData("Target Shooter Velocity", cur_target_velocity);
        telemetry.addData("Current Shooter Velocity", "%.2f", cur_velocity);

        Pose2D pos = odo.getPosition();
        String data = String.format(Locale.US, "{X: %.3f, Y: %.3f, H: %.3f}", pos.getX(DistanceUnit.MM), pos.getY(DistanceUnit.MM), pos.getHeading(AngleUnit.DEGREES));
        telemetry.addData("Position", data);

            /*
            gets the current Velocity (x & y in mm/sec and heading in degrees/sec) and prints it.
             */
        String velocity = String.format(Locale.US,"{XVel: %.3f, YVel: %.3f, HVel: %.3f}", odo.getVelX(DistanceUnit.MM), odo.getVelY(DistanceUnit.MM), odo.getHeadingVelocity(UnnormalizedAngleUnit.DEGREES));
        telemetry.addData("Velocity", velocity);


            /*
            Gets the Pinpoint device status. Pinpoint can reflect a few states. But we'll primarily see
            READY: the device is working as normal
            CALIBRATING: the device is calibrating and outputs are put on hold
            NOT_READY: the device is resetting from scratch. This should only happen after a power-cycle
            FAULT_NO_PODS_DETECTED - the device does not detect any pods plugged in
            FAULT_X_POD_NOT_DETECTED - The device does not detect an X pod plugged in
            FAULT_Y_POD_NOT_DETECTED - The device does not detect a Y pod plugged in
            FAULT_BAD_READ - The firmware detected a bad I²C read, if a bad read is detected, the device status is updated and the previous position is reported
            */
        telemetry.addData("Status", odo.getDeviceStatus());

        telemetry.addData("Pinpoint Frequency", odo.getFrequency()); //prints/gets the current refresh rate of the Pinpoint

        telemetry.addData("REV Hub Frequency: ", frequency); //prints the control system refresh rate

        telemetry.update();
    }
}