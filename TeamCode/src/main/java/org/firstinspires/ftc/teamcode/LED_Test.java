package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;


@TeleOp(name = "LED & Distance Sensor Test")
public class LED_Test extends OpMode {
public Servo light = null;
ElapsedTime time = new ElapsedTime();
double x;
private DistanceSensor distance;




    @Override
    public void init (){
        distance = hardwareMap.get(DistanceSensor.class, "distance_sensor");
light=hardwareMap.get(Servo.class, "RGB1");
light.setPosition(0.388);
    }

    @Override
    public void loop(){
telemetry.addData("Distance", distance.getDistance(DistanceUnit.CM));
telemetry.addData("Time Since Pollen Detected", time.seconds());
x = distance.getDistance(DistanceUnit.CM);
if (x < 10){

}
else {
    time.reset();
}

if (time.seconds() > 0.4){
light.setPosition(0.5);
}
else {
    light.setPosition(0);
}



    }




}

