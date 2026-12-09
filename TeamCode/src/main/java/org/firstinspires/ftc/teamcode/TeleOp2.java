package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.MecanumDrive1;

// @Disabled
@TeleOp(name = "TeleOp: Qualifiers")
/*
 Robot Needs:
  * Auto Rotating Turret
  If the Webcam/Limelight detects that a certain April Tag is x units away from 0 on the x-axis,
   the servo will rotate until it returns to 0. The camera will also track the distance away from an
   April Tag, and will change the speed of the flywheel.

 * Camera / Webcam

 * Automatic distance calculation; convert into Power 1 < x > 0





*/


public class TeleOp2 extends OpMode {


    MecanumDrive1 drive = new MecanumDrive1();
    ElapsedTime clock = new ElapsedTime();
    private DcMotorEx launchMotor, intakeMotor, turretMotor, beltMotor;
     private Servo pollenServo, liftServo, pollenServo2;
    double forward, strafe, rotate;


    static final double     COUNTS_PER_MOTOR_REV    = 28.0; /* Not sure Yet*/
    static final double     DRIVE_GEAR_REDUCTION    = 30;/* Not sure Yet*/
    //static final double     WHEEL_CIRCUMFERENCE_MM  = 90.0 * 3.14; /*Not sure Yet*/

    static final double     COUNTS_PER_WHEEL_REV    = COUNTS_PER_MOTOR_REV * DRIVE_GEAR_REDUCTION;
    //static final double     COUNTS_PER_MM           = COUNTS_PER_WHEEL_REV / WHEEL_CIRCUMFERENCE_MM;

    double kP, kI, kD, kF;

    //double TPS = (150/60) * COUNTS_PER_WHEEL_REV;
    double TPS = 1867;

    @Override
    public void init() {

        drive.init(hardwareMap);
        launchMotor = hardwareMap.get(DcMotorEx.class, "launch_motor");
        turretMotor = hardwareMap.get(DcMotorEx.class, "turret_motor");
        intakeMotor = hardwareMap.get(DcMotorEx.class, "intake_motor");
        beltMotor = hardwareMap.get(DcMotorEx.class, "belt_motor");
        pollenServo = hardwareMap.get(Servo.class, "pollen_servo");
        pollenServo2 = hardwareMap.get(Servo.class, "pollen_servo2");
        liftServo = hardwareMap.get(Servo.class, "lift_servo");

        kP = 10;
        kI = 0;
        kD = 0;
        kF = 12;

        launchMotor.setVelocityPIDFCoefficients(kP, kI, kD, kF);
        launchMotor.setPositionPIDFCoefficients(kP);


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
            telemetry.addData("Forward", forward);
            telemetry.addData("Strafe", strafe);
            telemetry.addData("Rotate", rotate);
            telemetry.addData("Slow Button" ,"Pressed");
        } else {
            forward = (gamepad1.left_stick_y);
            strafe = (-gamepad1.left_stick_x);
            rotate = (-gamepad1.right_stick_x);
            telemetry.addData("Forward", forward);
            telemetry.addData("Strafe", strafe);
            telemetry.addData("Rotate", rotate);


            telemetry.addData("Slow Button", "Not Pressed");
        }
// -------------------------------------------//

// -------------Launch Motors-----------------//
        if(gamepad2.left_bumper){
            //launchMotor.setVelocity(0.68 * TPS);/* 0.5 for setPower;*/
            launchMotor.setVelocity(0.68 * TPS);

        } else {
            launchMotor.setVelocity(0.68 * TPS);
            //launchMotor.setVelocity(0.68 * TPS); /* 0.5 for setPower; */
        }
// ------------------------------------------//
        telemetry.addData("Elapsed Time", clock.seconds());
// -------------Intake/Belt Motor----------------//
        if(gamepad2.right_bumper){
            intakeMotor.setPower(0.7);
            beltMotor.setPower(0.5);
            liftServo.setPosition(0.0);
            telemetry.addData("Powered", "Intake & Belt Motor");

        }
        else if(!gamepad2.a){
            intakeMotor.setPower(0.0);
            beltMotor.setPower(0.0);
            liftServo.setPosition(0.4);


        }

// -------------------------------------------//
// --------- Intake Lift Mechanism -----------//
    /* if(gamepad2.b){
            liftServo.setPosition(0.3);}
        else {liftServo.setPosition(0);}*/
// --------------------------------------------//
// -------------Turret----------------//
        if(gamepad2.dpad_right){
            turretMotor.setPower(0.25);


            telemetry.addData("Rotating Turret", "");
        }
        else if (gamepad2.dpad_left){
            turretMotor.setPower(-0.25);
        }
        else {
            turretMotor.setPower(0.0);

        }
// -------------------------------------------//


// ---------- Flywheel Servos (1) ------------//

        // 0 is start pos, 1 is open pos.
if(gamepad2.a){
    pollenServo.setPosition(0.1); // was 0.4 & 0.1 before
    pollenServo2.setPosition(0.4);
    telemetry.addData("Launch Servo", "");


        }
        else {
        clock.reset();
            pollenServo.setPosition(0.4); // was 0.1 before
            pollenServo2.setPosition(0.1);
        }
        if (clock.seconds() > 0.35){
            intakeMotor.setPower(0.5);
            beltMotor.setPower(0.5);
        }
        // ---------------------
        // 0 is start pos, 1 is open pos.
// --------------------------------------------//








        drive.drive(forward, strafe, rotate);

    }



}