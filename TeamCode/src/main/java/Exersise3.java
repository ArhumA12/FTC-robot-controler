package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
@TeleOp
public class Exerise3 extends OpMode{
    @Override
    public void init(){
        int left = gamepad1.left_stick_y;
        int right = gamepad1.right_stick_y;
        double diff = left-right;
        double sum = left+right;
        telemetry.addData(diff);
        telemetry.addData(sum);

    }
    @Override
    public void loop(){
        telemetry.addData("Right Stick x", gamepad1.right_stick_x);
        telemetry.addData("Right Stick y", gamepad1.right_stick_y);
        telemetry.addData("Button B", gamepad1.b);
    }

}
