package org.firstinspires.ftc.teamcode.Development.TeleOp.FieldCentric;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Libraries.AprilTagWebcam;

@TeleOp

public class AprilTagAutoAlign_0_1_12_23_Jacy_development extends OpMode {

    private final AprilTagWebcam aprilTagWebcam = new AprilTagWebcam();
    private final FieldCentric drive = new FieldCentric();

    //----------------------PD controller----------------------------/
    double kP =0.002;
    double error = 0;
    double lastError=0;
    double goalX= 0; //offset here
    double angleTolerance = 0.4;
    double kD= 0;
    @Override
    public void init(){

    }

     @Override
     public void loop(){

    }
}
