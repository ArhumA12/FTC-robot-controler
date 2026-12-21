import androidx.annotation.NonNull;

public class RobotLocation{
    double angle;
    double x;
    double y;
    public RobotLocation(double angle) {
        this.angle = angle;
    }
    public double getHeading(){
        double angle = this.angle;
        while (angle > 180){
            angle -= 360;
        }
        while (angle < -180) {
            angle += 360
        }
    }
    @Override
    public String toString() {
        return "RobotLocation: angle (" + angle + ")";
    }
    public void turn(double angleChange){
        angle += angleChange;
    }
    public void setAngle(double angle){
        this.angle = angle;
    }
    public double getAngle() {
        return angle;
    }
    public double getX(){
        return x;
    }
    public void changeX(double change){
        x+=change;
    }
    public void setX(double x){
        this.x=x;
    }
    public double getY(){
        return y;
    }
    public void changeY(double change){
        y+=change;
    }
    public void sety(double y){
        this.y=y;
    }
}
public class LocationTest extends Opmode{
    RobotLocation RL;
    @Override
    public void init(){
        RL=new RobotLocation(90);
    }
    public void loop(){
        telemetry.addData(RL.getAngle());
        if(gampad1.Dpad_left){
            RL.changeX(-0.1);
        }
        if(gampad1.Dpad_right){
            RL.changeX(-.1);
        }
    }
        if(gampad1.Dpad_up){
        RL.changey(0.1);
    }
        if(gampad1.Dpad_down){
        RL.changey(-0.1);
    }
}
}
