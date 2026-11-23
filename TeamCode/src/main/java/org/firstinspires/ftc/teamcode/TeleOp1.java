package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.MecanumDrive1;
@Disabled
@TeleOp(name = "TeleOp: Spooky Scrimmage")
/*
Spooky Scrimmage Basic Needs:
 * A Functional Robot
 * 2 Flywheel Servos & Motors
 * Intake Motor




launchMotor = Pollen Shooter
launchMotor2 = Nectar Shooter

----- Controller 1 -----
Left Joystick moves the robot around
Right Joystick(y) rotates the robot
Right Bumper is the slow button


----- Controller 2 -----
Press "A" to launch pollen
Press "B" to launch nectar
Press "Right Bumper" to intake
Press "Left Bumper" to speed up launch motors




*/
public class TeleOp1 extends OpMode {
MecanumDrive1 drive = new MecanumDrive1();
private DcMotor launchMotor, intakeMotor, launchMotor2, beltMotor;
private Servo pollenServo, nectarServo;
double forward, strafe, rotate;
    @Override
    public void init() {
        telemetry.addData("Test","");
drive.init(hardwareMap);
launchMotor = hardwareMap.get(DcMotor.class, "launch_motor");
 launchMotor2 = hardwareMap.get(DcMotor.class, "launch_motor2");
  intakeMotor = hardwareMap.get(DcMotor.class, "intake_motor");
   beltMotor = hardwareMap.get(DcMotor.class, "belt_motor");
    pollenServo = hardwareMap.get(Servo.class, "pollen_servo");
     nectarServo = hardwareMap.get(Servo.class, "nectar_servo");

    }


    @Override
    public void loop() {
/* double motorSpeed = gamepad1.left_trigger;
drive.setLaunchMotorSpeed(motorSpeed / 1.85);
double motorSpeed2 = gamepad1.right_trigger;
drive.setIntakeMotorSpeed(motorSpeed2); */



// ------------ Slow Button ------------------//
if(gamepad1.right_bumper){
    forward = (gamepad1.left_stick_y / 7);
    strafe = (gamepad1.left_stick_x / 7);
    rotate = (-gamepad1.right_stick_y / 7);
    telemetry.addData("Slow Button" ,"Pressed");
} else {
    forward = (gamepad1.left_stick_y);
    strafe = (-gamepad1.left_stick_x);
    rotate = (-gamepad1.right_stick_x);
}
// -------------------------------------------//

// -------------Launch Motors-----------------//
        if(gamepad2.left_bumper){
launchMotor.setPower(0.5);
launchMotor2.setPower(0.5);
telemetry.addData("Powered", "Launch Motors");
// Nectar is closer to the front of the robot, so the power should be less.

    } else {
    launchMotor.setPower(0);
    launchMotor2.setPower(0);
        }
// ------------------------------------------//

// -------------Intake/Belt Motor----------------//
        if(gamepad2.right_bumper){
            intakeMotor.setPower(0.7);
            beltMotor.setPower(1);

            telemetry.addData("Powered", "Intake & Belt Motor");
        }
        else {
            intakeMotor.setPower(0.0);
            beltMotor.setPower(0.0);
        }
// -------------------------------------------//











// ---------- Flywheel Servos (2) ------------//

        // 0 is start pos, 1 is open pos. *The servos are not positioned right yet*
        if(gamepad2.a){
       pollenServo.setPosition(1);}

        else {
            pollenServo.setPosition(0);}
        // ---------------------
        // 0 is start pos, 1 is open pos.
        if(gamepad2.b){
            nectarServo.setPosition(1);}

        else {
            nectarServo.setPosition(0);}
// -------------------------------------------//






drive.drive(forward, strafe, rotate);

    }
}
