public class Chapter7 {
    private DigitalChannel TouchSensor;
    private DcMotor Motor;
    private Double ticksPerRotation;
}
@Override
public void init(){
    TouchSensor = hardwareMap.get(DigitalChannel.class, "touchSensor");
    TouchSensor.setMode(digitalChannel.mode.INPUT);
    Motor = hardwareMap.get(DcMotor.class, "motor");
    Motor.setMode(DcMotor.runMode.RUN_USING_ENCODER);
    ticksPerRotation = motor.getMotorType().getTicksPerRev();
    Motor.getPower();
}
public boolean isTouchSensorPressed(){
    return !touchSensor.getState();
}
public void setMotorSpeed(double, speed){
    Motor.setPower(speed);
}
public double getMotorRotations(){
    return motor.getCurrentPosition/ticksPerRotation
}
public void setZeroPowerBehavior(DcMotor.zeroPowerBehavior b){
    motor.setZeroPowerBehavior(b);
}
public double squareInputWithSign(double input){
    double output = input*input;
    if (input < 0){
        output = output * -1;
    }
    return output;
}
public class Chapter7 extends OpMode{
     Chapter7 object = new Chapter7();
     @Override
     public void init(){
         object.init();
     }
     @Override
     public void loop(){
         object.isTocuhSensorPressed();
         object.setMotorSpeed(1);
         object.getMotorRotations();
         if (gamepad1.a){
             object.setZeroPowerBehavior(DcMotor.zeroPowerBehavior.BRAKE);
         }
         if (gamepad1.b){
             object.setZeroPowerBehavior(DcMotor.zeroPowerBehavior.FLOAT);
         }
         double input = -gampad1.left_Stick_y;
         double output = squareInputWithSign(input);
         motor.setPower(output);
     }
}