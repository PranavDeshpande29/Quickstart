package org.firstinspires.ftc.teamcode.pedro;


//import com.pedropathing.utils.Angle;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.ImuOrientationOnRobot;
//import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.DcMotorEx;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;


//import org.firstinspires.ftc.robotcore.external.JavaUtil;
//import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
//import org.firstinspires.ftc.robotcore.internal.ftdi.eeprom.FT_EEPROM_232H;


// MAKE SURE TO CHANGE CLASS NAME TO MATCH THE NAME OF THE .JAVA FILE
@Autonomous(name = "ForwardDrive")
public class Auton1 extends LinearOpMode {


    private DcMotorEx fl, bl, fr, br, intake, launcher;
//    private CRServo gate;
    private CRServo feeder, slapper;
    private IMU imu;
    private ImuOrientationOnRobot orientation;
    private double Yaw;
    private double avgMotorTick;
    private ElapsedTime stepClock = new ElapsedTime();

    @Override
    public void runOpMode() throws InterruptedException {


        fl = hardwareMap.get(DcMotorEx.class, "frontLeftMotor");
        bl = hardwareMap.get(DcMotorEx.class, "backLeftMotor");
        fr = hardwareMap.get(DcMotorEx.class, "frontRightMotor");
        br = hardwareMap.get(DcMotorEx.class, "backRightMotor");
        intake = hardwareMap.get(DcMotorEx.class, "intake");
        launcher = hardwareMap.get(DcMotorEx.class, "launcher");
//        gate = hardwareMap.get(CRServo.class, "gate");
        imu = hardwareMap.get(IMU.class, "imu");
        feeder = hardwareMap.get(CRServo.class, "feeder");
        slapper = hardwareMap.get(CRServo.class, "slapper");


// you may have to change this to fr and br if your robot is moving in the wrong direction
        fl.setDirection(DcMotorSimple.Direction.REVERSE);
        bl.setDirection(DcMotorSimple.Direction.REVERSE);


        launcher.setDirection(DcMotorSimple.Direction.REVERSE);


        fl.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        fr.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        bl.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        br.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


        fl.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        bl.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        fr.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        br.setMode(DcMotor.RunMode.RUN_USING_ENCODER);


        fl.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        fr.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        bl.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        br.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);


        orientation = new RevHubOrientationOnRobot(RevHubOrientationOnRobot.LogoFacingDirection.RIGHT, RevHubOrientationOnRobot.UsbFacingDirection.FORWARD);
        imu.initialize(new IMU.Parameters(orientation));
        imu.resetYaw();


        waitForStart();
        stepClock.reset();
        // There are two function for movement; YOU WILL HAVE TO MAKE YOUR OWN SHOOTING AND INTAKING FUNCTIONS
        // Drive has three parameters; direction(can be f, b, l, or r, for forwards backwards, left, and right)
        // ticks, which is distance that can be any positive whole number, and speed, which is a decimal from 0 to 1
        // turn has the exact same parameters but can only go left and right


