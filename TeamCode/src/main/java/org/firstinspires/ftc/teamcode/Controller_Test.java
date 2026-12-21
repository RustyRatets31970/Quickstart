package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Controller Test")
public class Controller_Test extends OpMode {
    boolean a;

    @Override
    public void init() {

    }


    @Override
    public void loop() {

        telemetry.addData("Controller 1", a);
        if(gamepad1.a) {
            a = true;
        }
        else {
            a = false;
        }


    }
}
