package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;

@TeleOp (name = "EasyDrive");

public class EasyDrive extends Opmode{
DcMotor LeftMotor;
DcMotor RightMotor;

@Override
    public void init(){
    LeftMotor = HardwareMap.get(DcMotor.class, "LeftMotor");
    RightMotor = HardwareMap.get(DcMotor.class, "RightMotor");
}
@Override
    public void loop(){
    if(gamepad1.a){
        LeftMotor.setPower(1);
        RightMotor.setPower(1);

    } else{
        LeftMotor.setPower(0);
        RightMotor.setPower(0);
    }
    if(gamepad1.b){
        LeftMotor.setPower(-1);
        RightMotor.setPower(-1);

    } else{
        LeftMotor.setPower(0);
        RightMotor.setPower(0);
    }
    if(gamepad1.x){
        LeftMotor.setPower(-1);
        RightMotor.setPower(1);

    } else{
        LeftMotor.setPower(0);
        RightMotor.setPower(0);
    }
    if(gamepad1.y){
        LeftMotor.setPower(1);
        RightMotor.setPower(-1);

    } else{
        LeftMotor.setPower(0);
        RightMotor.setPower(0);
    }
}
}
