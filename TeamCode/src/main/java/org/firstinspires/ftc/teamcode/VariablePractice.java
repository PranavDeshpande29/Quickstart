package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@Disabled
@TeleOp
public class VariablePractice extends OpMode {
    public void init() {
        int teamNumber = 23743;
        double motorSpeed = 0.75;
        boolean clawClosed = true;
        String teamName = "Hornet Hive";
        int motorAngle = 129;

        telemetry.addData("Team Number", teamNumber);
        telemetry.addData("Motor Speed", motorSpeed);
        telemetry.addData("Claw Closed", clawClosed);
        telemetry.addData("Name", teamName);
        telemetry.addData("Motor Angle", motorAngle);
    }

    @Override
    public void loop() {
        /*
        PRACTICE
        1. change the String variable "name" to your team name (DONE)
        2. create an int called "motorAngle" and store and angle between 0-180. display this in your init method. (DONE)
         */
    }
}
