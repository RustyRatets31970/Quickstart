package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

// @Disabled
@Autonomous(name = "Auto (Move Forward)")
public class Autonomous2 extends LinearOpMode {

    private DcMotorEx frontLeftMotor, frontRightMotor, backLeftMotor, backRightMotor, launchMotor,turretMotor, intakeMotor,beltMotor;
    private Servo pollenServo, liftServo;
    ElapsedTime clock = new ElapsedTime();
    static final double     COUNTS_PER_MOTOR_REV    = 28.0; /* Not sure Yet*/
    static final double     DRIVE_GEAR_REDUCTION    = 30;/* Not sure Yet*/
    //static final double     WHEEL_CIRCUMFERENCE_MM  = 90.0 * 3.14; /*Not sure Yet*/

    static final double     COUNTS_PER_WHEEL_REV    = COUNTS_PER_MOTOR_REV * DRIVE_GEAR_REDUCTION;
    //static final double     COUNTS_PER_MM           = COUNTS_PER_WHEEL_REV / WHEEL_CIRCUMFERENCE_MM;

    double TPS = (150/60) * COUNTS_PER_WHEEL_REV;
    private IMU imu;
    public void runOpMode() {
        frontLeftMotor = hardwareMap.get(DcMotorEx.class,"front_left_motor");
        frontRightMotor = hardwareMap.get(DcMotorEx.class,"front_right_motor");
        backLeftMotor = hardwareMap.get(DcMotorEx.class,"back_left_motor");
        backRightMotor = hardwareMap.get(DcMotorEx.class,"back_right_motor");
        launchMotor = hardwareMap.get(DcMotorEx.class,"launch_motor");
        turretMotor = hardwareMap.get(DcMotorEx.class,"turret_motor");
        intakeMotor = hardwareMap.get(DcMotorEx.class,"intake_motor");
        beltMotor = hardwareMap.get(DcMotorEx.class,"belt_motor");
        pollenServo = hardwareMap.get(Servo.class, "pollen_servo");
        liftServo = hardwareMap.get(Servo.class, "lift_servo");


// These lines tell each motor what direction to go; FORWARD/REVERSE
        frontRightMotor.setDirection(DcMotorEx.Direction.FORWARD);
        frontLeftMotor.setDirection(DcMotorEx.Direction.REVERSE);
        backRightMotor.setDirection(DcMotorEx.Direction.FORWARD);
        backLeftMotor.setDirection(DcMotorEx.Direction.FORWARD);
        launchMotor.setDirection(DcMotorEx.Direction.FORWARD);
        turretMotor.setDirection(DcMotorEx.Direction.FORWARD);
        intakeMotor.setDirection(DcMotorEx.Direction.FORWARD);
        beltMotor.setDirection(DcMotorEx.Direction.REVERSE);

// These lines tell the motors to follow the limiter of the internal encoder
        frontRightMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        frontLeftMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        backRightMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        backLeftMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        launchMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        turretMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        intakeMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        beltMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);

// These change the range of the servo from its min/max
        pollenServo.scaleRange(0.1, 0.4);
        liftServo.scaleRange(0, 0.5);

        imu = hardwareMap.get(IMU.class, "imu");

        RevHubOrientationOnRobot RevOrientation = new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.LEFT,
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD);

        imu.initialize(new IMU.Parameters(RevOrientation));


        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();

        clock.reset();

        drive(0, 0, 0);
        while (opModeIsActive() && (clock.seconds() < 5)) {
            telemetry.addData("Status", "Launching");
            telemetry.addData("Elapsed Time", clock.seconds());
            launchMotor.setVelocity(0.8 * TPS);/* 0.5 for setPower;*/
            //launchMotor.setPower(0.5);
            telemetry.update();
        }
        drive(0, 0, 0);

        clock.reset();
        drive(0, 0, 0);
        while (opModeIsActive() && (clock.seconds() < 0.25)) {
            telemetry.addData("Status", "Launching");
            telemetry.addData("Elapsed Time", clock.seconds());
            pollenServo.setPosition(1);
            telemetry.update();
        }

        drive(0, 0, 0);

        clock.reset();
        drive(0, 0, 0);
        while (opModeIsActive() && (clock.seconds() < 0.5)) {
            telemetry.addData("Status", "Launching");
            telemetry.addData("Elapsed Time", clock.seconds());
            intakeMotor.setPower(1);
            beltMotor.setPower(1);
            telemetry.update();
        }
        //launchMotor.setPower(0);
        launchMotor.setVelocity(0.8 * TPS);
        drive(0, 0, 0);
        intakeMotor.setPower(0);
        beltMotor.setPower(0);
        pollenServo.setPosition(0);



clock.reset();
/*
        drive(0, 1, 0);
        while (opModeIsActive() && (clock.seconds() < 0.5)) {
            telemetry.addData("Status", "Driving");
            telemetry.addData("Elapsed Time", clock.seconds());
            telemetry.update();
        }
        drive(0, 0, 0);

        clock.reset();

        drive(1, 0, 0);
        while (opModeIsActive() && (clock.seconds() < 0.7)) {
            telemetry.addData("Status", "Driving");
            telemetry.addData("Elapsed Time", clock.seconds());
            telemetry.update();
        }
        drive(0, 0, 0);
*/
    }



    public void drive(double forward, double strafe, double rotate){

        double frontLeftPower = forward + strafe + rotate;
        double frontRightPower = forward - strafe - rotate;
        double backLeftPower = forward - strafe + rotate;
        double backRightPower = forward + strafe - rotate;

        double maxPower = 1;
        double maxSpeed = 1;


        maxPower = Math.max(maxPower, Math.abs(frontRightPower));
        maxPower = Math.max(maxPower, Math.abs(frontLeftPower));
        maxPower = Math.max(maxPower, Math.abs(backRightPower));
        maxPower = Math.max(maxPower, Math.abs(backLeftPower));

        frontRightMotor.setPower(maxSpeed * (frontRightPower / maxPower));
        frontLeftMotor.setPower(maxSpeed * (frontLeftPower / maxPower));
        backRightMotor.setPower(maxSpeed * (backRightPower / maxPower));
        backLeftMotor.setPower(maxSpeed * (backLeftPower / maxPower));
        // setPower needs to be changed to setVelocity, but it isn't working with LinearOpMode.



    }

}
/*

The robot needs to be able to drive in order to
find what needs to be configured and how. A.
field is needed for testing if the robot is able
to drive itself







* */
