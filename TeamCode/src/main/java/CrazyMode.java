public class CrazyMode {
    double y;
    double x;
    if(gamepad1.a){
        x=gamepad1.left_stick_y;
        y=gamepad1.left_stick_x;
    }else{
        x=gamepad1.left_stick_x;
        y=gamepad1.left_stick_y;
    }
    telemetry.addData("X",x);
    telemetry.addData("Y",y);
    telemetry.update();
