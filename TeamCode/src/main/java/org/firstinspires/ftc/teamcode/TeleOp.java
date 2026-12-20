package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.ImuOrientationOnRobot;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
/*
Control Hub
- Servo 5: feeder
-Servo 1: slapper
- Servo 4: leftFlower
- Motor 0: backRightMotor
- Motor 2: intake
- Motor 3: frontRightMotor

Expansion Hub 3
- Servo 0: rightFlower
- Motor 0: launcher
- Motor 1: backLeftMotor
- Motor 2: frontLeftMotor

*/
@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "Buford2")
public class TeleOp extends LinearOpMode {

    private DcMotorEx launcher;
    private Servo flowerSwatter;
    private CRServo feeder;
    private CRServo slapper;
    private DcMotor intake;
    private DcMotor frontLeftMotor;
    private DcMotor backLeftMotor;
    private DcMotor frontRightMotor;
    private DcMotor backRightMotor;
    private IMU imu;
    private ImuOrientationOnRobot orientation;
    private double Yaw;

    // Launcher settings
    // private final double launcherBaseVelocity = 0.35;
    // private final double launcherBoostPerSecond = 0.01;
    // private final double launcherMaxPower = 0.57;

    // private double gateStartTime = 0;
    private double launcherVelocity = 2470;

    @Override
    public void runOpMode() {

        frontLeftMotor = hardwareMap.dcMotor.get("frontLeftMotor");
        backLeftMotor = hardwareMap.dcMotor.get("backLeftMotor");
        frontRightMotor = hardwareMap.dcMotor.get("frontRightMotor");
        backRightMotor = hardwareMap.dcMotor.get("backRightMotor");

        launcher = hardwareMap.get(DcMotorEx.class, "launcher");
        feeder = hardwareMap.get(CRServo.class, "feeder");
        intake = hardwareMap.get(DcMotor.class, "intake");
        slapper = hardwareMap.get(CRServo.class, "slapper");
        flowerSwatter = hardwareMap.get(Servo.class, "flowerSwatter");
        // Keep the original wheel directions
        frontRightMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        backRightMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        //Brake mode
        frontLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        // Set launcher velocity here to give a starting velocity

        flowerSwatter.setPosition(1);

        imu = hardwareMap.get(IMU.class, "imu");
        orientation = new RevHubOrientationOnRobot(RevHubOrientationOnRobot.LogoFacingDirection.RIGHT, RevHubOrientationOnRobot.UsbFacingDirection.FORWARD);
        imu.initialize(new IMU.Parameters(orientation));
        imu.resetYaw();

        waitForStart();

        if (isStopRequested()) return;

        while (opModeIsActive()) {

            // Mecanum drive - original controls unchanged
            double y = gamepad1.left_stick_y;
            double x = -gamepad1.left_stick_x * 1.1;
            double rx = -gamepad1.right_stick_x;

            double denominator = Math.max(
                    Math.abs(y) + Math.abs(x) + Math.abs(rx), 1
            );

            double frontLeftPower = (y + x + rx) / denominator;
            double backLeftPower = (y - x + rx) / denominator;
            double frontRightPower = (y - x - rx) / denominator;
            double backRightPower = (y + x - rx) / denominator;

            frontLeftMotor.setPower(frontLeftPower);
            backLeftMotor.setPower(backLeftPower);
            frontRightMotor.setPower(frontRightPower);
            backRightMotor.setPower(backRightPower);

            // Turn feeder on by HOLDING A. It will turn off if you let go.

            if (gamepad1.a) {
                feeder.setPower(-0.6);
            } else {
                feeder.setPower(0);
            }
            //the slapper turns on when feeder turns on
            // Slapper moves forward and backward while feeder is active
            if (gamepad1.a) {
                slapper.setPower(0.7);
            } else {
                slapper.setPower(0);
            }
            //flower swatter
            // Intake will not be on to start. RT and LT for intake/outtake
            if (gamepad1.right_trigger > 0.5) {
                intake.setPower(0.4);
            } else if (gamepad1.left_trigger > 0.5) {
                intake.setPower(-0.4);
            } else if (gamepad1.right_bumper) {
                intake.setPower(0.4);
                flowerSwatter.setPosition(0.3);
            } else {
                flowerSwatter.setPosition(1);
                intake.setPower(0);
            }

            if (gamepad1.dpad_up){
                launcherVelocity+=20;
                sleep(200); // this 'sleep' is a lazy way of debouncing button
            }
            else if (gamepad1.dpad_down){
                launcherVelocity-=20;
                sleep(200); // this 'sleep' is a lazy way of debouncing button
            }
            launcher.setVelocity(-launcherVelocity);

            telemetry.addData("Target Velocity", launcherVelocity);
            telemetry.addData("Actual Velocity", launcher.getVelocity());
            telemetry.addData("Feeder Power", feeder.getPower());

            Yaw = imu.getRobotYawPitchRollAngles().getYaw();
            telemetry.addData("Yaw:", Yaw);
            telemetry.update();
        }
    }
}