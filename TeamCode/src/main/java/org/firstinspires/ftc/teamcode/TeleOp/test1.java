package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "test1" , group = "blue")
public class test1 extends OpMode {

    DcMotor FL,FR,BL,BR,Sd;
    double x,y,slow;
    double rotate_x;
    Servo Eat;

    int Target_Encoder;

    @Override
    public void init() {
        FL = hardwareMap.dcMotor.get("FL");
        FR = hardwareMap.dcMotor.get("FR");
        BL = hardwareMap.dcMotor.get("BL");
        BR = hardwareMap.dcMotor.get("BR");

        FL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        FR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        BL.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        BR.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        FL.setDirection(DcMotorSimple.Direction.REVERSE);
        BL.setDirection(DcMotorSimple.Direction.REVERSE);

        Eat = hardwareMap.servo.get("servo_EAT");

        Sd = hardwareMap.dcMotor.get("SA");
        Sd.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        Sd.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        Target_Encoder = 0;

    }


    @Override
    public void loop() {
        x = gamepad1.left_stick_x;
        y = -gamepad1.left_stick_y;
        rotate_x = gamepad1.right_stick_x;
        slow = 1-0.8 * gamepad1.right_trigger;

        FL.setPower((y+x+rotate_x) * slow);
        FR.setPower((y-x-rotate_x) * slow);
        BL.setPower((y-x+rotate_x) * slow);
        BR.setPower((y+x-rotate_x) * slow);

        if (gamepad1.right_bumper) {
            Eat.setPosition(0.75);

        } else {
            Eat.setPosition(0.5);
        }

        if (gamepad1.dpadLeftWasPressed()) {
            Target_Encoder = Target_Encoder + 50;

        }

        if (gamepad1.dpadRightWasPressed()) {
            Target_Encoder = Target_Encoder - 50;
        }

        Sd.setTargetPosition(Target_Encoder);
        Sd.setPower(0.5);
        Sd.setMode(DcMotor.RunMode.RUN_TO_POSITION);


        telemetry.addData("슈터 각도", Target_Encoder );
        telemetry.update();

    }

}