        // ENTER YOUR CODE HERE FOR DRIVING/SHOOTING
        if(opModeIsActive()){
            telemetry.addData("Yaw (Z)", Yaw + " Deg. (Heading)");
            telemetry.update();

            shoot(3);
            sleep(100);
            drive("b",600,0.8,0);
            sleep(100);
            drive("r",1200,0.8,0);
            sleep(100);
            drive("b,",3300,0.8,0);
        }
    }


    public void drive(String direction, int ticks, double speed, double degrees){
        double s = speed;
        // resets encoders
        fr.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        fl.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        br.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        bl.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        // sets the target position of the motors to the ticks value that user inputted
        if(direction.equalsIgnoreCase("f")) {
            //robot is moving forward so all motors have to move forward, so they are positive
            fr.setTargetPosition(ticks);
            fl.setTargetPosition(ticks);
            br.setTargetPosition(ticks);
            bl.setTargetPosition(ticks);
        } else if(direction.equalsIgnoreCase("b")) {
// robot is moving backward so all motors have to move backward, so they are negative
            fr.setTargetPosition(-ticks);
            fl.setTargetPosition(-ticks);
            br.setTargetPosition(-ticks);
            bl.setTargetPosition(-ticks);
// for strafing motors that are the diagonal have to move same direction
        } else if (direction.equalsIgnoreCase("r")){
            fr.setTargetPosition(-ticks);
            fl.setTargetPosition(ticks);
            br.setTargetPosition(ticks);
            bl.setTargetPosition(-ticks);
        } else if(direction.equalsIgnoreCase("l")){
            fr.setTargetPosition(ticks);
            fl.setTargetPosition(-ticks);
            br.setTargetPosition(-ticks);
            bl.setTargetPosition(ticks);
        } else if(direction.equalsIgnoreCase("dfl")){
            fr.setTargetPosition(ticks);
            fl.setTargetPosition(0);
            br.setTargetPosition(0);
            bl.setTargetPosition(ticks);
        } else if(direction.equalsIgnoreCase("dfr")){
            fr.setTargetPosition(0);
            fl.setTargetPosition(ticks);
            br.setTargetPosition(ticks);
            bl.setTargetPosition(0);
        } else if(direction.equalsIgnoreCase("dbl")){
            fr.setTargetPosition(-ticks);
            bl.setTargetPosition(-ticks);
        } else if(direction.equalsIgnoreCase("dbr")) {
            fl.setTargetPosition(-ticks);
            br.setTargetPosition(-ticks);
        }
        // sets motors to run to position defined above
        fr.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        fl.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        br.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        bl.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        while(fr.isBusy() || br.isBusy() || fl.isBusy() || bl.isBusy()){

            // isbusy() basically checks if the robot has reached its target position; if it hasn’t the while loop will send power to motors
            // Yaw defines the number of angles left (negative) or right (positive) that the bot has moved, and is displayed on the driver station
            Yaw = imu.getRobotYawPitchRollAngles().getYaw();
            telemetry.addData("Yaw:", Yaw);
            telemetry.update();
            // checks if the robot's Yaw is within 1.5 degrees of the target value, if not, it adjusts
            if(Math.abs(Yaw-degrees)<0.5) {
                fl.setPower(s);
                fr.setPower(s);
                bl.setPower(s);
                br.setPower(s);
                // if Yaw is greater than target degrees, decrease power of fl and bl to realign bot
            } else if (Yaw<degrees) {
                fl.setPower(s*0.8);
                fr.setPower(s);
                bl.setPower(s*0.8);
                br.setPower(s);
                // if Yaw is less than target degrees, decrease power of fr and br to realign bot
            } else if (Yaw>degrees) {
                fl.setPower(s);
                fr.setPower(s*0.8);
                bl.setPower(s);
                br.setPower(s*0.8);
            }
        }


    }
    public void turn(String direction, int degrees, double speed) {
        double s = speed;
        fr.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        fl.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        br.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        bl.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        // for turning, motors on the same side have to move in the same direction.
        if (direction.equalsIgnoreCase("L")) {
            while (Math.abs(Yaw - degrees) > 1.5) {
                fl.setPower(-s);
                fr.setPower(s);
                bl.setPower(-s);
                br.setPower(s);
            }
        } else if(direction.equalsIgnoreCase("R")){
            while (Math.abs(Yaw-degrees)<1.5){
                fl.setPower(s);
                fr.setPower(-s);
                bl.setPower(s);
                br.setPower(-s);
            }
        }
    }

    public void shoot(double durationSeconds) {
        stepClock.reset();
        while (opModeIsActive() && stepClock.seconds() < durationSeconds) {
            feeder.setPower(-1);
            launcher.setPower(1);
            slapper.setPower(1);
        }
        feeder.setPower(0);
        launcher.setPower(0);
    }
}