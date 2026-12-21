package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;

@TeleOp (name = "JoystickDrive");

public class JoystickDrive extends Opmode{
    DcMotor leftMotor;
    DcMotor rightMotor;
    Servo Claw;
    @Override
    public void init(){
        Claw = hardwaremap.get(Servo.class, "Claw");
        leftMotor = hardwaremap.get(dcmotor.class, "leftMotor");
        rightMotor = hardwaremap.get(dcmotor.class, "rightMotor");
    }
    @Override
    public void loop(){
        double power = -gamepad1.stick_y;
        leftmotor.setPower(power);
        rightmotor.setPower(power);
        if (gamepad1.a){
            Claw.setposition(0);
        }
        if (gamepad1.b){
            Claw.setposition(1);
        }
    }
}
