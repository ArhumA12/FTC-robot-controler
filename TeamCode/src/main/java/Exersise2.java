package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
@Autonomous
public class Exersise2 extends linearOpMode{
    @Override
    public void runOpMode(){
        string Name = "Arhum";
        int Grade = 92;
        telemetry.addData(Name, "Grade: ", Grade);
        telemetry.update();
    }
}
