package org.firstinspires.ftc.teamcode.Testing;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class FlowerTest {
    private Servo servoArm;

    public void init(HardwareMap hwMap){
        servoArm = hwMap.get(Servo.class, "flowerRamp");
    }
    public void setServoArm(double angle){
        servoArm.setPosition(angle);
    }
}
