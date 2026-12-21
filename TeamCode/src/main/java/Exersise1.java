package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
@teleop(name = "Hello World")
public class Exersise1 extends Opmode {
    @Override
    public void init(){
    }
    @Override
    public void loop(){
        telemetry.addData("Hello Arhum");
        telemetry.update();
    }
}

@Autonomous(name = "Hello World")
public class Exersise2 extends linerOpmode {
    @Override
    public void runOpMode(){
        telemetry.addData("Hello World");
        telemetry.update();
    }
}