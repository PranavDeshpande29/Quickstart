package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class TestBench1 {
    private DcMotor motor; // linearSlideMotor0
    private double ticksPerRev; // revolutions

    public void init(HardwareMap hwmap){
        //touch sensor code

        //DC motor
        motor = hwmap.get(DcMotor.class, "motor");
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        ticksPerRev = motor.getMotorType().getTicksPerRev();
    }

    public void setMotorSpeed(double speed) {
        //accepts values from -1.0 to 1.0
        motor.setPower(speed);
    }

    public double getMotorRevs() {
        double gearRatio = (2.0/1.0);
        return motor.getCurrentPosition() / ticksPerRev * gearRatio; // normalizing ticks to revolutions
    }

}
