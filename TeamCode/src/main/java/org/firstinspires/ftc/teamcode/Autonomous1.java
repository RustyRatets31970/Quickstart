package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

@Disabled
@Autonomous(name = "Auto (Move Forward)")
public class Autonomous1 extends LinearOpMode {

    private DcMotor frontLeftMotor, frontRightMotor, backLeftMotor, backRightMotor, launchMotor,launchMotor2, intakeMotor;
     private Servo pollenServo, liftServo;
    ElapsedTime clock = new ElapsedTime();
    private IMU imu;
    public void runOpMode() {
        frontLeftMotor = hardwareMap.get(DcMotor.class, "front_left_motor");
        frontRightMotor = hardwareMap.get(DcMotor.class, "front_right_motor");
        backLeftMotor = hardwareMap.get(DcMotor.class, "back_left_motor");
        backRightMotor = hardwareMap.get(DcMotor.class, "back_right_motor");
        launchMotor = hardwareMap.get(DcMotor.class, "launch_motor");
        launchMotor2 = hardwareMap.get(DcMotor.class, "launch_motor2");
        intakeMotor = hardwareMap.get(DcMotor.class, "intake_motor");
        pollenServo = hardwareMap.get(Servo.class, "pollen_servo");
        liftServo = hardwareMap.get(Servo.class, "lift_servo");

        frontRightMotor.setDirection(DcMotor.Direction.FORWARD);
        frontLeftMotor.setDirection(DcMotor.Direction.REVERSE);
        backRightMotor.setDirection(DcMotor.Direction.FORWARD);
        backLeftMotor.setDirection(DcMotor.Direction.FORWARD);
        launchMotor.setDirection(DcMotor.Direction.FORWARD);
        launchMotor2.setDirection(DcMotor.Direction.FORWARD);
        intakeMotor.setDirection(DcMotor.Direction.REVERSE);

        frontRightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        frontLeftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backRightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backLeftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        launchMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        launchMotor2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        intakeMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

// These change the range of the servo from its min/max
pollenServo.scaleRange(0, 0.125);
//liftServo.scaleRange(0, 0.125);

        imu = hardwareMap.get(IMU.class, "imu");

        RevHubOrientationOnRobot RevOrientation = new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.LEFT,
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD);

        imu.initialize(new IMU.Parameters(RevOrientation));


        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();

        clock.reset();
        drive(1, 0, 0);
        while (opModeIsActive() && (clock.seconds() < 0.5)) {
        telemetry.addData("Status", "Driving");
        telemetry.addData("Elapsed Time", clock.seconds());
        telemetry.update();
    }
        drive(0, 0, 0);

    }



    public void drive(double forward, double strafe, double rotate){

        double frontLeftPower = forward + strafe + rotate;
        double frontRightPower = forward - strafe - rotate;
        double backLeftPower = forward - strafe - rotate;
        double backRightPower = forward + strafe + rotate;

        double maxPower = 1;
        double maxSpeed = 1;
        // double maxLaunchSpeed = 0.2;

        maxPower = Math.max(maxPower, Math.abs(frontRightPower));
        maxPower = Math.max(maxPower, Math.abs(frontLeftPower));
        maxPower = Math.max(maxPower, Math.abs(backRightPower));
        maxPower = Math.max(maxPower, Math.abs(backLeftPower));

        frontRightMotor.setPower(maxSpeed * (frontRightPower / maxPower));
        frontLeftMotor.setPower(maxSpeed * (frontLeftPower / maxPower));
        backRightMotor.setPower(maxSpeed * (backRightPower / maxPower));
        backLeftMotor.setPower(maxSpeed * (backLeftPower / maxPower));



    }
    public void setLaunchMotorSpeed2(double launchSpeed2) {
        launchMotor2.setPower(launchSpeed2);
    }
    public void setLaunchMotorSpeed(double launchSpeed){
        launchMotor.setPower(launchSpeed);
    }
    public void setIntakeMotorSpeed(double intakeSpeed){
        intakeMotor.setPower(intakeSpeed);
    }






}
/*

The robot needs to be able to drive in order to
find what needs to be configured and how. A.
field is needed for testing if the robot is able
to drive itself







* */