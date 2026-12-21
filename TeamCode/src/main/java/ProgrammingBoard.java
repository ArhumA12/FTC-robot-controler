import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

public class ProgrammingBoard {
    privat DigitalChannel Touchcensor;
    @Overide
    public void init(HardwarMap HwMap){
        TouchSensor = HwMap.get(DigitalChannel.class, "Touch Sensor");
        TouchSensor.setMode(digitalChannel.mode.INPUT);
    }
    public Boolean getTouchSensorState(){
        retuns touchSensor.getState();
    }
    public Boolean isTouchSensorPressed(){
        returns !touchSensor.getState()
    }
    public boolean isTouchSensorReleased() {
        return touchSensor.getState();
    }
    if (programmingBoard.isTouchSensorReleased()) {
        telemetry.addData("Touch sensor", "Not Pressed");
    } else {
        telemetry.addData("Touch sensor", "Pressed");
    }

telemetry.update();
}
@TeleOp
public class TouchSensor extends OpMode (){
    ProgrammingBoard board = new ProgrammingBoard();
    board.init(hardwareMap);
    public void loop() {
        telemetry.addData("Touch sensor", board.getTouchSensorState());
        telemetry.addData("Touch sensor", board.isTouchSensorReleased());

    }
