package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.MecanumDrive1;

// @Disabled
@TeleOp(name = "TeleOp: Qualifiers")
/*
 Qualifier Needs:
  * Auto Rotating Turret
  If the Webcam/Limelight detects that a certain April Tag is x units away from 0 on the x-axis,
   the servo will rotate until it returns to 0. The camera will also track the distance away from an
   April Tag, and will change the speed of the flywheel.


 * Limelight Camera / Webcam

 * Autonomous Dead wheel Encoder / Position Calculator

 * Automatic distance calculation; convert into Power 1 < x > 0





*/


public class TeleOp2 extends OpMode {


    MecanumDrive1 drive = new MecanumDrive1();
    private DcMotorEx launchMotor, intakeMotor, turretMotor, beltMotor;
     private Servo pollenServo, liftServo;
    double forward, strafe, rotate;


    static final double     COUNTS_PER_MOTOR_REV    = 28.0;
    static final double     DRIVE_GEAR_REDUCTION    = 30.24;
    static final double     WHEEL_CIRCUMFERENCE_MM  = 90.0 * 3.14;

    static final double     COUNTS_PER_WHEEL_REV    = COUNTS_PER_MOTOR_REV * DRIVE_GEAR_REDUCTION;
    static final double     COUNTS_PER_MM           = COUNTS_PER_WHEEL_REV / WHEEL_CIRCUMFERENCE_MM;

    double TPS = (100/60) * COUNTS_PER_WHEEL_REV;

    @Override
    public void init() {

        drive.init(hardwareMap);
        launchMotor = hardwareMap.get(DcMotorEx.class, "launch_motor");
        turretMotor = hardwareMap.get(DcMotorEx.class, "turret_motor");
        intakeMotor = hardwareMap.get(DcMotorEx.class, "intake_motor");
        beltMotor = hardwareMap.get(DcMotorEx.class, "belt_motor");
        pollenServo = hardwareMap.get(Servo.class, "pollen_servo");
        liftServo = hardwareMap.get(Servo.class, "lift_servo");

      //  turretMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);

    }


    @Override
    public void loop() {


// -------------- Auto Turret ------------ //
// Can't be done until it is built in the robot



//---------------------------------------- //



        // ------------ Slow Button ------------------//
        if(gamepad1.right_bumper){
            forward = (gamepad1.left_stick_y / 7);
            strafe = (-gamepad1.left_stick_x / 7);
            rotate = (-gamepad1.right_stick_x / 7);
            telemetry.addData("Forward", gamepad1.left_stick_y / 7);
            telemetry.addData("Strafe", gamepad1.left_stick_x / 7);
            telemetry.addData("Rotate", gamepad1.right_stick_x / 7);
            telemetry.addData("Slow Button" ,"Pressed");
        } else {
            forward = (gamepad1.left_stick_y);
            strafe = (-gamepad1.left_stick_x);
            rotate = (-gamepad1.right_stick_x);
            telemetry.addData("Forward", gamepad1.left_stick_y);
            telemetry.addData("Strafe", gamepad1.left_stick_x);
            telemetry.addData("Rotate", gamepad1.right_stick_x);


            telemetry.addData("Slow Button", "Not Pressed");
        }
// -------------------------------------------//

// -------------Launch Motors-----------------//
        if(gamepad2.left_bumper){
            launchMotor.setVelocity(0.5 /* TPS*/);
// Nectar is closer to the front of the robot, so the power should be less.

        } else {
            launchMotor.setVelocity(0);
        }
// ------------------------------------------//

// -------------Intake/Belt Motor----------------//
        if(gamepad2.right_bumper){
            intakeMotor.setPower(0.7);
            beltMotor.setPower(0.5);

            telemetry.addData("Powered", "Intake & Belt Motor");
        }
        else {
            intakeMotor.setPower(0.0);
            beltMotor.setPower(0.0);
        }
// -------------------------------------------//
// -------------Turret----------------//
        if(gamepad2.x){
            turretMotor.setPower(0.07);


            telemetry.addData("Rotating Turret", "");
        }
        else {
            turretMotor.setPower(0.0);

        }
// -------------------------------------------//


// ---------- Flywheel Servos (1) ------------//

        // 0 is start pos, 1 is open pos.
if(gamepad2.a){
    pollenServo.setPosition(1);
    telemetry.addData("Launch Servo", "");
        }
        else {

            pollenServo.setPosition(0);
        }
        // ---------------------
        // 0 is start pos, 1 is open pos.
// --------------------------------------------//


// --------- Intake Lift Mechanism -----------//
        if(gamepad2.b){
            liftServo.setPosition(0.25);

        }

        else {
            liftServo.setPosition(0);
        }



// --------------------------------------------//






        drive.drive(forward, strafe, rotate);

    }
}


