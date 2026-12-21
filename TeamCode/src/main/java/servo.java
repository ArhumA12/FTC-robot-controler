import com.qualcomm.robotcore.hardware.HardwareMap;

public class Servo {
    private DcMoter moter;
    private Servo servo;

    public void init(){
        motor = HardwareMap.get(DCmotor.class, "motor");
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        servo = HardwareMap.get(Servo.class, "servo");
    }
    public void setMotorSpeed(double speed){
        motor.setPower(speed);
    }
    public void setServoPosition(double postition){
        servo.setPosition(0.5-(position*0.5));
    }
}
public class ServoOpModw extends Opmode {
    servo S1 = new Servo();

    @Override
    public void init() {
        S1.init();
    }
    @Override
    public void loop(){
        WaitforStart();
        while(OpModeIsActive){
            double triggerValue = gamepad1.left_trigger;
            S1.setServoPosition(triggerValue);
    }
}