package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@Disabled
@TeleOp
public class GamePadPractice extends OpMode {

    @Override
    public void init() {

    }

    @Override
    public void loop() {
        //runs ~50x a second
        double speedForward = -gamepad1.left_stick_y / 2.0;
        double diffXJoysticks = gamepad1.left_stick_x - gamepad1.right_stick_x;
        double sumTriggers = gamepad1.left_trigger + gamepad1.right_trigger;

        telemetry.addData("Left X", gamepad1.left_stick_x);
        telemetry.addData("Left Y", speedForward);
        telemetry.addData("Right X", gamepad1.right_stick_x);
        telemetry.addData("Right Y", gamepad1.right_stick_y);
        telemetry.addData("Difference", diffXJoysticks);

        telemetry.addData("A Button", gamepad1.a);
        telemetry.addData("B Button", gamepad1.b);

        telemetry.addData("Sum Triggers", sumTriggers);
    }

    /*
    PRACTICE
    1. add telemetry for the right joystick (DONE)
    2. add telemetry for the B button (DONE)
    3. add telemetry data to report the DIFFERENCE between X left joystick and X right joystick. (DONE)
       a. created variable to define difference, diffXJoysticks
       b. added to telemetry in addData section
    4. add telemetry to report the sum of both rear triggers. (DONE)
     */
}

