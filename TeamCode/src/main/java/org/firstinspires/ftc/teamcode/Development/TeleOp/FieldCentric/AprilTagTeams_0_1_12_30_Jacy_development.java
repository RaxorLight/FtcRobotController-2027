package org.firstinspires.ftc.teamcode.Development.TeleOp.FieldCentric;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Libraries.AprilTagWebcam;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;

@TeleOp
public class AprilTagTeams_0_1_12_30_Jacy_development extends OpMode {
    private final AprilTagWebcam aprilTagTeams = new AprilTagWebcam();
    boolean RedTeam = true;
    int[] teamTagIds;


    @Override
    public void init() {
        if (RedTeam) {
            teamTagIds = new int[]{1, 2, 3, 4};
        } else {

            teamTagIds = new int[]{5, 6, 7, 8};

        }

    }

    @Override
    public void loop() {
        double largestY = Double.NEGATIVE_INFINITY;
        double largestY_ID = -1;


    }
}