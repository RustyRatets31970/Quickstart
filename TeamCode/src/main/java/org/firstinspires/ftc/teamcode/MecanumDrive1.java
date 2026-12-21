package org.firstinspires.ftc.teamcode;


import com.qualcomm.hardware.dfrobot.HuskyLens;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.internal.system.Deadline;

import java.util.concurrent.TimeUnit;
/*
Control Hub Ports
Motors
0:  -
1:  -
2:  -
3:  -

Servos
0:
1:
2:
3:
Expansion Hub
Motors
0:
1:
2:
3:









 */

public class MecanumDrive1 {

    // Need 3 More Servo ?
    private DcMotorEx frontLeftMotor, frontRightMotor, backLeftMotor, backRightMotor, launchMotor,turretMotor, intakeMotor, beltMotor;
    private Servo pollenServo, liftServo, pollenServo2;
    private HuskyLens huskyLens;
    private IMU imu;
    static final double     COUNTS_PER_MOTOR_REV    = 28.0; /* Not sure Yet*/
    static final double     DRIVE_GEAR_REDUCTION    = 30;/* Not sure Yet*/
    //static final double     WHEEL_CIRCUMFERENCE_MM  = 90.0 * 3.14; /*Not sure Yet*/

    static final double     COUNTS_PER_WHEEL_REV    = COUNTS_PER_MOTOR_REV * DRIVE_GEAR_REDUCTION;
    //static final double     COUNTS_PER_MM           = COUNTS_PER_WHEEL_REV / WHEEL_CIRCUMFERENCE_MM;

    double TPS = (150/60) * COUNTS_PER_WHEEL_REV;

    private final int READ_PERIOD = 1;
    public void init(HardwareMap hwMap){

        Deadline rateLimit = new Deadline(READ_PERIOD, TimeUnit.SECONDS);
// This takes the motors from the control hub and their exact name and imports it into the code
frontLeftMotor = hwMap.get(DcMotorEx.class,"front_left_motor");
frontRightMotor = hwMap.get(DcMotorEx.class,"front_right_motor");
backLeftMotor = hwMap.get(DcMotorEx.class,"back_left_motor");
backRightMotor = hwMap.get(DcMotorEx.class,"back_right_motor");
launchMotor = hwMap.get(DcMotorEx.class,"launch_motor");
turretMotor = hwMap.get(DcMotorEx.class,"turret_motor");
intakeMotor = hwMap.get(DcMotorEx.class,"intake_motor");
beltMotor = hwMap.get(DcMotorEx.class,"belt_motor");
pollenServo = hwMap.get(Servo.class, "pollen_servo");
pollenServo2 = hwMap.get(Servo.class, "pollen_servo2");
liftServo = hwMap.get(Servo.class, "lift_servo");
huskyLens = hwMap.get(HuskyLens.class, "huskylens");

//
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
//pollenServo2.scaleRange(0.1, 0.4);
//pollenServo.scaleRange(0.1, 0.4);
liftServo.scaleRange(0, 0.5);

imu = hwMap.get(IMU.class, "imu");

RevHubOrientationOnRobot RevOrientation = new RevHubOrientationOnRobot(
RevHubOrientationOnRobot.LogoFacingDirection.LEFT,
RevHubOrientationOnRobot.UsbFacingDirection.FORWARD);

imu.initialize(new IMU.Parameters(RevOrientation));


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

        frontRightMotor.setVelocity(maxSpeed * (frontRightPower / maxPower) * TPS);
        frontLeftMotor.setVelocity(maxSpeed * (frontLeftPower / maxPower) * TPS);
        backRightMotor.setVelocity(maxSpeed * (backRightPower / maxPower) * TPS);
        backLeftMotor.setVelocity(maxSpeed * (backLeftPower / maxPower) * TPS);
        // setPower has been changed to setVelocity for mecanum drive.



    }



}