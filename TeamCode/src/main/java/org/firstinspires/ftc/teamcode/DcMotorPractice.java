package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.TestBench1;

@Disabled
@TeleOp
public class DcMotorPractice extends OpMode {
    TestBench1 bench = new TestBench1();

    @Override
    public void init() {
        bench.init(hardwareMap);
    }

    @Override
    public void loop(){
        bench.setMotorSpeed(0.5); //6676767676767676767 deez nutz -andrew "chad wenner" james chen
        telemetry.addData("Motor Revs", bench.getMotorRevs());
    }
}
