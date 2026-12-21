package org.firstinspires.ftc.teamcode.mechanisms;
import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.Range;
public class AnalogSignal {
    DigitalChannel touchSensor;
    DcMotor motor;
    Servo servo;
    AnalogInput pot;
    public void init(HardwareMap HWmap) {
        motor = HWmap.get(DcMotor.class, "motor");
        motor.setMode(DcMotor.runMode.RUN_USING_ENCODER);
        touchSensor = HWmap.get(DigitalChannel.class, "touchSensor");
        touchSensor.setMode(DigitalChannel.mode.INPUT);
        servo = HWmap.get(Servo.class, "servo");
        pot = HWmap.get(AnalogInput.class, "pot");
    }
    public void loop(){
    public void setMotorSpeed(double speed){
            motor.setPower(speed);
        }
    }
    public boolean isTouchSensorPressed(){
        return !touchSensor.getState();
    }

    public void setPosition(double position){
        servo.setPosition(position);
    }

    public double getPotAngle(){
        return Range.scale(pot.getVoltage(), 0, pot.getMaxVoltage(), 0, 270);
    }

    public double getAngle(){
        return Range.scale(pot.getVoltage(), 0, pot.getMaxVoltage(), 0.0, 1.0);
    }
}
