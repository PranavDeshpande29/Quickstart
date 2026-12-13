package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@Disabled
@TeleOp
public class UseRobotLocationOpMode extends OpMode {
    RobotLocationPractice robotLocationPractice = new RobotLocationPractice(0);


    @Override
    public void init() {
        robotLocationPractice.setAngle(0);
        robotLocationPractice.setX(0);
        robotLocationPractice.setY(0);
    }

    @Override
    public void loop() {
        if (gamepad1.a){
            robotLocationPractice.turnRobot(0.1);
        }
        else if (gamepad1.b) {
            robotLocationPractice.turnRobot(-0.1);
        }

        if (gamepad1.dpad_left){
            robotLocationPractice.changeX(0.1);
        }
        else if (gamepad1.dpad_right){
            robotLocationPractice.changeX(-0.1);
        }

        if (gamepad1.dpad_up){
            robotLocationPractice.changeY(-0.1);
        }
        else if (gamepad1.dpad_down){
            robotLocationPractice.changeY(0.1);
        }

        telemetry.addData("Heading", robotLocationPractice.getHeading());
        telemetry.addData("Angle",robotLocationPractice.getAngle());
        telemetry.addData("X Value", robotLocationPractice.getX());
        telemetry.addData("Y Value", robotLocationPractice.getY());
    }
}

/*
PRACTICE
1. add a double getAngle to your RobotLocationPractice, and display this in your OpMode
2. inside your RobotLocationPractice class,
   a. create a double x
   b. double getX()
   c. void changeX(double changeAmount)
   d. setX(double x)
3. inside your OpMode
   a. when left d-pad pressed +0.1 to x
   b. when right d-pad pressed -0.1 to x
   c. telemetry, display x value
4. add in support for y as well
   a. d-pad up -0.1, down 0.1

 */