public class TurboButton extends opmode{
    double speed;
    if(gamepad1.a){
        speed = gamepad1.letf_stick_y*1;
    }else{
        speed = gamepad1.letf_stick_y*0.5;
    }
telemetry.addData("Forward speed", speed);
    telemetry.update();

}
