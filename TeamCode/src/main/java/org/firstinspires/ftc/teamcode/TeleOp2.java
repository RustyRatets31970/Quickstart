package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.dfrobot.HuskyLens;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.internal.system.Deadline;
import org.firstinspires.ftc.teamcode.MecanumDrive1;

import java.util.concurrent.TimeUnit;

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

    private final int READ_PERIOD = 1;
    MecanumDrive1 drive = new MecanumDrive1();
    Deadline rateLimit = new Deadline(READ_PERIOD, TimeUnit.SECONDS);
    private HuskyLens huskyLens;
    ElapsedTime clock = new ElapsedTime();
    ElapsedTime timeDistance = new ElapsedTime();
    private DcMotorEx launchMotor, intakeMotor, turretMotor, beltMotor;
     private Servo pollenServo, liftServo, pollenServo2;
     private DistanceSensor distance;
    public Servo light = null;
    double forward, strafe, rotate, x;


    static final double     COUNTS_PER_MOTOR_REV    = 28.0; /* Not sure Yet*/
    static final double     DRIVE_GEAR_REDUCTION    = 30;/* Not sure Yet*/
    //static final double     WHEEL_CIRCUMFERENCE_MM  = 90.0 * 3.14; /*Not sure Yet*/

    static final double     COUNTS_PER_WHEEL_REV    = COUNTS_PER_MOTOR_REV * DRIVE_GEAR_REDUCTION;
    //static final double     COUNTS_PER_MM           = COUNTS_PER_WHEEL_REV / WHEEL_CIRCUMFERENCE_MM;

    double kP, kI, kD, kF;
    boolean S;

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
        huskyLens = hardwareMap.get(HuskyLens.class, "huskylens");
        light = hardwareMap.get(Servo.class, "RGB1");
        distance = hardwareMap.get(DistanceSensor.class, "distance_sensor");

        S = false;
        kP = 7;
        kI = 1;
        kD = 0.1;
        kF = 12;
        light.setPosition(0.388);
        launchMotor.setVelocityPIDFCoefficients(kP, kI, kD, kF);
        launchMotor.setPositionPIDFCoefficients(kP);
        /*
         * This sample rate limits the reads solely to allow a user time to observe
         * what is happening on the Driver Station telemetry.  Typical applications
         * would not likely rate limit.
         */


        /*
         * Immediately expire so that the first time through we'll do the read.
         */
        rateLimit.expire();

        /*
         * Basic check to see if the device is alive and communicating.  This is not
         * technically necessary here as the HuskyLens class does this in its
         * doInitialization() method which is called when the device is pulled out of
         * the hardware map.  However, sometimes it's unclear why a device reports as
         * failing on initialization.  In the case of this device, it's because the
         * call to knock() failed.
         */
        if (!huskyLens.knock()) {
            telemetry.addData(">>", "Problem communicating with " + huskyLens.getDeviceName());
        } else {
            telemetry.addData(">>", "Press start to continue");
        }

        /*
         * The device uses the concept of an algorithm to determine what types of
         * objects it will look for and/or what mode it is in.  The algorithm may be
         * selected using the scroll wheel on the device, or via software as shown in
         * the call to selectAlgorithm().
         *
         * The SDK itself does not assume that the user wants a particular algorithm on
         * startup, and hence does not set an algorithm.
         *
         * Users, should, in general, explicitly choose the algorithm they want to use
         * within the OpMode by calling selectAlgorithm() and passing it one of the values
         * found in the enumeration HuskyLens.Algorithm.
         *
         * Other algorithm choices for FTC might be: OBJECT_RECOGNITION, COLOR_RECOGNITION or OBJECT_CLASSIFICATION.
         */
        huskyLens.selectAlgorithm(HuskyLens.Algorithm.TAG_RECOGNITION);


    }


    @Override
    public void loop() {

        if (!rateLimit.hasExpired()) {
            return;
        }
        rateLimit.reset();

        /*
         * All algorithms, except for LINE_TRACKING, return a list of Blocks where a
         * Block represents the outline of a recognized object along with its ID number.
         * ID numbers allow you to identify what the device saw.  See the HuskyLens documentation
         * referenced in the header comment above for more information on IDs and how to
         * assign them to objects.
         *
         * Returns an empty array if no objects are seen.
         */
        HuskyLens.Block[] blocks = huskyLens.blocks();
        telemetry.addData("Block count", blocks.length);
        for (int i = 0; i < blocks.length; i++) {
            telemetry.addData("Block", blocks[i].toString());
            /*
             * Here inside the FOR loop, you could save or evaluate specific info for the currently recognized Bounding Box:
             * - blocks[i].width and blocks[i].height   (size of box, in pixels)
             * - blocks[i].left and blocks[i].top       (edges of box)
             * - blocks[i].x and blocks[i].y            (center location)
             * - blocks[i].id                           (Color ID)
             *
             * These values have Java type int (integer).
             */
        }

// -------------- Auto Turret ------------ //
// Can't be done until it is built in the robot



//---------------------------------------- //



        // ------------ Slow Button ------------------//
        if(gamepad1.right_bumper){
            forward = (gamepad1.left_stick_y / 7);
            strafe = (-gamepad1.left_stick_x / 7);
            rotate = (-gamepad1.right_stick_x / 7);

            telemetry.addData("Slow Button" ,"Pressed");
        } else {
            forward = (gamepad1.left_stick_y);
            strafe = (-gamepad1.left_stick_x);
            rotate = (-gamepad1.right_stick_x);
            telemetry.addData("Slow Button", "Not Pressed");
        }
        telemetry.addData("Forward", forward);
        telemetry.addData("Strafe", strafe);
        telemetry.addData("Rotate", rotate);

// -------------------------------------------//

// -------------Launch Motors-----------------//
        if(gamepad2.left_bumper){
            //launchMotor.setVelocity(0.68 * TPS);
            launchMotor.setVelocity(0.63 * TPS);

        } else {
            launchMotor.setVelocity(0.63 * TPS);
            //launchMotor.setVelocity(0.68 * TPS);
        }
// ------------------------------------------//
        telemetry.addData("Elapsed Time", clock.seconds());
// -------------Intake/Belt Motor----------------//
        if(gamepad2.right_bumper){
            intakeMotor.setPower(0.7);
            beltMotor.setPower(0.5);
            liftServo.setPosition(0.35);
            telemetry.addData("Powered", "Intake & Belt Motor");

        } else if (gamepad2.y) {
            intakeMotor.setPower(-0.2);
            beltMotor.setPower(-0.2);

        } else if(!gamepad2.a){
            intakeMotor.setPower(0.0);
            beltMotor.setPower(0.0);
            liftServo.setPosition(0);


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
            intakeMotor.setPower(1);
            beltMotor.setPower(1);
        }
        // ---------------------
        // 0 is start pos, 1 is open pos.
// --------------------------------------------//


// -----------------------Distance Sensor --------------//
        telemetry.addData("Distance", distance.getDistance(DistanceUnit.CM));
        telemetry.addData("Time", timeDistance.seconds());
        x = distance.getDistance(DistanceUnit.CM);

        if (x < 10){

        }
        else {
            timeDistance.reset();
        }

        if (timeDistance.seconds() > 0.4){
            light.setPosition(0.5);
        }
        else {
            light.setPosition(0);
        }
// ------------------------------------------------- //



        drive.drive(forward, strafe, rotate);

    }



}